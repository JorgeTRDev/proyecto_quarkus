package pe.edu.galaxy.apps.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@Entity
@Table(name = "detalle_citas")
@AllArgsConstructor
@NoArgsConstructor
public class DetalleCitaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String servicio;
    private BigDecimal precio;

    @ManyToOne
    @JoinColumn(name = "cita_id", nullable = false)
    private CitaEntity cita;
}