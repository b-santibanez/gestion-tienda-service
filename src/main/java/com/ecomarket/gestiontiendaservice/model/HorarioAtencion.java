package com.ecomarket.gestiontiendaservice.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "horario_atencion")
@Data @NoArgsConstructor @AllArgsConstructor
public class HorarioAtencion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long sucursalId;
    private Integer diaSemana;
    private String horaApertura;
    private String horaCierre;
    private Boolean esFeriado;
}
