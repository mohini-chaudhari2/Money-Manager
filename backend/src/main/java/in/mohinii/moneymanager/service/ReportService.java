package in.mohinii.moneymanager.service;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ExcelService excelService;
    private final IncomeService incomeService;
    private final ExpenseService expenseService;
    private final EmailService emailService;

    public void emailExcelReport(Long profileId, String email, String type)
            throws IOException, MessagingException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        if ("income".equals(type)) {
            excelService.writeIncomesToExcel(baos, incomeService.getCurrentMonthIncomesForProfile(profileId));
            emailService.sendEmailWithAttachment(email, "Your Income Excel Report",
                    "Please find attached your income report", baos.toByteArray(), "income.xlsx");
        } else if ("expense".equals(type)) {
            excelService.writeExpensesToExcel(baos, expenseService.getCurrentMonthExpensesForProfile(profileId));
            emailService.sendEmailWithAttachment(email, "Your Expense Excel Report",
                    "Please find attached your expense report.", baos.toByteArray(), "expenses.xlsx");
        } else {
            throw new IllegalArgumentException("Unknown report type: " + type);
        }
    }
}