package school.hei.examenfinal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import school.hei.examenfinal.dto.UserDto;
import school.hei.examenfinal.model.User;
import school.hei.examenfinal.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserDto findById(String id) {

        User user = userRepository.findById(id);

        return new UserDto(
                user.getId(),
                user.getRef(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}