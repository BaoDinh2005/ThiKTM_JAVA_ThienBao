<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<jsp:include page="shared/header.jsp" />
<jsp:include page="shared/nav.jsp" />
<section class="bg-body-secondary text-center">
    <div class="container">
        <h1 class="jumbotron-heading text-muted">Shoes Store</h1>
        <p class="lead text-muted mb-0">CHUYÊN CUNG CẤP GIÀY THỂ THAO SỐ 1 TẠI VIỆT NAM</p>
    </div>
</section>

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
                                <strong>Thông báo:</strong> Hiện tại không có sản phẩm khuyến mãi nào.
                            </h4>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <h3 class="mt-2 mb-3">6 Sản phẩm Khuyến mãi có giá giảm dần</h3> 
                        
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