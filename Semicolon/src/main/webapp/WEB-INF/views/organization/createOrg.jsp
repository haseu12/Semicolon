<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LINKED - 조직 생성</title>
    <!-- CSS 파일은 경로에 따라 알맞게 수정해주세요. -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/createOrg.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
</head>
<body>
    <%@ include file="/WEB-INF/views/module/header.jsp" %>
    <div class="main-layout-container">
        <!-- 사이드바 모듈은 현재 파일에 맞춰 그대로 유지합니다. -->
        <jsp:include page="/WEB-INF/views/commons/orgsidebar.jsp" />

        <div class="main-content">
            <div class="page-title">
                <h2>조직 생성</h2>
            </div>
            
            <!-- 성공/실패 메시지 표시 영역 -->
            <div class="message-container">
                <%-- Controller에서 모델에 담아 보낸 메시지를 출력합니다. --%>
                <% if (request.getAttribute("message") != null) { %>
                    <div class="success-message">
                        <%= request.getAttribute("message") %>
                    </div>
                <% } %>
                <% if (request.getAttribute("error") != null) { %>
                    <div class="error-message">
                        <%= request.getAttribute("error") %>
                    </div>
                <% } %>
            </div>

            <div class="org-create-form-container">
                <form id="orgCreateForm" action="${pageContext.request.contextPath}/org/create" method="post">
                    <div class="form-grid-container">
                        <div class="form-group">
                            <label for="orName">조직 이름</label>
                            <input type="text" id="orName" name="orName" placeholder="조직 이름" required>
                        </div>
                        <div class="form-group">
                            <label for="orCategory">조직 카테고리</label>
                            <!-- [수정됨] 조직 성격에 맞는 카테고리로 옵션을 변경했습니다. -->
                            <select id="orCategory" name="orCategory">
                                <option value="IT/소프트웨어" selected>IT/소프트웨어</option>
                                <option value="게임 개발">게임 개발</option>
                                <option value="웹/앱 서비스">웹/앱 서비스</option>
                                <option value="스터디/동아리">스터디/동아리</option>
                                <option value="개인/포트폴리오">개인/포트폴리오</option>
                            </select>
                        </div>
                        
                        <div class="form-group">
                            <label for="orIsPublic">공개 여부</label>
                            <select id="orIsPublic" name="orIsPublic">
                                <option value="공개" selected>공개</option>
                                <option value="비공개">비공개</option>
                            </select>
                        </div>

                        <!-- '대표 프로젝트'와 '연결 주소' 필드는 제거된 상태를 유지합니다. -->

                        <div class="form-group full-width">
                            <label for="orIntroduce">조직 설명</label>
                            <textarea id="orIntroduce" name="orIntroduce" rows="4" placeholder="내용을 입력하세요."></textarea>
                        </div>

                        <div class="form-group full-width">
                            <label for="memberInvite">멤버 초대</label>
                            <input type="text" id="memberInvite" name="memberInvite" placeholder="멤버 ID를 쉼표(,)로 구분하여 입력하세요." oninput="updateInvitedMembers(this)">
                            <div id="invitedMembers" class="invited-members">
                                <!-- 초대된 멤버 ID가 태그 형태로 표시될 영역 -->
                            </div>
                        </div>

                        <div class="form-buttons full-width">
                            <button type="submit" class="confirm-btn">확인</button>
                            <button type="button" class="cancel-btn" onclick="location.href='${pageContext.request.contextPath}/mainPage'">취소</button>
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </div>
    <%@ include file="/WEB-INF/views/module/footer.jsp" %>
    
    <!-- 멤버 초대 텍스트를 태그로 변환하는 스크립트 -->
    <script>
        function updateInvitedMembers(input) {
            const container = document.getElementById('invitedMembers');
            container.innerHTML = ''; // 기존 내용 초기화
            const memberIds = input.value.split(',').map(id => id.trim()).filter(id => id !== '');
            
            memberIds.forEach(id => {
                const tag = document.createElement('span');
                tag.className = 'member-tag';
                tag.innerHTML = `${id} <i class="fas fa-times remove-tag" onclick="removeMemberTag(this, '${id}')"></i>`;
                container.appendChild(tag);
            });
        }

        function removeMemberTag(element, memberIdToRemove) {
            const input = document.getElementById('memberInvite');
            const newMemberIds = input.value.split(',').map(id => id.trim()).filter(id => id !== '' && id !== memberIdToRemove).join(', ');
            input.value = newMemberIds;
            updateInvitedMembers(input);
        }
    </script>
</body>
</html>
