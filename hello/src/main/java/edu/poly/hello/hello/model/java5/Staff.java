package edu.poly.hello.hello.model.java5;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Staff {

    @NotBlank(message = "ID cannot be blank")
    @Size(min = 2, max = 10, message = "ID must be between 2 and 10 characters")
    private String id;

    @NotBlank(message = "Full name cannot be blank")
    @Size(min = 5, max = 50, message = "Full name must be 5–50 characters")
    private String fullname;

    @Default
    private String photo = "clb.jpg";

    @NotNull(message = "Gender is required")
    @Default
    private Boolean gender = true;

    @NotNull(message = "Birthday is required")
    @Past(message = "Birthday must be in the past")
    @DateTimeFormat(pattern = "MM/dd/yyyy")
    private Date birthday = new Date();

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    private Double salary = 12345.6789;

    @NotNull(message = "Level is required")
    @Min(value = 0, message = "Level must be >= 0")
    @Max(value = 10, message = "Level must be <= 10")
    private Integer level = 0;
}
