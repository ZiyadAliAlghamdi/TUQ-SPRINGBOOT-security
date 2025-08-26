package org.example.project3.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransferDTO {

    @NotNull(message = "fromAccountId cannot be null")
    private Integer fromAccountId;

    @NotNull(message = "toAccountId cannot be null")
    private Integer toAccountId;

    @NotNull(message = "amount cannot be null")
    @Positive(message = "amount must be above 0")
    private Double amount;
}
