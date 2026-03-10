package skinly.page.dto;
import lombok.Data;
import java.util.List;

@Data
public class AnswerSubmissionDto {
    private List<Long> answerIds; // list of selected answer IDs
}