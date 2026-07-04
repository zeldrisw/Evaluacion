package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "consultas")
@Data
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La fecha es obligatoria")
    private String fecha;

    @NotBlank(message = "El diagnóstico es obligatorio")
    private String diagnostico;

    @ManyToOne
    @JoinColumn(name = "medico_id")
    @ToString.Exclude
    private Medico medico;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    @ToString.Exclude
    private Paciente paciente;
}