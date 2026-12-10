<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Update Product | ShoeStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-body-tertiary d-flex flex-column min-vh-100">

<nav class="navbar navbar-dark bg-dark">
    <div class="container py-2">
        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/index.jsp">
            SOLE / ShoeStore
        </a>
        <a class="text-white text-decoration-none"
           href="${pageContext.request.contextPath}/products">
            Products
        </a>
    </div>
</nav>

<main class="container py-5 flex-grow-1">

    <p class="text-primary fw-bold small text-uppercase">
        Store management
    </p>

    <h1 class="fw-bold">Update Product</h1>
    <p class="text-secondary">Modify existing product information.</p>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <%-- Submit updated product information using POST. --%>
            <form action="${pageContext.request.contextPath}/products/update"
                  method="post" class="row g-3">

                <%-- Preserve the original product ID. --%>
                <input type="hidden" name="id"
                       value="${product.ID}">

                <div class="col-md-6">
                    <label class="form-label">Name</label>
                    <input class="form-control" name="name"
                           type="text" maxlength="20"
                           value="<c:out value='${product.name}'/>"
                           required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Description</label>
                    <input class="form-control" name="description"
                           type="text" maxlength="50"
                           value="<c:out value='${product.description}'/>"
                           required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Color</label>
                    <input class="form-control" name="color"
                           type="text" maxlength="50"
                           value="<c:out value='${product.color}'/>"
                           required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Size</label>
                    <input class="form-control" name="size"
                           type="number" min="0.01"
                           max="99999999" step="0.01"
                           value="${product.size}" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Price</label>
                    <input class="form-control" name="price"
                           type="number" min="0"
                           max="99999999" step="0.01"
                           value="${product.price}" required>
                </div>

                <div class="col-12">
                    <button class="btn btn-primary" type="submit">
                        Update Product
                    </button>

                    <a class="btn btn-secondary"
                       href="${pageContext.request.contextPath}/products">
                        Cancel
                    </a>
                </div>

            </form>
        </div>
    </div>

</main>

<footer class="border-top bg-white py-3 text-center text-secondary small">
    ShoeStore &middot; Java Web Application
</footer>

</body>
</html>