package skinly.page.service;
import skinly.page.dto.QuestionDto;
import skinly.page.model.Answer;
import skinly.page.model.Question;
import skinly.page.model.SkinType;
import skinly.page.model.User;
import skinly.page.repository.AnswerRepository;
import skinly.page.repository.QuestionRepository;
import skinly.page.repository.SkinTypeRepository;
import skinly.page.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class QuizService {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private SkinTypeRepository skinTypeRepository;

    @Autowired
    private UserRepository userRepository;

    public List<QuestionDto> getAllQuestions() {
        List<Question> questions = questionRepository.findAllByOrderByOrderIndexAsc();
        return questions.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    private QuestionDto convertToDto(Question question) {
        QuestionDto dto = new QuestionDto();
        dto.setId(question.getId());
        dto.setQuestionText(question.getQuestionText());
        List<QuestionDto.AnswerDto> answerDtos = question.getAnswers().stream()
                .map(a -> {
                    QuestionDto.AnswerDto ad = new QuestionDto.AnswerDto();
                    ad.setId(a.getId());
                    ad.setAnswerText(a.getAnswerText());
                    return ad;
                })
                .collect(Collectors.toList());
        dto.setAnswers(answerDtos);
        return dto;
    }

    @Transactional
    public SkinType determineSkinType(Long userId, List<Long> answerIds) {
        List<Answer> answers = answerRepository.findAllById(answerIds);
        // Count frequency of each skin type from answers
        Map<SkinType, Long> count = answers.stream()
                .map(Answer::getSkinType)
                .collect(Collectors.groupingBy(st -> st, Collectors.counting()));

        // Find skin type with max count
        SkinType determined = count.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        if (determined != null) {
            User user = userRepository.findById(userId).orElseThrow();
            user.setSkinType(determined);
            userRepository.save(user);
        }
        return determined;
    }
}