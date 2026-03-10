package skinly.page.dto;
import lombok.Data;

@Data
public class UserProfileDto {
    private String username;
    private String email;
    private String skinType;
    private Integer age;
    private String lifestyle;
}