package in.dk.Controller;

import org.springframework.web.bind.annotation.*;

import in.dk.Dto.*;
import in.dk.Dto.CourseResponse;
import in.dk.Service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseResponse create(@RequestBody CourseCreateRequest request) {
        return courseService.createCourse(request);
    }

    @PostMapping("/enroll")
    public void enroll(@RequestBody CourseEnrollRequest request) {
        courseService.enrollUser(request);
    }
}
