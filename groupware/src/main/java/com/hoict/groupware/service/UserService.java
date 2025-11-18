package com.hoict.groupware.service;

import com.hoict.groupware.domain.Code;
import com.hoict.groupware.domain.User;
import com.hoict.groupware.dto.UserDto;
import com.hoict.groupware.repository.CodeRepository;
import com.hoict.groupware.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final CodeRepository codeRepository;

    @Transactional(readOnly = true)
    public Page<UserDto.UserResponse> getUsers(String id, String name, Pageable pageable) {
        Specification<User> spec = (root, query, cb) -> {
            var predicates = cb.conjunction();
            if (StringUtils.hasText(id)) {
                predicates = cb.and(predicates, cb.like(root.get("id"), "%" + id + "%"));
            }
            if (StringUtils.hasText(name)) {
                predicates = cb.and(predicates, cb.like(root.get("name"), "%" + name + "%"));
            }
            return predicates;
        };
        return userRepository.findAll(spec, pageable).map(UserDto.UserResponse::new);
    }

    @Transactional(readOnly = true)
    public UserDto.UserResponse getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        return new UserDto.UserResponse(user);
    }

    public User createUser(UserDto.UserRequest userRequest) {
        Code workType = codeRepository.findById(userRequest.getWorkTypeCode()).orElse(null);
        Code department = codeRepository.findById(userRequest.getDepartmentCode()).orElse(null);

        User user = new User();
        user.setId(userRequest.getId());
        user.setEmployeeId(userRequest.getEmployeeId());
        user.setName(userRequest.getName());
        user.setWorkType(workType);
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhoneNumber());
        user.setDepartment(department);
        user.setHireDate(userRequest.getHireDate());
        user.setAddress(userRequest.getAddress());
        user.setIsActive(userRequest.getIsActive());

        return userRepository.save(user);
    }

    public User updateUser(String id, UserDto.UserRequest userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));

        Code workType = codeRepository.findById(userRequest.getWorkTypeCode()).orElse(null);
        Code department = codeRepository.findById(userRequest.getDepartmentCode()).orElse(null);

        user.setEmployeeId(userRequest.getEmployeeId());
        user.setName(userRequest.getName());
        user.setWorkType(workType);
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhoneNumber());
        user.setDepartment(department);
        user.setHireDate(userRequest.getHireDate());
        user.setAddress(userRequest.getAddress());
        user.setIsActive(userRequest.getIsActive());

        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        user.setIsActive(0);
        userRepository.save(user);
    }
}
