package br.projetopessoal.clinicaodontologica.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Enumerated
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double valorPago;

    @Enumerated(EnumType.STRING)
    private StatusPagemento status;

    @ManyToOne
    private Consulta consulta;
}
