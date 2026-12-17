<%@page import="dev.ms.maven.CalculMetier" %>
<%
double a = 0.0;
double b = 0.0;
double res = 0.0;
String erreur = null;
String action = request.getParameter("action");
if (action != null) {
	a = Double.parseDouble(request.getParameter("a"));
	b = Double.parseDouble(request.getParameter("b"));
	CalculMetier metier = new CalculMetier();
	if (action.equals("somme")) {
		res = metier.somme(a, b);
	} else if (action.equals("produit")) {
		res = metier.produit(a, b);
	} else if (action.equals("division")) {
		if (b == 0) {
			erreur = "Division impossible : B ne doit pas être égal à 0.";
		} else {
			res = metier.division(a, b);
		}
	}
}
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calcul Métier</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/webjars/bootstrap/5.3.3/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-sm mx-auto" style="max-width: 480px;">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Calculatrice</h4>
        </div>
        <div class="card-body">
            <form action="index.jsp" method="post">
                <div class="row mb-3">
                    <div class="col">
                        <label class="form-label">A</label>
                        <input type="text" class="form-control" name="a" value="<%=a%>" />
                    </div>
                    <div class="col">
                        <label class="form-label">B</label>
                        <input type="text" class="form-control" name="b" value="<%=b%>" />
                    </div>
                </div>

                <div class="d-flex gap-2 mb-4">
                    <button type="submit" class="btn btn-primary" name="action" value="somme">Somme</button>
                    <button type="submit" class="btn btn-secondary" name="action" value="produit">Produit</button>
                    <button type="submit" class="btn btn-outline-danger" name="action" value="division">Division</button>
                </div>

                <div class="alert <%= (erreur != null) ? "alert-danger" : "alert-success" %> mb-0">
                    <strong>Résultat :</strong>
                    <% if (erreur != null) { %>
                        <%=erreur%>
                    <% } else { %>
                        <%=res%>
                    <% } %>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="${pageContext.request.contextPath}/webjars/bootstrap/5.3.3/js/bootstrap.bundle.min.js"></script>
</body>
</html>