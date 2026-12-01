package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.service.InstructorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public String listInstructors(
            @RequestParam(required = false) String search,
            Model model
    ) {
        model.addAttribute("instructors", instructorService.search(search));
        model.addAttribute("search", search);

        return "listInstructors";
    }
}
