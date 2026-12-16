package kh.edu.istad.ecommerce.service.impl;

import kh.edu.istad.ecommerce.dto.UserCreateRequest;
import kh.edu.istad.ecommerce.dto.UserResponse;
import kh.edu.istad.ecommerce.dto.UserUpdateRequest;
import kh.edu.istad.ecommerce.mapper.UserMapper;
import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
import kh.edu.istad.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        log.info("Before mapping: {}", user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping: {}", user);

        userRepository.save(user);

        return userMapper.mapUserToUserResponse(user);
    }


    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        userRepository.delete(user);
    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {

        // Validate username
//        if (userRepository.existsByUsername(userCreateRequest.username())) {
//            throw new ResponseStatusException(
//                    HttpStatus.CONFLICT,
//                    "Username already exists"
//            );
//        }

        userRepository.findByUsernameAndIsActiveTrue(userCreateRequest.username())
                .ifPresent((user) -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Username already exists"
                    );
                });

        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId()); // @Slf4j

        return userMapper.mapUserToUserResponse(savedUser);
    }


    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }


    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }

}
