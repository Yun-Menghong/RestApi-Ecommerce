package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.UserCreateRequest;
import kh.edu.istad.ecommerce.dto.UserResponse;
import kh.edu.istad.ecommerce.dto.UserUpdateRequest;
import kh.edu.istad.ecommerce.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Write mapping logic
    // Source Type = User entity as parameter
    // Target Type = UserResponse dto as return type
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    User mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );

}
