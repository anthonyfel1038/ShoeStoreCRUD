<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Read Products | ShoeStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-body-tertiary d-flex flex-column min-vh-100">

<nav class="navbar navbar-dark bg-dark">
    <div class="container py-2">
        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/index.jsp">
            SOLE / ShoeStore
        </a>

        <form action="${pageContext.request.contextPath}/logout"
              method="post">
            <button class="btn btn-outline-light btn-sm">
                Logout
            </button>
        </form>
    </div>
</nav>

<main class="container py-5 flex-grow-1">

    <p class="text-primary fw-bold small text-uppercase">
        Store management
    </p>

    <h1 class="fw-bold">Products</h1>
    <p class="text-secondary">Manage your product inventory.</p>

    <div class="d-flex gap-2 mb-4">

        <a class="btn btn-primary"
           href="${pageContext.request.contextPath}/products/create">
            Add Product
        </a>

        <%-- Read product records using HTTP POST. --%>
        <form action="${pageContext.request.contextPath}/products/read"
              method="post">
            <button class="btn btn-secondary" type="submit">
                Refresh Products
            </button>
        </form>

    </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <h2 class="h5 mb-3">Product Inventory</h2>

            <div class="table-responsive">
                <table class="table table-striped table-hover align-middle">

                    <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Color</th>
                        <th>Size</th>
                        <th>Price</th>
                        <th>Actions</th>
                    </tr>
                    </thead>

                    <tbody>

                    <%-- Display all products retrieved from Derby. --%>
                    <c:forEach var="prod" items="${products}">
                        <tr>
                            <td><c:out value="${prod.ID}"/></td>
                            <td><c:out value="${prod.name}"/></td>
                            <td><c:out value="${prod.description}"/></td>
                            <td><c:out value="${prod.color}"/></td>
                            <td><c:out value="${prod.size}"/></td>
                            <td>$<c:out value="${prod.price}"/></td>

                            <td>
                                <a class="btn btn-warning btn-sm"
                                   href="${pageContext.request.contextPath}/products/update?id=${prod.ID}">
                                    Edit
                                </a>

                                <a class="btn btn-danger btn-sm"
                                   href="${pageContext.request.contextPath}/products/delete?id=${prod.ID}">
                                    Delete
                                </a>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty products}">
                        <tr>
                            <td colspan="7"
                                class="text-center text-secondary py-4">
                                No products found.
                            </td>
                        </tr>
                    </c:if>

                    </tbody>
                </table>
            </div>

        </div>
    </div>

</main>

<footer class="border-top bg-white py-3 text-center text-secondary small">
    ShoeStore &middot; Java Web Application
</footer>

</body>
</html>