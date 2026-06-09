package br.com.fiap.ruy_558183.mare.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroPescaDTO {

    private Long id;

    @NotBlank(message = "A espécie capturada é obrigatória")
    @Size(min = 2, max = 100, message = "A espécie deve ter entre 2 e 100 caracteres")
    private String especieCapturada;

    @NotBlank(message = "O local da pesca é obrigatório")
    @Size(min = 3, max = 150, message = "O local deve ter entre 3 e 150 caracteres")
    private String localPesca;

    @NotNull(message = "O peso total é obrigatório")
    @DecimalMin(value = "0.01", message = "O peso deve ser maior que zero")
    @DecimalMax(value = "10000.0", message = "O peso não pode ultrapassar 10.000 kg")
    private Double pesoTotalKg;

    @NotNull(message = "A data da pesca é obrigatória")
    @PastOrPresent(message = "A data da pesca não pode ser futura")
    private LocalDate dataPesca;

    @NotBlank(message = "As condições do mar são obrigatórias")
    @Pattern(regexp = "CALMO|MODERADO|AGITADO",
            message = "Condições do mar devem ser CALMO, MODERADO ou AGITADO")
    private String condicoesMar;

    @NotNull(message = "O id do pescador é obrigatório")
    @Positive(message = "O id do pescador deve ser positivo")
    private Long pescadorId;

}
