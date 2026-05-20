package service;


import dto.InstructorCreateRequest;
import model.Instructor;
import repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    // Constructor Injection
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    // Lấy tất cả instructor
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    // Tìm theo ID
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));
    }

    // Tạo instructor mới
    public Instructor createInstructor(InstructorCreateRequest req) {

        Instructor instructor = new Instructor();

        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());

        return instructorRepository.save(instructor);
    }
}
