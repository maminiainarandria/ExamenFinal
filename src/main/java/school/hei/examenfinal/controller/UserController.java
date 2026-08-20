package school.hei.examenfinal.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import school.hei.examenfinal.dto.UserDto;
import school.hei.examenfinal.service.UserService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {


    private final UserService userService;



    @GetMapping("/{id}")
    public UserDto getUserById(
            @PathVariable String id
    ){

        return userService.findById(id);

    }

}