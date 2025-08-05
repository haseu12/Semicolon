<%-- sidebar.jsp --%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="sidebar-container">
    <ul class="sidebar-menu">
        <li><a href="#"><i class="fas fa-tasks"></i> TASK</a></li>
        <li class="active">
            <a href="${pageContext.request.contextPath}/main/issuelist">
                <i class="fas fa-bug"></i> ISSUE
            </a>
        </li>
        <li><a href="#"><i class="fas fa-chart-bar"></i> GANTT</a></li>
        <li><a href="#"><i class="fas fa-calendar-alt"></i> CALENDAR</a></li>
        <li><a href="#"><i class="fas fa-handshake"></i> MEETING</a></li>
        <li><a href="#"><i class="fas fa-chart-line"></i> BUDGET & PROGRESS</a></li>
        <li><a href="#"><i class="fas fa-file-alt"></i> REPORT</a></li>
        <!-- <li><a href="#"><i class="fas fa-share-alt"></i> SHARE</a></li> -->
    </ul>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        var currentPath = window.location.pathname;
        var sidebarLinks = document.querySelectorAll('.sidebar-menu li a');

        sidebarLinks.forEach(function(link) {
            var linkPath = link.getAttribute('href');
            if (linkPath && currentPath.includes('/main/issuelist')) {
                if (link.textContent.trim() === 'ISSUE' || linkPath === '${pageContext.request.contextPath}/main/issuelist') {
                    link.parentElement.classList.add('active');
                }
            } else {
                link.parentElement.classList.remove('active');
            }
        });
    });
</script>