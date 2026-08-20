package school.hei.examenfinal.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DonationDto extends CashFlowDto {

    private String comment;

}