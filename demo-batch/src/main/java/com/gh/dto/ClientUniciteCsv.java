package com.gh.dto;




import lombok.*;

/**
 * Représente une ligne du fichier CSV.
 * Séparé de l'entité pour respecter le principe de séparation.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientUniciteCsv {

    private String clientId;
    private String firstName;
    private String lastName;
    private String email;
    private String country;
}
