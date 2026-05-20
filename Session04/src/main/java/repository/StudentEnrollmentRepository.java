package repository;


import model.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentEnrollmentRepository
        extends JpaRepository<StudentEnrollment, Long> {
}