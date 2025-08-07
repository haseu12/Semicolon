<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LINKED - 메인 페이지</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/createOrg.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
</head>
<body>
	<%@ include file="/WEB-INF/views/module/header.jsp" %>
    <div class="main-layout-container">
            <jsp:include page="/WEB-INF/views/common/orgsidebar.jsp" />

            <div class="main-content">
            	<div class="page-title">
    <h2>조직 생성</h2>
</div>

<div class="org-create-form-container">
    <form id="orgCreateForm" action="#" method="post">
        
        <div class="form-row">
            <div class="form-group">
                <label for="orgName">조직 이름</label>
                <input type="text" id="orgName" name="orgName" placeholder="SEMICOLON" required>
            </div>
            <div class="form-group">
                <label for="orgCategory">조직 카테고리</label>
                <select id="orgCategory" name="orgCategory">
                    <option value="개발/디자인/마케팅" selected>개발/디자인/마케팅</option>
                    <option value="기획">기획</option>
                    <option value="운영">운영</option>
                </select>
            </div>
            <div class="form-group">
                <label for="orgPublic">공개 여부</label>
                <select id="orgPublic" name="orgPublic">
                    <option value="공개" selected>공개</option>
                    <option value="비공개">비공개</option>
                </select>
            </div>
        </div>

        <div class="form-group">
            <label for="orgIntroduce">조직 설명</label>
            <textarea id="orgIntroduce" name="orgIntroduce" rows="4" placeholder="내용을 입력하세요."></textarea>
        </div>

        <div class="form-group">
            <label for="memberInvite">멤버 초대</label>
            <input type="text" id="memberInvite" name="memberInvite" placeholder="멤버 ID를 입력하세요.">
            <div id="invitedMembers" class="invited-members">
                <span class="invited-tag">qwer12 <span class="remove-member">&times;</span></span>
                <span class="invited-tag">jhoon123 <span class="remove-member">&times;</span></span>
            </div>
        </div>

        <div class="form-group">
            <label for="startDate">활동 시작일</label>
            <input type="date" id="startDate" name="startDate">
        </div>

        <div class="form-buttons">
            <button type="submit" class="confirm-btn">확인</button>
            <button type="button" class="cancel-btn">취소</button>
        </div>
    </form>
</div>
            </div>
        </div>
    </div>

    <%@ include file="/WEB-INF/views/module/footer.jsp" %>

</body>
</html>