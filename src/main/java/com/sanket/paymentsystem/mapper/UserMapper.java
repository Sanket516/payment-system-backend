package com.sanket.paymentsystem.mapper;

import com.sanket.paymentsystem.dto.UserResponseDto;
import com.sanket.paymentsystem.model.User;

public class UserMapper {
  public static UserResponseDto toDTO(User user) {
    UserResponseDto dto = new UserResponseDto();
    dto.setId(user.getId());
    dto.setName(user.getName());
    dto.setEmail(user.getEmail());
    dto.setCreatedAt(user.getCreatedAt());
    return dto;
  }
}