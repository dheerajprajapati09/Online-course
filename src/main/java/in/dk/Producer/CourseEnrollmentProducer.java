package in.dk.Producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import in.dk.Dto.CourseEnrolledEvent;

@Component
public class CourseEnrollmentProducer {

    private final KafkaTemplate<String, CourseEnrolledEvent> kafkaTemplate;

    public CourseEnrollmentProducer(KafkaTemplate<String, CourseEnrolledEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEnrollmentEvent(CourseEnrolledEvent event) {
        kafkaTemplate.send("course.enrollment", event);
    }
}
