# 사용자 관리 핵심 비즈니스 로직 설계

이 문서는 사용자 관리 모듈의 핵심 백엔드 로직, 특히 사용자 목록 조회와 사용자 삭제(Soft Delete) 기능에 대한 구현 방향을 제시합니다.

### 1. 사용자 목록 조회 로직 (소속/활성상태 변환 및 페이지네이션)

이 기능은 `GET /api/users` 엔드포인트와 연결됩니다. 검색 조건(ID, 이름), 페이지네이션 정보(페이지 번호, 페이지 크기)를 입력받아 처리합니다.

#### 의사 코드 (Pseudo-code)

```
function getUsers(searchCriteria, pageable):
  // 1. 동적 쿼리 생성을 위한 기반 SQL 준비
  baseQuery = "SELECT u.id, u.name, u.email, c.code_name AS departmentName, u.hire_date, u.is_active FROM user u LEFT JOIN code c ON u.department_code = c.id"

  // 2. 검색 조건(ID, 이름)에 따라 WHERE 절 추가
  conditions = []
  if searchCriteria.id is not empty:
    conditions.add("u.id LIKE :id")
  if searchCriteria.name is not empty:
    conditions.add("u.name LIKE :name")

  if conditions is not empty:
    baseQuery += " WHERE " + join(conditions, " AND ")

  // 3. 페이지네이션을 적용하여 데이터 조회 (Spring Data JPA 예시)
  // Pageable 객체는 페이지 번호, 크기, 정렬 정보를 포함
  pagedResult = executeQuery(baseQuery, searchCriteria, pageable)

  // 4. 조회된 데이터 후처리 (활성상태 텍스트 변환)
  transformedContent = pagedResult.content.map(user -> {
    user.activeStatus = (user.is_active == 1) ? "활성" : "비활성"
    return user
  })

  // 5. 최종 결과(변환된 데이터 목록 + 페이지 정보) 반환
  return new Page(transformedContent, pagedResult.pageable, pagedResult.totalElements)
```

#### SQL 쿼리 예시 (MariaDB)

아래 쿼리는 `user` 테이블과 `code` 테이블을 `LEFT JOIN`하여 소속 코드(`department_code`)를 소속명(`code_name`)으로 변환합니다. `CASE` 문을 사용하여 `is_active` 컬럼 값을 '활성' 또는 '비활성' 텍스트로 변환합니다.

```sql
SELECT
    u.id,
    u.name,
    u.email,
    c.code_name AS departmentName, -- 소속 코드명을 가져옴
    u.hire_date,
    CASE
        WHEN u.is_active = 1 THEN '활성'
        ELSE '비활성'
    END AS activeStatus -- 활성 상태를 텍스트로 변환
FROM
    `user` u
LEFT JOIN
    `code` c ON u.department_code = c.id
WHERE
    -- 검색 조건 (필요시 추가)
    -- u.id LIKE '%search_id%' AND u.name LIKE '%search_name%'
ORDER BY
    u.hire_date DESC -- 예시 정렬 조건
LIMIT 15 OFFSET 0; -- 페이지당 15건, 첫 페이지
```
*   **LIMIT/OFFSET:** 페이지네이션을 구현하는 핵심 부분입니다. `OFFSET`은 `(페이지번호 * 페이지크기)`로 계산됩니다.

### 2. 사용자 삭제 (Soft Delete) 로직

이 기능은 `DELETE /api/users/{id}` 엔드포인트와 연결됩니다. 데이터베이스에서 레코드를 실제로 삭제하는 대신, `is_active` 플래그를 `0`으로 업데이트하여 비활성 상태로 만듭니다.

#### 의사 코드 (Pseudo-code)

```
function softDeleteUser(userId):
  // 1. 트랜잭션 시작 (데이터 일관성 보장)
  beginTransaction()

  try:
    // 2. ID를 기반으로 사용자 조회
    user = findUserById(userId)

    // 3. 사용자가 존재하지 않으면 예외 처리
    if user is null:
      throw new UserNotFoundException("사용자를 찾을 수 없습니다: " + userId)

    // 4. 사용자의 활성 상태를 0(비활성)으로 변경
    user.is_active = 0

    // 5. 변경된 사용자 정보 저장
    save(user)

    // 6. 트랜잭션 커밋
    commitTransaction()

    // 7. 성공적으로 처리되었음을 반환
    return success

  catch Exception as e:
    // 8. 오류 발생 시 트랜잭션 롤백
    rollbackTransaction()
    // 9. 오류 로깅 및 예외 전파
    logError(e)
    throw e
```

#### SQL 쿼리 예시 (MariaDB)

`DELETE` 구문 대신 `UPDATE` 구문을 사용하여 `is_active` 컬럼의 값만 변경합니다.

```sql
UPDATE `user`
SET
    is_active = 0 -- 활성 상태를 '비활성'으로 변경
WHERE
    id = 'some_user_id'; -- 대상 사용자의 ID
```

*   **트랜잭션 관리:** 이 작업은 단일 `UPDATE` 문으로 구성되므로, 서비스 계층에서 `@Transactional` 어노테이션(Spring 기준)을 사용하여 메서드 전체를 하나의 트랜잭션으로 묶는 것이 좋습니다. 이렇게 하면 데이터베이스 업데이트 중 예외가 발생할 경우 자동으로 롤백되어 데이터의 일관성을 보장할 수 있습니다.
