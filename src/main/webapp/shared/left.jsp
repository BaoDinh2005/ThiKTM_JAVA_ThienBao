<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 

<div class="card mb-3">
    <h3 class="card-header">Category</h3> 
    <div class="list-group">
        <%-- dsLoai được gửi từ Servlet (sử dụng tên biến dsLoai) --%>
        <c:forEach var="l" items="${requestScope.dsLoai}"> 
            <a href="${pageContext.request.contextPath}/san-pham?maLoai=${l.maLoai}" class="list-group-item list-group-item-action"> 
                <i class="bi bi-arrow-right-circle"></i> ${l.tenLoai} 
            </a>
        </c:forEach>
    </div>
</div>