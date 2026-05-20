package controller;


import dto.InstructorCreateRequest;
import model.Instructor;
import service.InstructorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // GET ALL
    @GetMapping
    public List<Instructor> getAll() {
        return instructorService.findAllInstructors();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Instructor getById(@PathVariable Long id) {
        return instructorService.findInstructorById(id);
    }

    // CREATE
    @PostMapping
    public Instructor create(
            @RequestBody InstructorCreateRequest req
    ) {
        return instructorService.createInstructor(req);
    }
}
