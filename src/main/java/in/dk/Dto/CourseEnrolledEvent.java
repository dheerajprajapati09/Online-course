package in.dk.Dto;
import java.util.UUID;

public record CourseEnrolledEvent(UUID courseId, UUID userId) {}