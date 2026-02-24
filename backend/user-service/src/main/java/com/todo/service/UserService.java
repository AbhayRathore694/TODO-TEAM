package com.todo.service;

import java.util.List;
import com.todo.dto.*;

public interface UserService {

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(Long id, UserUpdateDTO dto);

}