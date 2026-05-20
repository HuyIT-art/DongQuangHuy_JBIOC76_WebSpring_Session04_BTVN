package service;



import model.Course;
import model.Student;
import model.StudentEnrollment;
import repository.CourseRepository;
import repository.StudentEnrollmentRepository;
import repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository enrollmentRepository;

    public StudentEnrollmentService(
    StudentRepository studentRepository,
    CourseRepository courseRepository,
    StudentEnrollmentRepository enrollmentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public StudentEnrollment enrollStudent(
    Long studentId,
    Long courseId
    ) {

        Student student = studentRepository.findById(studentId)
            .orElseThrow(() ->
        new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
            .orElseThrow(() ->
        new RuntimeException("Course not found"));

        StudentEnrollment enrollment = new StudentEnrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);

        return enrollmentRepository.save(enrollment);
    }
}