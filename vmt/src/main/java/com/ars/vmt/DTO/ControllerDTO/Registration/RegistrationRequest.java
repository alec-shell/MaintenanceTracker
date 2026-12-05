/**
 * 11/28/2026   Class created.
 */

package com.ars.vmt.DTO.ControllerDTO.Registration;

import jakarta.validation.constraints.*;

public class RegistrationRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be 8 to 64 characters in length")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$",
            message = "Password must contain at least one digit, lowercase, uppercase, and special character"
    )
    private String password;

    @NotBlank(message = "First name is required")
    private String firstNm;

    @NotBlank(message = "Last name is required")
    private String lastNm;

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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFirstNm(String firstNm) {
        this.firstNm = firstNm;
    }

    public void setLastNm(String lastNm) {
        this.lastNm = lastNm;
    }

}
