package in.mohinii.moneymanager.kafka;


import in.mohinii.moneymanager.event.ExcelReportRequestEvent;
import in.mohinii.moneymanager.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(name = "app.kafka.enabled", havingValue = "true", matchIfMissing = true)
public class ReportConsumer {

    private final ReportService reportService;

    @KafkaListener(topics = KafkaTopics.EXCEL_REPORT_REQUESTS, groupId = "money-manager-excel")
    public void handleReportRequest(ExcelReportRequestEvent event) throws Exception {
        reportService.emailExcelReport(event.getProfileId(), event.getEmail(), event.getType());
        log.info("{} report emailed to {}", event.getType(), event.getEmail());
    }
}