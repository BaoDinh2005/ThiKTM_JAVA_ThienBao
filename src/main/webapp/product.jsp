<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<jsp:include page="shared/header.jsp" />
<jsp:include page="shared/nav.jsp" />

<div class="container" id="main-content">
    <div class="row">

        <div class="col-sm-2">
            <jsp:include page="shared/left.jsp" />        
        </div>

        <div class="col-sm-10">        
            <div class="row">        
                
                <c:choose>
                    <c:when test="${empty requestScope.dsSanPham}"> 
                        <div class="col-12">
                            <h4 class="alert alert-warning">
                                <strong>Thông báo:</strong> Hiện tại không tìm thấy sản phẩm nào trong danh mục này.
                            </h4>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <%-- CÂU 2: Hiển thị tiêu đề và thống kê --%>
                        <div class="col-12">
                            <h4 class="alert alert-primary">${TieuDe}</h4>
                        </div>
                        
                        <c:forEach var="sp" items="${requestScope.dsSanPham}"> 
                            <div class="col-12 col-md-6 col-lg-4">
                                <div class="card mb-2">
                                    <div class="card-header">
                                        ${sp.tenSP} 
                                    </div>
                                    <div class="card-body">
                                        <img class="card-img" 
                                             src="${pageContext.request.contextPath}/assets/images/products/${sp.hinh}" 
                                             alt="Hình ảnh giày">         
                                    </div>
                                    <div class="card-footer">
                                        <div class="row">
                                            <div class="col">
                                                <p class="btn btn-danger btn-block">
                                                    <fmt:formatNumber value="${sp.donGia}" pattern="#,##0 VNĐ" /> 
                                                </p>
                                            </div>
                                            <div class="col text-end">
                                                <a href="${pageContext.request.contextPath}/them-gio-hang?maSp=${sp.maSP}" 
                                                   class="btn btn-success btn-block">Add to cart</a> 
                                            </div>
                                        </div>
                                    </div>
                                </div>          
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>

            </div>        
        </div>

    </div>
</div>
<jsp:include page="shared/footer.jsp" />