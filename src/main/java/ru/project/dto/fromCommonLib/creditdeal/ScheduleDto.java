package ru.project.dto.fromCommonLib.creditdeal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDto {
    @NotNull @Min(1)
    private Integer paymentNumber;

    @NotBlank
    private String paymentDate;

    @NotBlank
    private BigDecimal paymentAmount;
}
