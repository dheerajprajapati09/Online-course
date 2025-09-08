package in.dk.Dto;

import java.util.UUID;

public record CourseResponse(UUID id, String title, String description, String category, UUID instructorId) {}
