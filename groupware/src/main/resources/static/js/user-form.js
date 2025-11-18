document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('user-form');
    const formTitle = document.getElementById('form-title');
    const idInput = document.getElementById('id');
    const idDisplayInput = document.getElementById('id-display');
    const deleteBtn = document.getElementById('deleteBtn');

    const urlParams = new URLSearchParams(window.location.search);
    const userId = urlParams.get('id');

    // Load codes for dropdowns
    loadCodes('WORK_TYPE', 'workTypeCode');
    loadCodes('DEPT', 'departmentCode');

    if (userId) {
        // Edit mode
        formTitle.textContent = '사용자 수정';
        idDisplayInput.readOnly = true;
        deleteBtn.style.display = 'inline-block';
        fetchUserData(userId);
    } else {
        // Create mode
        formTitle.textContent = '사용자 등록';
    }

    form.addEventListener('submit', (e) => {
        e.preventDefault();
        saveUser();
    });

    deleteBtn.addEventListener('click', () => {
        if (confirm('정말로 이 사용자를 삭제하시겠습니까?')) {
            deleteUser(userId);
        }
    });

    function loadCodes(parentId, selectId) {
        fetch(`/api/codes?parentId=${parentId}`)
            .then(response => response.json())
            .then(data => {
                const select = document.getElementById(selectId);
                data.forEach(code => {
                    const option = document.createElement('option');
                    option.value = code.id;
                    option.textContent = code.codeName;
                    select.appendChild(option);
                });
            });
    }

    function fetchUserData(id) {
        fetch(`/api/users/${id}`)
            .then(response => response.json())
            .then(user => {
                idInput.value = user.id;
                idDisplayInput.value = user.id;
                document.getElementById('employeeId').value = user.employeeId;
                document.getElementById('name').value = user.name;
                document.getElementById('workTypeCode').value = user.workTypeCode;
                document.getElementById('email').value = user.email;
                document.getElementById('phoneNumber').value = user.phoneNumber;
                document.getElementById('departmentCode').value = user.departmentCode;
                document.getElementById('hireDate').value = user.hireDate;
                document.getElementById('address').value = user.address;
                document.getElementById('isActive').value = user.activeStatus === '활성' ? 1 : 0;
            });
    }

    function saveUser() {
        const formData = new FormData(form);
        const user = Object.fromEntries(formData.entries());

        // Use the hidden 'id' for the actual data, not the display one
        if(userId) {
            user.id = userId;
        } else {
            user.id = idDisplayInput.value;
        }


        const method = userId ? 'PUT' : 'POST';
        const url = userId ? `/api/users/${userId}` : '/api/users';

        fetch(url, {
            method: method,
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(user)
        })
        .then(response => {
            if (response.ok) {
                alert('사용자 정보가 성공적으로 저장되었습니다.');
                window.location.href = '/user/list';
            } else {
                alert('저장 중 오류가 발생했습니다.');
            }
        });
    }

    function deleteUser(id) {
        fetch(`/api/users/${id}`, {
            method: 'DELETE'
        })
        .then(response => {
            if (response.ok) {
                alert('사용자가 성공적으로 삭제되었습니다.');
                window.location.href = '/user/list';
            } else {
                alert('삭제 중 오류가 발생했습니다.');
            }
        });
    }
});
