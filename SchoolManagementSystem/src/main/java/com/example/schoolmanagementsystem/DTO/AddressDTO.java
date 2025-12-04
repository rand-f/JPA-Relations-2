package com.example.schoolmanagementsystem.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    @NotNull(message = "user ID can not be empty")
    private Integer userId;

    @NotEmpty(message = "area can not be empty")
    @Size(min = 3, max = 30, message = "area must be at least 3 and at most 30 characters long")
    private String area;

    @NotEmpty(message = "street can not be empty")
    @Size(min = 3, max = 30, message = "street must be at least 3 and at most 30 characters long")
    private String street;

    // I feel like building number can be optional
    private Integer buildingNumber;
}
