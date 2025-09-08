package in.dk.Service;


import in.dk.UserServiceClient;
import in.dk.Dto.*;
import in.dk.Dto.CourseResponse;
import in.dk.Entity.Course;
import in.dk.Repo.CourseRepository;
import in.dk.Producer.CourseEnrollmentProducer;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseEnrollmentProducer producer;
    private final UserServiceClient userServiceClient;

    public CourseServiceImpl(CourseRepository courseRepository, CourseEnrollmentProducer producer, UserServiceClient userServiceClient) {
        this.courseRepository = courseRepository;
        this.producer = producer;
        this.userServiceClient = userServiceClient;
    }

    @Override
    public CourseResponse createCourse(CourseCreateRequest request) {
        Course course = new Course();
        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setCategory(request.category());
        course.setInstructorId(request.instructorId());
        Course saved = courseRepository.save(course);
        return new CourseResponse(saved.getId(), saved.getTitle(), saved.getDescription(), saved.getCategory(), saved.getInstructorId());
    }

    @Override
    public void enrollUser(CourseEnrollRequest request) {
        userServiceClient.getUserById(request.userId());
        courseRepository.findById(request.courseId()).orElseThrow();
        producer.sendEnrollmentEvent(new CourseEnrolledEvent(request.courseId(), request.userId()));
    }
}
