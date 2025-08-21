<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>예산 / 진행률</title>
<%-- 공통 CSS와 새로 분리한 CSS 파일을 연결합니다. --%>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/common.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/budget.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">

</head>
<body>
	<%-- 기존 프로젝트의 헤더 모듈을 포함합니다. --%>
	<%@ include file="/WEB-INF/views/module/header.jsp"%>

	<div class="main-layout-container">
		<%-- 기존 프로젝트의 사이드바 모듈을 포함합니다. --%>
		<jsp:include page="/WEB-INF/views/commons/sidebar.jsp" />

		<div class="main-content">
			<h2 class="page-title">예산 / 진행률</h2>

			<div class="content-area">
				<div class="header-controls">
					<div class="search-bar">
						<i class="fas fa-search search-icon"></i> <input type="text"
							id="searchInput" placeholder="일감 검색">
					</div>
					<%-- PM 역할일 때만 버튼이 보이도록 JSTL c:if 태그를 사용 --%>
					<c:if test="${userRole eq 'PM'}">
						<button id="openModalBtn" class="btn-register">
							<i class="fas fa-plus-circle"></i>예산 등록
						</button>
					</c:if>
				</div>

				<div class="progress-section">
    <div class="progress-bar-container">
        <span class="progress-label">예산 현황</span>
        <div class="progress-bar-wrapper">
            <%-- style에는 소수점 값을, 화면 표시에는 반올림된 값을 사용 --%>
            <div class="progress-bar blue" style="width: ${usedPercentage > 100 ? 100 : usedPercentage}%;">
                ${roundedUsed}%
            </div>
        </div>
    </div>
    <div class="progress-bar-container">
        <span class="progress-label">잔여 예산</span>
        <div class="progress-bar-wrapper">
            <div class="progress-bar green" style="width: ${remainingPercentage < 0 ? 0 : remainingPercentage}%;">
                ${roundedRemaining}%
            </div>
        </div>
    </div>
</div>

				<div class="list-section">
					<div class="list-header">
						<div class="sort-options">
							<span class="sort-amount">사용금액 <i class="fas fa-sort"></i></span>
							<span class="sort-date">등록일 <i class="fas fa-sort"></i></span>
						</div>
					</div>
					<table>
						<thead>
							<tr>
								<th>TSK</th>
								<th>예산 사용처</th>
								<th>사용 금액</th>
								<th>등록일</th>
								<th></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${not empty budgetList}">
									<c:forEach var="item" items="${budgetList}">
										<%-- isDeleted 값이 true면 'deleted' 클래스를 추가합니다. --%>
										<tr class="budget-item ${item.deleted ? 'deleted' : ''}"
											data-id="${item.taskNumber}">
											<td>${item.taskNumber}</td>
											<td>${item.budgetUsage}</td>
											<td><fmt:formatNumber value="${item.amount}"
													pattern="#,###" /> 원</td>
											<%-- LocalDateTime을 String으로 변환한 필드를 사용합니다. --%>
											<td>${item.dateString}</td>
											<td>
												<%-- isDeleted 값이 true가 아닐 때만 삭제 버튼을 보여줍니다. --%> <c:if
													test="${!item.deleted && userRole eq 'PM'}">
													<button class="remove-btn">
														<i class="fas fa-times"></i>
													</button>
												</c:if>
											</td>
										</tr>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<tr>
										<td colspan="5" style="text-align: center; padding: 20px;">등록된
											예산 내역이 없습니다.</td>
									</tr>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
					<div class="pagination">
					<a href="#">&laquo;</a>
						<a href="#" class="active">1</a>
						<a href="#">&raquo;</a>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div id="budgetModal" class="custom-modal">

		<h2>예산 등록</h2>

		<div class="custom-modal-content">
			<form>
				<div class="custom-modal-form-group">
					<label for="taskNumberSelect">일감</label>
                <%-- 1. input -> select 태그로 변경하고 더미 데이터 추가 --%>
                <select id="taskNumberSelect" name="taskNumber">
                    <option value="TSK-A001">TSK-A001</option>
                    <option value="TSK-B002">TSK-T003</option>
                    <option value="TSK-C003">TSK-B004</option>
                    <option value="TSK-D004">TSK-H002</option>
                    <option value="TSK-E005">TSK-A002</option>
                </select>
            </div>
				<div class="custom-modal-form-group">
					<label for="amount">할당 금액</label> <input type="text" id="amount"
						name="amount" placeholder="₩1,500,000">
				</div>
				<div class="custom-modal-form-group">
					<label for="usage">사용처</label>
					<textarea id="usage" name="usage" rows="4"
						placeholder="예) AWS 서버 호스팅 비용"></textarea>
				</div>
				<div class="custom-modal-form-group">
					<label for="date">지급 날짜</label> <input type="date" id="date"
						name="date" value="2023-01-01">
				</div>
				<div class="custom-modal-form-group">
					<label for="assignee">담당자</label> <input type="text" id="assignee"
						name="assignee" placeholder="PM">
				</div>
				<div class="custom-modal-form-group">
					<label for="notes">비고</label>
					<textarea id="notes" name="notes" rows="2"></textarea>
				</div>
			</form>
		</div>

		<div class="custom-modal-buttons">
			<button type="button" id="saveBudgetBtn" class="confirm-btn">등록</button>
			<button type="button" class="cancel-btn">취소</button>
		</div>

	</div>

	<div id="modalOverlay" class="custom-modal-overlay"></div>

	<%@ include file="/WEB-INF/views/module/footer.jsp"%>

	<script>
    document.addEventListener('DOMContentLoaded', function() {
        const modal = document.getElementById('budgetModal');
        const overlay = document.getElementById('modalOverlay');
        const openModalBtn = document.getElementById('openModalBtn');
        const closeButtons = modal.querySelectorAll('.cancel-btn, .close-btn');

        // 모달 열기
        if (openModalBtn) {
            openModalBtn.addEventListener('click', () => {
                modal.querySelector('h2').textContent = '예산 등록';
                modal.querySelector('form').reset();
                modal.style.display = 'block';
                overlay.style.display = 'block';
            });
        }

        // 모달 닫기 함수
        function closeModal() {
            modal.style.display = 'none';
            overlay.style.display = 'none';
        }

        // 닫기 버튼들과 오버레이에 닫기 이벤트 추가
        closeButtons.forEach(btn => btn.addEventListener('click', closeModal));
        if(overlay) overlay.addEventListener('click', closeModal);

        // 테이블 행 클릭 시 '상세보기' 모달 열기 (시연용)
        document.querySelectorAll('.budget-item').forEach(item => {
            item.addEventListener('click', (event) => {
                if (event.target.closest('.remove-btn')) return; // 삭제 버튼 클릭 시엔 무시

                // 더미 데이터로 모달 채우기
                modal.querySelector('h2').textContent = '예산 상세 정보';
                document.getElementById('taskNumber').value = item.cells[0].textContent;
                document.getElementById('usage').value = item.cells[1].textContent;
                document.getElementById('amount').value = item.cells[2].textContent.replace(/[^0-9]/g, '');
                // 나머지 필드도 필요하다면 채울 수 있습니다.
                
                modal.style.display = 'block';
                overlay.style.display = 'block';
            });
        });

        // 삭제 버튼 기능 (화면에서만 삭제된 것처럼 처리)
        document.querySelectorAll('.remove-btn').forEach(button => {
            button.addEventListener('click', (event) => {
                event.stopPropagation(); // 부모(tr)의 클릭 이벤트 방지
                
                const row = button.closest('tr');
                const taskNumber = row.cells[0].textContent;

                if (confirm(`${taskNumber} 예산 내역을 삭제하시겠습니까?`)) {
                    alert(`${taskNumber} 예산 내역이 삭제되었습니다.`);
                    row.classList.add('deleted'); // 삭제된 스타일 적용
                    button.style.display = 'none'; // 버튼 숨기기
                }
            });
        });
        
        // 검색 기능 (화면에서 필터링)
        document.getElementById('searchInput').addEventListener('keyup', (event) => {
            const searchText = event.target.value.toLowerCase();
            document.querySelectorAll('tbody tr.budget-item').forEach(row => {
                const rowText = row.textContent.toLowerCase();
                row.style.display = rowText.includes(searchText) ? '' : 'none';
            });
        });
    });
</script>
</body>
</html>
