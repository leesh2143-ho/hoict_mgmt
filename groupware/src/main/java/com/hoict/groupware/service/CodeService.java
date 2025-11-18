package com.hoict.groupware.service;

import com.hoict.groupware.dto.CodeDto;
import com.hoict.groupware.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CodeService {

    private final CodeRepository codeRepository;

    public List<CodeDto> getCodesByParentId(String parentId) {
        return codeRepository.findByParentCodeId(parentId).stream()
                .map(CodeDto::new)
                .collect(Collectors.toList());
    }
}
