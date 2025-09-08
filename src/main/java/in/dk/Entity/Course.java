package in.dk.Entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Course {
    @Id
    private UUID id = UUID.randomUUID();
    
    @Column(unique = true, nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private String category;
    private UUID instructorId;
	public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public UUID getInstructorId() {
		return instructorId;
	}
	public void setInstructorId(UUID instructorId) {
		this.instructorId = instructorId;
	}
    
    
    
}
