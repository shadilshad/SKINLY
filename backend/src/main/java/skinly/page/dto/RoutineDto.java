package skinly.page.dto;
import lombok.Data;
import java.util.List;

@Data
public class RoutineDto {
    private List<String> morning;
    private List<String> evening;
}