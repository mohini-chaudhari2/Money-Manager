package in.mohinii.moneymanager.kafka;



import in.mohinii.moneymanager.event.EmailRequestEvent;
import in.mohinii.moneymanager.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(name = "app.kafka.enabled", havingValue = "true", matchIfMissing = true)
public class EmailConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = KafkaTopics.EMAIL_REQUESTS, groupId = "money-manager-email")
    public void handleEmailRequest(EmailRequestEvent event) {
        emailService.sendEmail(event.getTo(), event.getSubject(), event.getBody());
        log.info("Email sent to {}", event.getTo());
    }
}