package com.hoict.groupware.dto;

import com.hoict.groupware.domain.User;
import com.hoict.groupware.domain.Code;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class UserDto {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserRequest {
        @NotBlank(message = "ID는 필수입니다.")
        private String id;

        private String employeeId;

        @NotBlank(message = "이름은 필수입니다.")
        private String name;

        @NotBlank(message = "근무유형은 필수입니다.")
        private String workTypeCode;

        @Email(message = "유효한 이메일 형식이 아닙니다.")
        private String email;

        @Pattern(regexp = "^\\d{3}-\\d{3,4}-\\d{4}$", message = "휴대폰번호 형식이 올바르지 않습니다. (000-0000-0000)")
        private String phoneNumber;

        @NotBlank(message = "소속은 필수입니다.")
        private String departmentCode;

        @Pattern(regexp = "^\\d{4}-\\d{2}$", message = "입사년월 형식이 올바르지 않습니다. (YYYY-MM)")
        private String hireDate;

        private String address;
        private Integer isActive;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserResponse {
        private String id;
        private String employeeId;
        private String name;
        private String workTypeCode;
        private String workTypeName;
        private String email;
        private String phoneNumber;
        private String departmentCode;
        private String departmentName;
        private String hireDate;
        private String address;
        private String activeStatus;

        public UserResponse(User user) {
            this.id = user.getId();
            this.employeeId = user.getEmployeeId();
            this.name = user.getName();
            if (user.getWorkType() != null) {
                this.workTypeCode = user.getWorkType().getId();
                this.workTypeName = user.getWorkType().getCodeName();
            }
            this.email = user.getEmail();
            this.phoneNumber = user.getPhoneNumber();
            if (user.getDepartment() != null) {
                this.departmentCode = user.getDepartment().getId();
                this.departmentName = user.getDepartment().getCodeName();
            }
            this.hireDate = user.getHireDate();
            this.address = user.getAddress();
            this.activeStatus = user.getIsActive() == 1 ? "활성" : "비활성";
        }
    }
}
