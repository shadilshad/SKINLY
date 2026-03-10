package skinly.page.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product")
@Data
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category; // cleanser, serum, moisturizer, sunscreen

    @Enumerated(EnumType.STRING)
    @Column(name = "time_of_day")
    private RoutineStep.TimeOfDay timeOfDay; // MORNING, EVENING, BOTH

    @ManyToOne
    @JoinColumn(name = "skin_type_id")
    private SkinType skinType; // if null, suitable for all
}