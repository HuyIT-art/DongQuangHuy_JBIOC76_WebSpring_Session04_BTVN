package controller;



import model.StudentEnrollment;
import service.StudentEnrollmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService enrollmentService;

    public StudentEnrollmentController(
            StudentEnrollmentService enrollmentService
    ) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public StudentEnrollment enroll(
            @RequestParam Long studentId,
            @RequestParam Long courseId
    ) {
        return enrollmentService.enrollStudent(studentId, courseId);
    }
}
