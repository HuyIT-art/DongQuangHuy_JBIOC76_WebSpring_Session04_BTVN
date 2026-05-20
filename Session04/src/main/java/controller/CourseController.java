package controller;


import dto.CourseCreateRequest;
import dto.CourseUpdateRequest;
import model.Course;
import service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CREATE
    @PostMapping
    public Course create(
            @RequestBody CourseCreateRequest req
    ) {
        return courseService.createCourse(req);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course update(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest req
    ) {
        return courseService.updateCourse(id, req);
    }
}