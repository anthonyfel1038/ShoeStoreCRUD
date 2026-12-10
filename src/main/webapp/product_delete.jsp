<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Delete Product | ShoeStore</title>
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

    <h1 class="fw-bold">Delete Product</h1>
    <p class="text-secondary">Remove a product from the inventory.</p>

    <div class="alert alert-warning">
        Are you sure you want to delete this product?
        This action cannot be undone.
    </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <%-- Display the selected product before deletion. --%>

            <h2 class="h5 mb-4">Product Details</h2>

            <p><strong>ID:</strong>
                <c:out value="${product.ID}"/>
            </p>

            <p><strong>Name:</strong>
                <c:out value="${product.name}"/>
            </p>

            <p><strong>Description:</strong>
                <c:out value="${product.description}"/>
            </p>

            <p><strong>Color:</strong>
                <c:out value="${product.color}"/>
            </p>

            <p><strong>Size:</strong>
                <c:out value="${product.size}"/>
            </p>

            <p><strong>Price:</strong>
                $<c:out value="${product.price}"/>
            </p>

            <%-- Delete the selected product using HTTP POST. --%>

            <form action="${pageContext.request.contextPath}/products/delete"
                  method="post">

                <input type="hidden" name="id"
                       value="${product.ID}">

                <button class="btn btn-danger" type="submit">
                    Confirm Delete
                </button>

                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/products">
                    Cancel
                </a>

            </form>

        </div>
    </div>

</main>

<footer class="border-top bg-white py-3 text-center text-secondary small">
    ShoeStore &middot; Java Web Application
</footer>

</body>
</html>