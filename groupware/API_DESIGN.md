# 사용자 관리 RESTful API 엔드포인트 설계

이 문서는 사용자 관리 기능 구현에 필요한 RESTful API 엔드포인트를 정의합니다.

### 1. 사용자 목록 조회

-   **HTTP Method:** `GET`
-   **URI:** `/api/users`
-   **역할:** 사용자 목록을 검색 조건과 페이지네이션을 적용하여 조회합니다.
-   **요청 파라미터 (Query Parameters):**
    -   `page` (optional, default: `0`): 조회할 페이지 번호.
    -   `size` (optional, default: `15`): 페이지당 항목 수.
    -   `id` (optional): 검색할 사용자 ID.
    -   `name` (optional): 검색할 사용자 이름.
-   **성공 응답 (`200 OK`):**
    ```json
    {
      "content": [
        {
          "id": "user01",
          "name": "홍길동",
          "email": "gildong@example.com",
          "departmentName": "개발팀",
          "hireDate": "2023-01",
          "activeStatus": "활성"
        }
      ],
      "pageable": {
        "pageNumber": 0,
        "pageSize": 15,
        "sort": {
            "sorted": false,
            "unsorted": true,
            "empty": true
        },
        "offset": 0,
        "paged": true,
        "unpaged": false
      },
      "totalPages": 10,
      "totalElements": 150,
      "last": false,
      "numberOfElements": 15,
      "size": 15,
      "number": 0,
      "first": true,
      "empty": false
    }
    ```
-   **실패 응답 (`400 Bad Request`):** 잘못된 파라미터 요청 시.

### 2. 사용자 상세 정보 조회

-   **HTTP Method:** `GET`
-   **URI:** `/api/users/{id}`
-   **역할:** 특정 사용자의 상세 정보를 조회합니다.
-   **경로 변수 (Path Variable):**
    -   `id` (required): 조회할 사용자의 ID.
-   **성공 응답 (`200 OK`):**
    ```json
    {
      "id": "user01",
      "employeeId": "EMP001",
      "name": "홍길동",
      "workTypeCode": "WORK_FULLTIME",
      "email": "gildong@example.com",
      "phoneNumber": "010-1234-5678",
      "departmentCode": "DEPT_DEV",
      "hireDate": "2023-01",
      "address": "서울시 강남구",
      "isActive": 1
    }
    ```
-   **실패 응답 (`404 Not Found`):** 해당 ID의 사용자가 존재하지 않을 경우.

### 3. 사용자 등록

-   **HTTP Method:** `POST`
-   **URI:** `/api/users`
-   **역할:** 신규 사용자를 시스템에 등록합니다.
-   **요청 본문 (Request Body):**
    ```json
    {
      "id": "newUser",
      "employeeId": "EMP002",
      "name": "김철수",
      "workTypeCode": "WORK_CONTRACT",
      "email": "chulsu@example.com",
      "phoneNumber": "010-9876-5432",
      "departmentCode": "DEPT_HR",
      "hireDate": "2024-05",
      "address": "경기도 성남시",
      "isActive": 1
    }
    ```
-   **성공 응답 (`201 Created`):**
    -   `Location` 헤더에 생성된 리소스의 URI를 포함 (`/api/users/newUser`).
-   **실패 응답:**
    -   `400 Bad Request`: 요청 데이터 유효성 검증 실패 시.
    -   `409 Conflict`: 이미 존재하는 ID일 경우.

### 4. 사용자 정보 수정

-   **HTTP Method:** `PUT`
-   **URI:** `/api/users/{id}`
-   **역할:** 기존 사용자의 정보를 수정합니다.
-   **경로 변수 (Path Variable):**
    -   `id` (required): 수정할 사용자의 ID.
-   **요청 본문 (Request Body):** 수정할 사용자 정보 전체를 포함. (ID, 사번은 수정 불가)
    ```json
    {
      "name": "김철수",
      "workTypeCode": "WORK_FULLTIME",
      "email": "chulsu.kim@example.com",
      "phoneNumber": "010-1111-2222",
      "departmentCode": "DEPT_DEV",
      "hireDate": "2024-05",
      "address": "서울시 서초구",
      "isActive": 1
    }
    ```
-   **성공 응답 (`200 OK`):** 수정된 사용자 정보 반환.
-   **실패 응답:**
    -   `400 Bad Request`: 요청 데이터 유효성 검증 실패 시.
    -   `404 Not Found`: 해당 ID의 사용자가 존재하지 않을 경우.

### 5. 사용자 삭제 (비활성화)

-   **HTTP Method:** `DELETE`
-   **URI:** `/api/users/{id}`
-   **역할:** 사용자를 논리적으로 삭제 (Soft Delete) 처리합니다. (실제 데이터는 `is_active`를 `0`으로 업데이트)
-   **경로 변수 (Path Variable):**
    -   `id` (required): 비활성화할 사용자의 ID.
-   **성공 응답 (`204 No Content`):** 응답 본문 없음.
-   **실패 응답 (`404 Not Found`):** 해당 ID의 사용자가 존재하지 않을 경우.
