<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>이슈 상세</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/issuedetail.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
</head>
<body>
    <%@ include file="/WEB-INF/views/module/header.jsp" %>

    <div class="main-layout-container">
        <jsp:include page="/WEB-INF/views/common/sidebar.jsp" />

        <div class="main-content">
            <div class="page-header">
                <h2 class="page-title">이슈 상세</h2>
                <div class="action-buttons">
                    <button class="btn btn-primary" onclick="openEditIssueModal()"><i class="fas fa-edit"></i> 이슈 수정</button>
                    <button class="btn btn-danger" onclick="confirmIssueDeletion()"><i class="fas fa-trash-alt"></i> 이슈 삭제</button>
                </div>
            </div>

            <div class="issue-detail-card">
                <div class="detail-section">
                    <label for="issueName">이슈이름</label>
                    <input type="text" id="issueName" value="${issue.issueName}" readonly>
                </div>
                <div class="detail-section">
                    <label for="taskName">일감이름</label>
                    <div class="task-link-wrapper">
                        <a href="${pageContext.request.contextPath}/main/task/${issue.taskId}" id="taskNameLink" class="task-name-link">
                            ${issue.taskName}
                            <span class="click-hint">(클릭하면 해당일감으로 이동합니다.)</span>
                        </a>
                    </div>
                </div>
                <div class="detail-section">
                    <label for="issueContent">이슈내용</label>
                    <textarea id="issueContent" rows="5" readonly>${issue.issueContent}</textarea>
                </div>
                <div class="detail-section status-urgency-group">
                    <div class="detail-field">
                        <label for="detailStatus">진행도</label>
                        <input type="text" id="detailStatus" value="${issue.status}" readonly>
                    </div>
                    <div class="detail-field">
                        <label for="detailUrgency">긴급도</label>
                        <input type="text" id="detailUrgency" value="${issue.urgency}" readonly>
                    </div>
                </div>


                <div class="comments-section">
                    <h3>댓글</h3>
                    <div class="comment-input-area">
                        <textarea placeholder="댓글을 입력하세요" rows="2"></textarea>
                        <button class="btn btn-secondary">추가하기</button>
                    </div>
                    <div class="comment-list">
                        <c:choose>
                            <c:when test="${not empty issue.comments}">
                                <c:forEach var="comment" items="${issue.comments}">
                                    <div class="comment-item">
                                        <span class="comment-author">${comment.author}</span> <span class="comment-time">${comment.time}</span>
                                        <button class="comment-options-btn"><i class="fas fa-ellipsis-h"></i></button>
                                        <p class="comment-text">${comment.content}</p>
                                    </div>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <div style="text-align: center; color: #888; padding: 15px;">아직 댓글이 없습니다.</div>
                            </c:otherwise>
                        </c:choose>

                    </div>
                </div>

                <div class="form-actions">
                    <button class="btn btn-primary">확인</button>
                    <button class="btn btn-cancel" onclick="window.history.back()">취소</button>
                </div>
            </div>
        </div> <%-- /main-content --%>
    </div> <%-- /main-layout-container --%>

    <%-- 이슈 수정 모달 HTML (새 이슈 생성 모달과 유사) --%>
    <div id="editIssueModal" class="modal">
        <h2>이슈 수정</h2>
        <div class="modal-content">
            <label for="editIssueName">이슈 이름</label>
            <input type="text" id="editIssueName" value="${issue.issueName}">

            <label for="editIssueContent">이슈 내용</label>
            <textarea id="editIssueContent" rows="5">${issue.issueContent}</textarea>

            <label for="editStatusSelect">진행도</label>
            <select id="editStatusSelect">
                <option value="진행 중" <c:if test="${issue.status eq '진행 중'}">selected</c:if>>진행 중</option>
                <option value="완료" <c:if test="${issue.status eq '완료'}">selected</c:if>>완료</option>
                <option value="검토 중" <c:if test="${issue.status eq '검토 중'}">selected</c:if>>검토 중</option>
                <option value="대기 중" <c:if test="${issue.status eq '대기 중'}">selected</c:if>>대기 중</option>
            </select>

            <label for="editUrgencySelect">긴급도</label>
            <select id="editUrgencySelect">
                <option value="Critical" <c:if test="${issue.urgency eq 'Critical'}">selected</c:if>>Critical</option>
                <option value="High" <c:if test="${issue.urgency eq 'High'}">selected</c:if>>High</option>
                <option value="Moderate" <c:if test="${issue.urgency eq 'Moderate'}">selected</c:if>>Moderate</option>
                <option value="Minor" <c:if test="${issue.urgency eq 'Minor'}">selected</c:if>>Minor</option>
            </select>
        </div>
        <div class="modal-buttons">
            <button class="confirm-btn">확인</button>
            <button class="cancel-btn" onclick="closeEditIssueModal()">취소</button>
        </div>
    </div>
    <div id="modalOverlayEdit" class="modal-overlay"></div>

    <%@ include file="/WEB-INF/views/module/footer.jsp" %>

    <script src="${pageContext.request.contextPath}/resources/js/common.js"></script>
    <script>
        // DOMContentLoaded 이벤트 리스너는 여기서 시작하고,
        // 사이드바 활성화 로직만 포함합니다.
        document.addEventListener('DOMContentLoaded', function() {
            var currentPath = window.location.pathname;
            var sidebarLinks = document.querySelectorAll('.sidebar-menu li a');

            sidebarLinks.forEach(function(link) {
                var linkPath = link.getAttribute('href');
                if (linkPath && currentPath.includes('/main/issue')) {
                    if (linkPath.includes('ISSUE')) {
                        link.parentElement.classList.add('active');
                    }
                }
            });
        }); // <-- 이 닫는 괄호가 DOMContentLoaded의 끝입니다.

        // 모든 전역 함수들은 DOMContentLoaded 블록 바깥에 정의되어야 합니다.
        // 이슈 수정 모달 열기 함수
        function openEditIssueModal() {
            document.getElementById('editIssueModal').style.display = 'block';
            document.getElementById('modalOverlayEdit').style.display = 'block';
            document.body.classList.add('modal-active');
        }

        // 이슈 수정 모달 닫기 함수
        function closeEditIssueModal() {
            document.getElementById('editIssueModal').style.display = 'none';
            document.getElementById('modalOverlayEdit').style.display = 'none';
            document.body.classList.remove('modal-active');
        }

        // 수정 모달 오버레이 클릭 시 모달 닫기
        document.getElementById('modalOverlayEdit').addEventListener('click', closeEditIssueModal);

        // ===============================================
        // 일감 이름 클릭 기능 추가
        // ===============================================
        var taskNameLink = document.getElementById('taskNameLink');
        if (taskNameLink) {
            taskNameLink.addEventListener('click', function(event) {
                event.preventDefault(); // 기본 링크 이동 방지

                // 실제 일감 페이지로 이동할 URL (IssueDto에 taskId가 제대로 할당되었다면)
                // var taskDetailUrl = "${pageContext.request.contextPath}/main/task/${issue.taskId}";
                var taskDetailUrl = this.href; // <a> 태그의 href 값을 가져와서 사용
                if (taskDetailUrl === "${pageContext.request.contextPath}/main/task/") { // taskId가 비어있을 경우 (더미 데이터 등)
                     taskDetailUrl = "#"; // 임시로 '#' 또는 다른 의미 없는 URL
                }


                console.log("일감 클릭됨. 이동할 URL: " + taskDetailUrl);
                alert("일감 상세 페이지로 이동합니다. (현재는 더미 링크일 수 있습니다)");

                // 실제 이동 시 아래 주석 해제 (event.preventDefault() 주석 처리 시)
                // window.location.href = taskDetailUrl;
            });
        }
        
        // ===============================================
        // 새롭게 추가되는 이슈 삭제 확인 함수
        // ===============================================
        function confirmIssueDeletion() {
            var isConfirmed = confirm("해당 이슈를 삭제하시겠습니까?");

            if (isConfirmed) {
                console.log("이슈 ID: ${issue.issueId} 삭제 요청됨");
                alert("이슈가 삭제되었습니다. (실제 삭제 로직은 미구현)");
                window.location.href = "${pageContext.request.contextPath}/main/issuelist"; // 삭제 후 이슈 목록으로 이동
            } else {
                alert("이슈 삭제가 취소되었습니다.");
            }
        }
    </script>
</body>
</html>