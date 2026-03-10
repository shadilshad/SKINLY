package skinly.page.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "diet_tip")
@Data
@NoArgsConstructor
public class DietTip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "skin_type_id", nullable = false)
    private SkinType skinType;

    @Column(nullable = false)
    private String tip;
}