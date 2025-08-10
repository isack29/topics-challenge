package forohub.forohub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateTopicDto {

    private String title;
    private String message;
    private String author;
    private String course;

}
