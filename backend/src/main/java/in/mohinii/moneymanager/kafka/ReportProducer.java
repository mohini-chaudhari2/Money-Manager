package in.mohinii.moneymanager.kafka;


import in.mohinii.moneymanager.event.ExcelReportRequestEvent;
import in.mohinii.moneymanager.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ReportService reportService;

    @Value("${app.kafka.enabled:true}")
    private boolean kafkaEnabled;

    public void requestExcelReport(Long profileId, String email, String type) {
        if (!kafkaEnabled) {
            sendDirectly(profileId, email, type);
            return;
        }
        kafkaTemplate.send(KafkaTopics.EXCEL_REPORT_REQUESTS, email,
                        new ExcelReportRequestEvent(profileId, email, type))
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.warn("Kafka unavailable, generating report directly: {}", ex.getMessage());
                        sendDirectly(profileId, email, type);
                    }
                });
    }

    private void sendDirectly(Long profileId, String email, String type) {
        try {
            reportService.emailExcelReport(profileId, email, type);
        } catch (Exception e) {
            log.error("Direct report email failed: {}", e.getMessage());
        }
    }
}