package com.ham.HotelAppManagement.Controller;

import com.ham.HotelAppManagement.Dto.UserRequestDto;
import com.ham.HotelAppManagement.Dto.UserResponseDto;
import com.ham.HotelAppManagement.Mapper.UserMapper;
import com.ham.HotelAppManagement.Model.Role;
import com.ham.HotelAppManagement.Model.User;
import com.ham.HotelAppManagement.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id) {
        return UserMapper.toResponseDto(userService.getUserById(id));
    }

    @PostMapping
    public UserResponseDto createUser(@RequestBody UserRequestDto dto) {

        User user = UserMapper.toEntity(dto);

        // default role
        user.setRole(Role.CUSTOMER);

        return UserMapper.toResponseDto(userService.createUser(user));
    }

    @PutMapping("/{id}")
    public UserResponseDto updateUser(@PathVariable Long id,
                                      @RequestBody UserRequestDto dto) {

        User user = UserMapper.toEntity(dto);
        return UserMapper.toResponseDto(userService.updateUser(id, user));
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}