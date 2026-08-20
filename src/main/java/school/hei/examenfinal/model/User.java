package school.hei.examenfinal.model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private String id;

    private String ref;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;
}
