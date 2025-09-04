package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dtos.UserDTO;
import com.example.demo.dtos.UserRequestDTO;
import com.example.demo.dtos.UserResponseDTO;
import com.example.demo.exceptions.UserNotFoundException;
import com.example.demo.exceptions.UserServiceException;
import com.example.demo.models.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.utils.ValueMapper;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {
  @Autowired
  private UserRepository userRepository;
  @Autowired
  protected BCryptPasswordEncoder encoder;

  public List<User> getAll() {
    return this.userRepository.findAll();
  }

  public UserDTO findById(String id) {
    Optional<User> user = this.userRepository.findById(id);
    if (!user.isPresent()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
    // DTO mapping
    return null;
  }

  public UserResponseDTO findByEmail(String email) {
    try {
      log.info("UserService::findByEmail excecution started");
      Optional<User> opt_user = userRepository.findByEmail(email);
      if (!opt_user.isPresent()) {
        throw new UserNotFoundException("User not found");
      }
      User user = opt_user.get();
      UserResponseDTO userDTO = ValueMapper.convertToResponseDTO(user);
      return userDTO;
    } catch (Exception e) {
      throw new UserServiceException(e.getMessage());
    }

  }

  public boolean existsByEmail(String email) {
    return this.userRepository.existsByEmail(email);
  }

  public boolean existsByUsername(String username) {
    return this.userRepository.existsByUsername(username);
  }

  public UserResponseDTO findByUsername(String username) {
    Optional<User> opt_user = userRepository.findByUsername(username);
    if (!opt_user.isPresent()) {
      throw new UserNotFoundException("User not found");
    }
    UserResponseDTO userDTO = ValueMapper.convertToResponseDTO(opt_user.get());
    return userDTO;
  }

  public void saveUser(UserRequestDTO user) {

    try {
      log.info("UserService::saveUser execution started");
      User newUser = User.builder().email(user.getEmail()).username(user.getUsername()).id(UUID.randomUUID())
          .created(LocalDateTime.now()).password(this.encoder.encode(user.getPassword())).build();
      this.userRepository.save(newUser);

    } catch (Exception e) {
      throw new UserServiceException(e.getMessage());
    }
    log.debug("UserService::saveUser execution ended");
  }

}
