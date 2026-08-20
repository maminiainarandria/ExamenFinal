package school.hei.examenfinal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private String id;

    private String ref;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;
}