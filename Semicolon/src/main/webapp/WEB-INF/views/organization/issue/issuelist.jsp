<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>이슈 목록</title>

<%-- CSS 파일 로드: 순서가 중요합니다 (일반적으로 공통 -> 특정) --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css"> <%-- 모든 페이지에 적용될 공통 CSS --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/sidebar.css"> <%-- 사이드바 전용 CSS --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/issuelist.css"> <%-- 이슈 목록 페이지 전용 CSS --%>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css"> <%-- 아이콘 라이브러리 --%>

<style>
    
</style>
</head>
<body>
    <%-- 1. 헤더 포함 --%>
    <%@ include file="/WEB-INF/views/module/header.jsp" %>

    <%-- 2. 메인 레이아웃 컨테이너 (사이드바 + 실제 콘텐츠) --%>
    <div class="main-layout-container">
        <%-- 2.1. 사이드바 포함 --%>
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp" />

        <%-- 2.2. 실제 페이지 콘텐츠 영역 --%>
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
                                        <tr>
                                            <td><i class="status-icon fas fa-circle ${issue.status.toLowerCase()}"></i></td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/main/issue/${issue.issueId}" class="issue-title-link">
                                                    ${issue.issueName}
                                                </a>
                                            </td>
                                            <td><span class="status-badge ${issue.status.toLowerCase()}-badge">${issue.status}</span></td>
                                            <td>${issue.urgency}</td>
                                            <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                                        </tr>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <tr><td colspan="5" style="text-align: center; padding: 20px;">등록된 이슈가 없습니다.</td></tr>
                                </c:otherwise>
                            </c:choose>

                            <%-- 개발/테스트를 위한 임시 데이터 (실제 데이터 연동 시 삭제) --%>
                            <%-- <tr>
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
                            </tr> --%>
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
    </div> <%-- /main-layout-container --%>

    <%-- 모달 관련 div와 스크립트 (이 페이지에만 필요하므로 여기에 유지) --%>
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

    <%-- 3. 푸터 포함 --%>
    <%@ include file="/WEB-INF/views/module/footer.jsp" %>

    <%-- 4. 페이지에 필요한 JS 파일들 --%>
    <script src="${pageContext.request.contextPath}/resources/js/common.js"></script>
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