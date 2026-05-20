package service;


import dto.CourseCreateRequest;
import dto.CourseUpdateRequest;
import model.Course;
import model.Instructor;
import repository.CourseRepository;
import repository.InstructorRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(
            CourseRepository courseRepository,
            InstructorRepository instructorRepository
    ) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    // CREATE COURSE
    public Course createCourse(CourseCreateRequest req) {

        Instructor instructor = instructorRepository
                .findById(req.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        Course course = new Course();

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());

        // set object instructor
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    // UPDATE COURSE
    public Course updateCourse(Long id, CourseUpdateRequest req) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository
                .findById(req.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }
}
