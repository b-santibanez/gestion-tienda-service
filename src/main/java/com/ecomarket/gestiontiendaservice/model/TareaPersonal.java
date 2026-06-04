package com.ecomarket.gestiontiendaservice.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarea_personal")
@Data @NoArgsConstructor @AllArgsConstructor
public class TareaPersonal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long empleadoId;
    private Long gerenteAsignadoId;
    private Long sucursalId;
    private String titulo;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "estado_id")
    private EstadoTareaPersonal estado;

    private LocalDateTime fechaAsignacion;
    private LocalDateTime fechaLimite;
}
