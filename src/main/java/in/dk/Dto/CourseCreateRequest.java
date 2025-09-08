package in.dk.Dto;

import java.util.UUID;

public record CourseCreateRequest(String title, String description, String category, UUID instructorId) {}
