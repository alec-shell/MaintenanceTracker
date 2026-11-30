/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.DTO.ControllerDTO;

import jakarta.validation.constraints.*;

public class RegistrationRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be 8 to 64 characters in length")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$",
            message = "Password must contain at least one digit, lowercase, uppercase, and special character"
    )
    String password;

    @NotBlank(message = "First name is required")
    String firstNm;

    @NotBlank(message = "Last name is required")
    String lastNm;

    public String getEmail() {
        return email;
    };

    public String getPassword() {
        return password;
    }

    public String getFirstNm() {
        return firstNm;
    }

    public String getLastNm() {
        return lastNm;
    }

}
