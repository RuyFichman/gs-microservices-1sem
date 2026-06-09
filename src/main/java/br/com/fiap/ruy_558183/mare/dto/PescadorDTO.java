package br.com.fiap.ruy_558183.mare.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PescadorDTO {

    // Id não é validado: vem nulo na criação e preenchido na resposta
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ser válido")
    @Size(max = 100, message = "O email deve ter no máximo 100 caracteres")
    private String email;

    @NotBlank(message = "A modalidade é obrigatória")
    @Pattern(regexp = "ARTESANAL|ESPORTIVO|COMERCIAL",
            message = "A modalidade deve ser ARTESANAL, ESPORTIVO ou COMERCIAL")
    private String modalidade;

    @NotNull(message = "Os anos de experiência são obrigatórios")
    @Min(value = 0, message = "Anos de experiência não pode ser negativo")
    @Max(value = 100, message = "Anos de experiência não pode ser maior que 100")
    private Integer anosExperiencia;

    @NotNull(message = "A data de cadastro é obrigatória")
    @PastOrPresent(message = "A data de cadastro não pode ser futura")
    private LocalDate dataCadastro;

}
