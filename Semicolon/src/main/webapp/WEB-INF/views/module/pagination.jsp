<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!-- c:if 사용을 위한 태그 라이브러리 추가 (이미 있다면 무시) -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<style>
/* AdminLTE의 pagination 스타일을 덮어쓰기 위한 커스텀 CSS */
.pagination {
    display: flex;
    justify-content: center;
    padding-left: 0;
    list-style: none;
    border-radius: 0.25rem;
    margin: 1rem 0 !important; /* AdminLTE의 margin을 덮어쓰기 위해 !important 사용 */
}

.page-item:first-child .page-link {
    border-top-left-radius: 0.25rem;
    border-bottom-left-radius: 0.25rem;
}

.page-item:last-child .page-link {
    border-top-right-radius: 0.25rem;
    border-bottom-right-radius: 0.25rem;
}

.page-item {
    margin: 0 2px; /* 페이지 번호 간 간격 추가 */
}

.page-link {
    position: relative;
    display: block;
    padding: 0.5rem 0.75rem;
    line-height: 1.25;
    color: #495057; /* 폰트 색상 */
    background-color: #fff;
    border: 1px solid #dee2e6;
    text-decoration: none;
}

.page-link:hover {
    color: #0056b3;
    background-color: #e9ecef;
    border-color: #dee2e6;
}

.page-item.active .page-link {
    z-index: 1;
    color: #fff;
    background-color: #007bff; /* 활성화된 페이지 배경색 */
    border-color: #007bff;
    box-shadow: 0 0.125rem 0.25rem rgba(0, 123, 255, 0.25); /* 활성화된 페이지에 그림자 효과 */
}

/* 폰트어썸 아이콘 스타일 조정 */
.page-link i.fas {
    font-size: 0.75rem; /* 아이콘 크기 조절 */
}
</style>
    
<!-- pagination -->
<nav aria-label="Navigation">
	<ul class="pagination justify-content-center m-0">
		<li class="page-item">
			<a class="page-link" href="javascript:search_list(1);">
				<i class="fas fa-angle-double-left"></i>
			</a>
		</li>
		<li class="page-item">
			<a class="page-link" href="javascript:search_list(${pageMaker.prev ? pageMaker.startPage-1 : pageMaker.page});">
				<i class="fas fa-angle-left"></i>
			</a>
		</li>
		
		<c:forEach var="pageNum" begin="${pageMaker.startPage }" end="${pageMaker.endPage }" >
			<li class="page-item ${pageMaker.page == pageNum?'active':''}">
				<a class="page-link" href="javascript:search_list(${pageNum });">
					${pageNum }
				</a>
			</li>
		</c:forEach>
		
		<li class="page-item">
			<a class="page-link" href="javascript:search_list(${pageMaker.next ? pageMaker.endPage+1 : pageMaker.page});">
				<i class="fas fa-angle-right"></i>
			</a>
		</li>
		<li class="page-item">
			<a class="page-link" href="javascript:search_list(${pageMaker.realEndPage });">
				<i class="fas fa-angle-double-right"></i>
			</a>
		</li>			
	</ul>
</nav>


<form id="jobForm" style="display:none;">	
	<input type='text' name="page" value="1" />
	<input type='text' name="perPageNum" value=""/>
	<input type='text' name="searchType" value="" />
	<input type='text' name="keyword" value="" />
</form>
<script>
function search_list(page){
	let perPageNum = document.querySelector('select[name="perPageNum"]').value;
	let searchType = document.querySelector('select[name="searchType"]').value;
	let keyword = document.querySelector('input[name="keyword"]').value;
	
	//alert(perPageNum+":"+searchType+":"+keyword);
	
	let form = document.querySelector("#jobForm");
	form.perPageNum.value=perPageNum;
	form.searchType.value = searchType;
	form.keyword.value = keyword;
	form.page.value = page;
	
	//console.log($(form).serialize());
	form.submit();
	
}

</script>
