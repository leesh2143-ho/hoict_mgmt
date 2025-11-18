package com.hoict.groupware.dto;

import com.hoict.groupware.domain.Code;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CodeDto {
    private String id;
    private String codeName;
    private String description;

    public CodeDto(Code code) {
        this.id = code.getId();
        this.codeName = code.getCodeName();
        this.description = code.getDescription();
    }
}
