package in.dk.Dto;

import java.util.UUID;

public record CourseEnrollRequest(UUID courseId, UUID userId) {}
