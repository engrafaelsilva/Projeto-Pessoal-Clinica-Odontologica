package br.projetopessoal.clinicaodontologica.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consulta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    @ManyToOne
    private Paciente paciente;

    @ManyToOne
    private Dentista dentista;

    @ManyToOne
    private Procedimento procedimento;

    @Enumerated(EnumType.STRING)
    private StatusConsulta status;
}
