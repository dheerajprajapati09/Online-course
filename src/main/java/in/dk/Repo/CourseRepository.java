package in.dk.Repo;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import in.dk.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, UUID> {}