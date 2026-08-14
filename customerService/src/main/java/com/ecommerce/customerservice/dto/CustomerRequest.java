package com.ecommerce.customerservice.dto;

import com.ecommerce.customerservice.model.Address;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Date;

public record CustomerRequest(
        @NotNull(message = "first name should not be null")
        String firstName,
        @NotNull(message = "last name should not be null")
        String lastName,
        @NotNull(message = "dob should not be null")
        LocalDate dob,
        @NotNull(message = "email should not be null and should be unique")
        String email,
        @NotNull(message = "phone number should not be null")
        String phone,
        String nationalId,
        Address address

) {
}
