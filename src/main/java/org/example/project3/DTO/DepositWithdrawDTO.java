package org.example.project3.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepositWithdrawDTO {

    @NotNull(message = "accountId cannot be null")
    private Integer accountId;

    @NotNull(message = "amount cannot be null")
    @Positive(message = "amount must be above 0")
    private Double amount;
}
