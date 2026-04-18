package br.com.robsonlazaro.gestao_vagas.modules.candidate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Data
public class CandidateEntity {

    private UUID id;
    private String name;

    @NotBlank()
    @Pattern(regexp = "^\\S+", message = "O campo [username] não deve conter espaço")
    private String username;

    @Email(message = "O Campo [e-mail] deve conter um e-mail válido")
    private String email;

    @Length(min = 8, max = 15)
    private String password;

    private String description;
    private String curriculum;


}
