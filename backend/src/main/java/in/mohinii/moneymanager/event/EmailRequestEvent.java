package in.mohinii.moneymanager.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequestEvent {
    private String to;
    private String subject;
    private String body;
}