document.addEventListener('DOMContentLoaded', () => {
    const searchBtn = document.getElementById('searchBtn');
    const searchIdInput = document.getElementById('searchId');
    const searchNameInput = document.getElementById('searchName');

    // 페이지 로드 시, 그리고 검색 버튼 클릭 시 사용자 목록 조회
    searchBtn.addEventListener('click', () => fetchUsers(0));
    fetchUsers(0);

    function fetchUsers(page) {
        const searchId = searchIdInput.value;
        const searchName = searchNameInput.value;
        const url = `/api/users?page=${page}&size=15&id=${searchId}&name=${searchName}`;

        fetch(url)
            .then(response => response.json())
            .then(data => {
                renderTable(data.content);
                renderPagination(data);
            })
            .catch(error => console.error('Error fetching users:', error));
    }

    function renderTable(users) {
        const tableBody = document.getElementById('user-table-body');
        tableBody.innerHTML = ''; // 기존 내용을 비움
        users.forEach(user => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td><a href="/user/form?id=${user.id}">${user.id}</a></td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.departmentName}</td>
                <td>${user.hireDate}</td>
                <td>${user.activeStatus}</td>
            `;
            tableBody.appendChild(row);
        });
    }

    function renderPagination(pageData) {
        const pagination = document.getElementById('pagination');
        pagination.innerHTML = ''; // 기존 내용을 비움

        if (pageData.totalPages > 0) {
            // Previous button
            const prevLi = document.createElement('li');
            prevLi.className = `page-item ${pageData.first ? 'disabled' : ''}`;
            prevLi.innerHTML = `<a class="page-link" href="#" data-page="${pageData.number - 1}">Previous</a>`;
            pagination.appendChild(prevLi);

            // Page numbers
            for (let i = 0; i < pageData.totalPages; i++) {
                const pageLi = document.createElement('li');
                pageLi.className = `page-item ${i === pageData.number ? 'active' : ''}`;
                pageLi.innerHTML = `<a class="page-link" href="#" data-page="${i}">${i + 1}</a>`;
                pagination.appendChild(pageLi);
            }

            // Next button
            const nextLi = document.createElement('li');
            nextLi.className = `page-item ${pageData.last ? 'disabled' : ''}`;
            nextLi.innerHTML = `<a class="page-link" href="#" data-page="${pageData.number + 1}">Next</a>`;
            pagination.appendChild(nextLi);

            // Add event listeners to pagination links
            pagination.querySelectorAll('.page-link').forEach(link => {
                link.addEventListener('click', (e) => {
                    e.preventDefault();
                    const page = parseInt(e.target.dataset.page);
                    if (!isNaN(page) && !e.target.parentElement.classList.contains('disabled')) {
                        fetchUsers(page);
                    }
                });
            });
        }
    }
});
