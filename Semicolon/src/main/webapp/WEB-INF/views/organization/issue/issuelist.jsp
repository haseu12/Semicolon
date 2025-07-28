<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<html>
<head>
<meta charset="UTF-8">
<%-- 공통 CSS 파일 연결 --%>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/sidebar.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/issuelist.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">

<style>
        /* 추가적으로 issueList.jsp에만 적용될 스타일이 있다면 여기에 작성 */
        /*
        .temporary-main-header는 issueList.jsp에서 제거하기로 했으니
        CSS에서도 이 부분을 삭제하는 것을 고려할 수 있습니다.
        만약 남겨둘 예정이라면 여기에 위치시키세요.
        */
        .temporary-main-header {
            display: flex;
            justify-content: flex-end;
            padding-bottom: 20px;
            margin-bottom: 20px;
        }
        .temporary-main-header .nav-item {
            font-size: 16px;
            font-weight: bold;
            margin-left: 30px;
            color: #555;
            text-decoration: none;
        }
        .temporary-main-header .nav-item:hover {
            color: #6A3CD7;
        }
    </style>
</head>
<body>
    <div class="wrapper">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp" /> 

        <div class="main-content">
            <h2 class="page-title">이슈</h2> <%-- "이슈" 페이지 제목 --%>

            <div class="content-area">
                <div class="issue-controls">
                    <div class="search-bar">
                        <i class="fas fa-search search-icon"></i>
                        <input type="text" placeholder="이슈 검색">
                    </div>
                    <button class="create-issue-btn" onclick="openCreateIssueModal()">
                        <i class="fas fa-plus-circle"></i> 새 이슈
                    </button>
                </div>

                <div class="issue-list-container">
                    <table class="issue-table">
                        <thead>
                            <tr>
                                <th></th>
                                <th>이슈 명</th>
                                <th>상태</th>
                                <th>긴급도</th>
                                <th>담당자</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%-- 실제 데이터 루프 (컨트롤러에서 issueList 모델을 전달해야 함) --%>
                            <c:choose>
                                <c:when test="${not empty issueList}">
                                    <c:forEach var="issue" items="${issueList}">
                                        <%-- <tr>
                                            <td><i class="status-icon fas fa-circle ${issue.status.toLowerCase()}"></i></td>
                                            <td>
                                                이슈 상세 페이지로 이동하는 링크
                                                <a href="${pageContext.request.contextPath}/main/issue/${issue.issueId}" class="issue-title-link">
                                                    ${issue.issueName}
                                                </a>
                                            </td>
                                            <td><span class="status-badge ${issue.status.toLowerCase()}-badge">${issue.status}</span></td>
                                            <td>${issue.urgency}</td>
                                            <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                                        </tr> --%>
                                    </c:forEach>
                                </c:when>
                                
                            </c:choose>

                            <%-- 개발/테스트를 위한 임시 데이터 (실제 데이터 연동 시 삭제) --%>
                            <tr>
                                <td><i class="status-icon fas fa-circle ongoing"></i></td>
                                <td><a href="${pageContext.request.contextPath}/main/issue/ISU-220" class="issue-title-link">ISU-220 긴급 오류 발생</a></td>
                                <td><span class="status-badge ongoing-badge">Ongoing</span></td>
                                <td>Critical</td>
                                <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                            </tr>
                            <tr>
                                <td><i class="status-icon fas fa-circle completed"></i></td>
                                <td><a href="${pageContext.request.contextPath}/main/issue/ISU-210" class="issue-title-link">ISU-210 로그인 기능 개선</a></td>
                                <td><span class="status-badge completed-badge">Completed</span></td>
                                <td>Moderate</td>
                                <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                            </tr>
                             <tr>
                                <td><i class="status-icon fas fa-circle inreview"></i></td>
                                <td><a href="${pageContext.request.contextPath}/main/issue/ISU-205" class="issue-title-link">ISU-205 UI/UX 디자인 개선</a></td>
                                <td><span class="status-badge inreview-badge">In review</span></td>
                                <td>Minor</td>
                                <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                            </tr>
                             <tr>
                                <td><i class="status-icon fas fa-circle pending"></i></td>
                                <td><a href="${pageContext.request.contextPath}/main/issue/ISU-198" class="issue-title-link">ISU-198 데이터베이스 연동 문제</a></td>
                                <td><span class="status-badge pending-badge">Pending</span></td>
                                <td>High</td>
                                <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="pagination">
                    <a href="#" class="page-link prev-next">&lt;&lt;</a>
                    <a href="#" class="page-link prev-next">&lt;</a>
                    <a href="#" class="page-link active">1</a>
                    <a href="#" class="page-link">2</a>
                    <a href="#" class="page-link">3</a>
                    <a href="#" class="page-link prev-next">&gt;</a>
                    <a href="#" class="page-link prev-next">&gt;&gt;</a>
                </div>

            </div> <%-- /content-area --%>
        </div> <%-- /main-content --%>
    </div> <%-- /wrapper --%>

    <div id="createIssueModal" class="modal">
        <h2>새 이슈 생성</h2>
        <div class="modal-content">
            <label for="newIssueName">이슈 이름</label>
            <input type="text" id="newIssueName" placeholder="이슈 제목을 입력하세요">

            <label for="newIssueDescription">이슈 설명</label>
            <textarea id="newIssueDescription" placeholder="상세 설명을 입력하세요"></textarea>

            <label for="prioritySelect">우선순위</label>
            <select id="prioritySelect">
                <option value="">선택</option>
                <option value="critical">Critical</option>
                <option value="high">High</option>
                <option value="moderate">Moderate</option>
                <option value="minor">Minor</option>
            </select>

            <label for="taskSelect">일감이름</label>
            <select id="taskSelect">
                <option value="">선택</option>
                <option value="task1">Task-001</option>
                <option value="task2">Task-002</option>
            </select>
        </div>
        <div class="modal-buttons">
            <button class="confirm-btn">확인</button>
            <button class="cancel-btn" onclick="closeCreateIssueModal()">취소</button>
        </div>
    </div>
    <div id="modalOverlay" class="modal-overlay"></div>

    <script>
        // 모달 열기 함수
        function openCreateIssueModal() {
            document.getElementById('createIssueModal').style.display = 'block';
            document.getElementById('modalOverlay').style.display = 'block';
            document.body.classList.add('modal-active'); // 배경 블러 효과
        }

        // 모달 닫기 함수
        function closeCreateIssueModal() {
            document.getElementById('createIssueModal').style.display = 'none';
            document.getElementById('modalOverlay').style.display = 'none';
            document.body.classList.remove('modal-active'); // 배경 블러 효과 제거
        }

        // 오버레이 클릭 시 모달 닫기 (선택 사항)
        document.getElementById('modalOverlay').addEventListener('click', closeCreateIssueModal);

        // 검색 아이콘 클릭 시 입력 필드 포커스
        document.querySelector('.search-bar .search-icon').addEventListener('click', function() {
            document.querySelector('.search-bar input[type="text"]').focus();
        });
    </script>
</body>
</html>