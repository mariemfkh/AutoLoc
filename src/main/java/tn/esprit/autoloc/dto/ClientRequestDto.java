package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entree : donnees recues lors de la creation d'un client.
 * Le nom et le prenom sont obligatoires, l'email et le telephone sont facultatifs.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 50, message = "Le nom ne doit pas depasser 50 caracteres")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    @Size(max = 50, message = "Le prenom ne doit pas depasser 50 caracteres")
    private String prenom;

    @Email(message = "Format d'email invalide")
    @Size(max = 100, message = "L'email ne doit pas depasser 100 caracteres")
    private String email;       // facultatif

    @Size(max = 20, message = "Le telephone ne doit pas depasser 20 caracteres")
    private String telephone;   // facultatif
}
