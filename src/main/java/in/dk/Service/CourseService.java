package in.dk.Service;

import in.dk.Dto.CourseCreateRequest;
import in.dk.Dto.CourseEnrollRequest;

import in.dk.Dto.CourseResponse;

public interface CourseService {
    CourseResponse createCourse(CourseCreateRequest request);
    void enrollUser(CourseEnrollRequest request);
}
