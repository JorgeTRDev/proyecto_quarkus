package pe.edu.galaxy.apps.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.galaxy.apps.dto.EstadoCita;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@Entity
@Table(name = "citas")
@AllArgsConstructor
@NoArgsConstructor
public class CitaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "mascota_id", nullable = false)
    private MascotaEntity mascota;

    private LocalDate fechaCita;

    @Enumerated(EnumType.STRING)
    private EstadoCita estado;

    private BigDecimal total;

    @OneToMany(
            mappedBy = "cita",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleCitaEntity> detalles = new ArrayList<>();
}