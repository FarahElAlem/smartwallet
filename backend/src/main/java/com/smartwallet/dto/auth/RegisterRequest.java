package com.smartwallet.dto.auth;

import jakarta.validation.constraints.*;

public record RegisterRequest(

    @NotBlank(message = "Le nom est obligatoire")
    String fullName,

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Email invalide")
    String email,

    @NotBlank(message = "Le téléphone est obligatoire")
    @Pattern(regexp = "^0[67]\\d{8}$", message = "Téléphone invalide")
    String phone,

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 8, max = 72, message = "Le mot de passe doit contenir entre 8 et 72 caractères")
    String password) {
	

}
