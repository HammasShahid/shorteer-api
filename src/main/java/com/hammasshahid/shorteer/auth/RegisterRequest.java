package com.hammasshahid.shorteer.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Please enter a username.")
    @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters long.")
    private String username;

    @NotBlank(message = "Please enter an email.")
    @Email(message = "Please enter a valid email address.")
    private String email;

    @NotBlank(message = "Please enter a password.")
    @Size(min = 7, message = "Password must be at least 7 characters long.")
    private String password;

    private String role;
}
