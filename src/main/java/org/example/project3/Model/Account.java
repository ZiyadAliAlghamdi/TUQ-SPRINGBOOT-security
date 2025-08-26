package org.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
@Entity
@Check(constraints = "balance > 0")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "accountNumber cannot be null")
    @Pattern(
            regexp = "^\\d{4}-\\d{4}-\\d{4}-\\d{4}$",
            message = "Format must be XXXX-XXXX-XXXX-XXXX"
    )
    @Column(nullable = false,unique = true)
    private String accountNumber;

    @NotNull(message = "balance cannot be null")
    @Positive(message = "balance must be positive")
    @Column(nullable = false)
    private Double balance;

    @Column(nullable = false)
    private Boolean isActive;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}
