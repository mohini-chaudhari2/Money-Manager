package in.mohinii.moneymanager.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExcelReportRequestEvent {
    private Long profileId;
    private String email;
    private String type; // "income" or "expense"
}