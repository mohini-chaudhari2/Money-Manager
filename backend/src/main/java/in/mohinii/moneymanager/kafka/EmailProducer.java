package in.mohinii.moneymanager.kafka;


import in.mohinii.moneymanager.event.EmailRequestEvent;
import in.mohinii.moneymanager.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final EmailService emailService;

    @Value("${app.kafka.enabled:true}")
    private boolean kafkaEnabled;

    public void sendEmail(String to, String subject, String body) {
        if (!kafkaEnabled) {
            emailService.sendEmail(to, subject, body);
            return;
        }
        kafkaTemplate.send(KafkaTopics.EMAIL_REQUESTS, to, new EmailRequestEvent(to, subject, body))
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.warn("Kafka unavailable, sending email directly to {}: {}", to, ex.getMessage());
                        try {
                            emailService.sendEmail(to, subject, body);
                        } catch (Exception e) {
                            log.error("Direct email to {} failed: {}", to, e.getMessage());
                        }
                    }
                });
    }
}