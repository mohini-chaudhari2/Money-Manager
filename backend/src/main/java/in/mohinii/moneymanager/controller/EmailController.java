package in.mohinii.moneymanager.controller;


import in.mohinii.moneymanager.entity.ProfileEntity;
import in.mohinii.moneymanager.kafka.ReportProducer;
import in.mohinii.moneymanager.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/email")
@RequiredArgsConstructor
public class EmailController {

    private final ReportProducer reportProducer;
    private final ProfileService profileService;

    @GetMapping("/income-excel")
    public ResponseEntity<Map<String, String>> emailIncomeExcel() {
        ProfileEntity profile = profileService.getCurrentProfile();
        reportProducer.requestExcelReport(profile.getId(), profile.getEmail(), "income");
        return ResponseEntity.accepted().body(Map.of(
                "message", "Your income report is being prepared and will be emailed shortly."));
    }

    @GetMapping("/expense-excel")
    public ResponseEntity<Map<String, String>> emailExpenseExcel() {
        ProfileEntity profile = profileService.getCurrentProfile();
        reportProducer.requestExcelReport(profile.getId(), profile.getEmail(), "expense");
        return ResponseEntity.accepted().body(Map.of(
                "message", "Your expense report is being prepared and will be emailed shortly."));
    }
}