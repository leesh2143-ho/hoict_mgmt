-- MariaDB DDL for Code and User Tables

-- 공통 코드 테이블 (Code)
-- 상급 코드를 관리하여 '소속', '근무유형' 등 다양한 코드 그룹을 정의합니다.
CREATE TABLE `code` (
    `id` VARCHAR(50) NOT NULL COMMENT '코드 ID',
    `code_name` VARCHAR(100) NOT NULL COMMENT '코드명',
    `parent_code_id` VARCHAR(50) NULL COMMENT '상급코드 ID (자기 참조)',
    `description` TEXT NULL COMMENT '코드 설명',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`parent_code_id`) REFERENCES `code`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='공통 코드 정보';

-- 사용자 정보 테이블 (User)
-- 시스템 사용자의 상세 정보를 관리합니다.
CREATE TABLE `user` (
    `id` VARCHAR(50) NOT NULL COMMENT '사용자 ID (영문+숫자)',
    `employee_id` VARCHAR(50) NULL COMMENT '사번',
    `name` VARCHAR(100) NOT NULL COMMENT '이름',
    `work_type_code` VARCHAR(50) NULL COMMENT '근무유형 코드',
    `email` VARCHAR(255) NULL COMMENT '이메일',
    `phone_number` VARCHAR(20) NULL COMMENT '휴대폰번호',
    `department_code` VARCHAR(50) NULL COMMENT '소속 코드',
    `hire_date` VARCHAR(7) NULL COMMENT '입사년월 (YYYY-MM)',
    `address` VARCHAR(255) NULL COMMENT '주소',
    `is_active` TINYINT(1) NOT NULL DEFAULT 1 COMMENT '활성상태 (0: 비활성, 1: 활성)',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`work_type_code`) REFERENCES `code`(`id`),
    FOREIGN KEY (`department_code`) REFERENCES `code`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='사용자 정보';

-- 초기 데이터 예시 (선택 사항)
-- 코드 그룹 정의
INSERT INTO `code` (id, code_name, description) VALUES ('DEPT', '소속', '사용자의 소속 부서 그룹');
INSERT INTO `code` (id, code_name, description) VALUES ('WORK_TYPE', '근무유형', '사용자의 근무 형태 그룹');

-- 상세 코드 정의
INSERT INTO `code` (id, code_name, parent_code_id, description) VALUES ('DEPT_DEV', '개발팀', 'DEPT', '소프트웨어 개발 부서');
INSERT INTO `code` (id, code_name, parent_code_id, description) VALUES ('DEPT_HR', '인사팀', 'DEPT', '인사 관리 부서');
INSERT INTO `code` (id, code_name, parent_code_id, description) VALUES ('WORK_FULLTIME', '정규직', 'WORK_TYPE', '정규 근무자');
INSERT INTO `code` (id, code_name, parent_code_id, description) VALUES ('WORK_CONTRACT', '계약직', 'WORK_TYPE', '계약 근무자');
