<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>이슈 목록</title>
    <%-- CSS 파일 로드: 순서가 중요합니다 (공통 -> 특정) --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css"> <%-- 공통 레이아웃, 헤더, 푸터, 사이드바, 공통 모달 스타일 --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/issuelist.css"> <%-- 이슈 목록 페이지 전용 스타일 --%>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css"> <%-- 아이콘 라이브러리 --%>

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
                                <th></th> <%-- 상태 아이콘을 위한 빈 열 --%>
                                <th>이슈 명</th>
                                <th>상태</th>
                                <th>긴급도</th>
                                <th>담당자</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${not empty issueList}">
                                    <c:forEach var="issue" items="${issueList}">
                                        <%-- IssueDto의 status 값을 기반으로 CSS 클래스 결정 --%>
                                        <%-- 한글 상태명과 CSS 클래스명을 일치시켜야 함 (예: '진행 중' -> '진행중') --%>
                                        <c:set var="statusClass" value="${issue.status.replace(' ', '')}" />
                                        <c:set var="statusBadgeClass" value="${issue.status.replace(' ', '')}-badge" />

                                        <tr>
                                            <td><i class="status-icon fas fa-circle ${statusClass}"></i></td>
                                            <td>
                                                <%-- ${issue.issueId}를 사용하여 상세 페이지 URL 생성 --%>
                                                <a href="${pageContext.request.contextPath}/main/issuelist/${issue.issueId}" class="issue-title-link">
                                                    ${issue.issueName}
                                                </a>
                                            </td>
                                            <td><span class="status-badge ${statusBadgeClass}">${issue.status}</span></td>
                                            <td>${issue.urgency}</td>
                                            <td><img src="${pageContext.request.contextPath}/resources/images/user_avatar.png" alt="User" class="user-avatar"></td>
                                        </tr>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <tr><td colspan="5" style="text-align: center; padding: 20px;">등록된 이슈가 없습니다.</td></tr>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>

                <%-- 페이지네이션 div는 제거되었습니다. --%>
                <%-- <div class="pagination"> ... </div> --%>

            </div> <%-- /content-area --%>
        </div> <%-- /main-content --%>
    </div> <%-- /main-layout-container --%>

    <%-- 새 이슈 생성 모달 HTML --%>
    <div id="createIssueModal" class="modal">
        <h2>새 이슈 생성</h2>
        <div class="modal-content">
            <label for="newIssueName">이슈 이름</label>
            <input type="text" id="newIssueName" placeholder="이슈 제목을 입력하세요">

            <label for="newIssueDescription">이슈 설명</label>
            <textarea id="newIssueDescription" placeholder="상세 설명을 입력하세요"></textarea>

            <label for="statusSelect">진행도</label> <%-- '상태' 대신 '진행도'로 표기 --%>
            <select id="statusSelect">
                <option value="">선택</option>
                <option value="진행 중">진행 중</option>
                <option value="완료">완료</option>
                <option value="검토 중">검토 중</option>
                <option value="대기 중">대기 중</option>
            </select>

            <label for="urgencySelect">긴급도</label> <%-- '긴급도' 필드 추가 --%>
            <select id="urgencySelect">
                <option value="">선택</option>
                <option value="Critical">Critical</option>
                <option value="High">High</option>
                <option value="Moderate">Moderate</option>
                <option value="Minor">Minor</option>
            </select>

            <label for="taskNameSelect">일감이름</label>
            <select id="taskNameSelect">
                <option value="">선택</option>
                <option value="Task-알파">Task-알파</option>
                <option value="Task-베타">Task-베타</option>
                <option value="Task-감마">Task-감마</option>
                <option value="Task-델타">Task-델타</option>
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
    <%-- <script src="${pageContext.request.contextPath}/resources/js/common.js"></script> --%>
    <script>
        // 모달 열기 함수 (새 이슈 생성)
        function openCreateIssueModal() {
            document.getElementById('createIssueModal').style.display = 'block';
            document.getElementById('modalOverlay').style.display = 'block';
            document.body.classList.add('modal-active');
        }

        // 모달 닫기 함수 (새 이슈 생성)
        function closeCreateIssueModal() {
            document.getElementById('createIssueModal').style.display = 'none';
            document.getElementById('modalOverlay').style.display = 'none';
            document.body.classList.remove('modal-active');
        }

        // 오버레이 클릭 시 모달 닫기
        document.getElementById('modalOverlay').addEventListener('click', closeCreateIssueModal);

        // 검색 아이콘 클릭 시 입력 필드 포커스
        document.querySelector('.search-bar .search-icon').addEventListener('click', function() {
            document.querySelector('.search-bar input[type="text"]').focus();
        });

        // 사이드바 활성화 클래스 추가
        document.addEventListener('DOMContentLoaded', function() {
            var currentPath = window.location.pathname;
            var sidebarLinks = document.querySelectorAll('.sidebar-menu li a');

            sidebarLinks.forEach(function(link) {
                var linkPath = link.getAttribute('href');
                if (linkPath && currentPath.includes('/main/issue')) { // 현재 URL에 '/main/issue'가 포함되면
                    if (linkPath.includes('ISSUE')) { // 해당 링크의 텍스트가 'ISSUE'인 경우 활성화
                        link.parentElement.classList.add('active');
                    }
                }
            });
        });
    </script>
</body>
</html>