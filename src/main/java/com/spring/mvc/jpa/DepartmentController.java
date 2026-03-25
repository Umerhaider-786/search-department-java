package com.spring.mvc.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// Author: Umer Haider
// Week 5: Spring Boot JPA
// Date: 05-Oct-25

/**
 * Controller class that handles HTTP requests for Department operations.
 * This controller supports adding, updating, and displaying departments.
 */
@Controller
public class DepartmentController {

    @Autowired
    private DepartmentRepository depRepository; // Injects the DepartmentRepository for DB operations

    /**
     * Handles the request to the home page (index).
     * @return The "index" view name
     */
    @RequestMapping("/index")
    public String home() {
        return "index";
    }

    /**
     * Handles adding a new department to the database.
     * @param depId Department ID
     * @param depName Department name
     * @param location Department location
     * @return Confirmation message as plain text
     */
    @PostMapping("/add")
    public @ResponseBody String add(@RequestParam("depId") int depId,
                                    @RequestParam("depName") String depName,
                                    @RequestParam("location") String location) {
        Department department = new Department(depId, depName, location);
        depRepository.save(department); // Save the new department
        return "Department added successfully";
    }

    /**
     * Handles the request to open the edit page.
     * @return The "edit" view name
     */
    @RequestMapping("/edit")
    public String modify() {
        return "edit";
    }

    /**
     * Handles updating an existing department in the database.
     * @param depId Department ID
     * @param depName Department name
     * @param location Department location
     * @return Confirmation message as plain text
     */
    @PostMapping("/update")
    public @ResponseBody String edit(@RequestParam("depId") int depId,
                                     @RequestParam("depName") String depName,
                                     @RequestParam("location") String location) {
        Department department = new Department(depId, depName, location);
        depRepository.save(department); // Save updated department (insert or update)
        return "Department updated successfully";
    }

    /**
     * Handles displaying all departments from the database.
     * @param model Spring Model to pass data to the view
     * @return The "show" view name containing department list
     */
    @RequestMapping("/show")
    public String show(Model model) {
        model.addAttribute("departments", depRepository.findAll()); // Add all departments to the model
        return "show";
    }
}
