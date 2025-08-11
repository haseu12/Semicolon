<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>팀원 목록</title>
    <!-- CSS 파일 연결 -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/member.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <style>
        /* 상태 배지 스타일 */
        .status-badge {
            display: inline-block;
            padding: 4px 8px;
            border-radius: 12px;
            font-size: 0.85em;
            color: #fff;
            font-weight: bold;
        }
        .status-active {
            background-color: #28a745;
        }
        .status-away {
            background-color: #ffc107;
        }
    </style>
</head>
<body>
    <%@ include file="/WEB-INF/views/module/header.jsp" %>
    <div class="main-layout-container">
        <!-- orgsidebar.jsp를 재사용하여 기존 사이드바를 포함 -->
        <jsp:include page="/WEB-INF/views/common/orgsidebar.jsp" />

        <div class="main-content">
            <div class="member-list-container">
                <div class="member-list-header">
                    <h2>팀원 목록</h2>
                </div>
                
                <table class="member-list-table">
                    <thead>
                        <tr>
                            <th>아이디</th>
                            <th>역할</th>
                            <th>활동분야</th>
                            <th>상태</th>
                        </tr>
                    </thead>
                    <tbody>
                        <!-- 컨트롤러에서 전달받은 멤버 목록을 JSTL을 사용하여 출력합니다. -->
                        <c:forEach var="member" items="${members}">
                            <tr>
                                <!-- DTO 필드명에 맞게 userId로 수정 -->
                                <td><a href="#">${member.userId}</a></td>
                                <!-- DTO 필드명에 맞게 memberRole로 수정 -->
                                <td>${member.memberRole}</td>
                                <!-- DTO 필드명에 맞게 major로 수정 -->
                                <td>${member.major}</td>
                                <td>
                                    <c:choose>
                                        <!-- DTO 필드명에 맞게 status로 수정 -->
                                        <c:when test="${member.status eq 'active'}">
                                            <span class="status-badge status-active">활동중</span>
                                        </c:when>
                                        <c:when test="${member.status eq 'away'}">
                                            <span class="status-badge status-away">휴식</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-badge">알 수 없음</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <%@ include file="/WEB-INF/views/module/footer.jsp" %>
</body>
</html>
