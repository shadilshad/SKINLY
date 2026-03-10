package skinly.page.dto;
import lombok.Data;
import java.util.List;

@Data
public class QuestionDto {
    private Long id;
    private String questionText;
    private List<AnswerDto> answers;

    @Data
    public static class AnswerDto {
        private Long id;
        private String answerText;
    }
}