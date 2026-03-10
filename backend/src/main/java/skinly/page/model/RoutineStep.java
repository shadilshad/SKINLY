package skinly.page.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "routine_step")
@Data
@NoArgsConstructor
public class RoutineStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "skin_type_id", nullable = false)
    private SkinType skinType;

    @Column(nullable = false)
    private String stepDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "time_of_day", nullable = false)
    private TimeOfDay timeOfDay; // MORNING, EVENING

    @Column(name = "step_order")
    private Integer stepOrder;

    public enum TimeOfDay {
        MORNING, EVENING
    }
}