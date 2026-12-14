package tn.esprit.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie : donnees retournees par l'API lors de la consultation d'un client.
 * L'email, le numero de permis, la date d'inscription et les reservations ne sont pas exposes.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDto {

    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
}
