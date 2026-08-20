package school.hei.examenfinal.dto;

import lombok.*;
import school.hei.examenfinal.model.ExpenseFrequency;

import java.math.BigDecimal;
import java.time.Instant;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseDto {

    private String id;

    private Instant createdAt;

    private BigDecimal amount;

    private String reason;

    private ExpenseFrequency frequency;
}