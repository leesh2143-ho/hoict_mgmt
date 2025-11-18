package com.hoict.groupware.repository;

import com.hoict.groupware.domain.Code;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CodeRepository extends JpaRepository<Code, String> {
    List<Code> findByParentCodeId(String parentCodeId);
}
