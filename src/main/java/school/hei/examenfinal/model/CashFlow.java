package school.hei.examenfinal.model;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.Instant;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class CashFlow {

    private String id;

    private Instant createdAt;

    private BigDecimal amount;
}