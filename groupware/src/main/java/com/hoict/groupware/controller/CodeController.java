package com.hoict.groupware.controller;

import com.hoict.groupware.dto.CodeDto;
import com.hoict.groupware.service.CodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/codes")
@RequiredArgsConstructor
public class CodeController {

    private final CodeService codeService;

    @GetMapping
    public ResponseEntity<List<CodeDto>> getCodesByParentId(@RequestParam String parentId) {
        return ResponseEntity.ok(codeService.getCodesByParentId(parentId));
    }
}
