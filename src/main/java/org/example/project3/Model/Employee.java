package org.example.project3.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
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
@Entity

@Check(constraints = "salary > 0")
public class Employee {

    @Id
    private Integer id;

    @NotEmpty(message = "position cannot be empty")
    @Column(nullable = false)
    private String position;

    @NotNull(message = "salary cannot be null")
    @Column(nullable = false)
    @Positive(message = "salary must be positive number")
    private Double salary;

    @OneToOne
    @MapsId
    private User user;
}
