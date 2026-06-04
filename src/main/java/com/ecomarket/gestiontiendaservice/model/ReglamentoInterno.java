package com.ecomarket.gestiontiendaservice.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "reglamento_interno")
@Data @NoArgsConstructor @AllArgsConstructor
public class ReglamentoInterno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long sucursalId;
    private Integer version;
    private String tituloSeccion;
    private String contenidoLegal;
    private LocalDateTime fechaVigencia;
}
