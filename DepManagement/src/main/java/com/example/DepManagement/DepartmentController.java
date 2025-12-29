package com.example.DepManagement;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repo;

    // ✅ Constructor Injection (THIS WAS MISSING)
    public DepartmentController(DepartmentRepository repo) {
        this.repo = repo;
    }

    // GET /departments
    @GetMapping
    public List<Department> getAll() {
        return repo.findAll();
    }

    // POST /departments
    @PostMapping
    public String addDepartment(@RequestBody Department department) {
        repo.save(department);
        return "Department added successfully";
    }

    // DELETE /departments/{id}
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Department deleted successfully";
        }
        return "Department not found!";
    }

    // PUT /departments/{id}
    @PutMapping("/{id}")
    public String updateDepartment(@PathVariable int id,
                                   @RequestBody Department updatedDepartment) {

        return repo.findById(id)
                .map(dept -> {
                    dept.setDeptCode(updatedDepartment.getDeptCode());
                    dept.setDeptName(updatedDepartment.getDeptName());
                    repo.save(dept);
                    return "Department updated successfully";
                })
                .orElse("Department not updated");
    }
}
