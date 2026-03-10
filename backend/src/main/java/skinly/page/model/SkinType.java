package skinly.page.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "skin_type")
@Data
@NoArgsConstructor
public class SkinType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // oily, dry, combination, sensitive

    private String description;

    @OneToMany(mappedBy = "skinType")
    private List<RoutineStep> routineSteps;

    @OneToMany(mappedBy = "skinType")
    private List<Product> products;

    @OneToMany(mappedBy = "skinType")
    private List<DietTip> dietTips;
}