<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Utilisateur" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Test Rôle @Auth</title>
</head>
<body>
    <h2>Test @Auth avec propriété de rôle</h2>

    <%
        String message = (String) request.getAttribute("message");
        Utilisateur currentUser = (Utilisateur) request.getAttribute("currentUser");
        if (message != null) {
    %>
        <p><strong><%= message %></strong></p>
    <%
        }
    %>

    <p>
        Utilisateur en session :
        <% if (currentUser != null) { %>
            <strong><%= currentUser.getNom() %></strong> (rôle : <code><%= currentUser.getRole() %></code>)
        <% } else { %>
            <em>Aucun</em>
        <% } %>
    </p>

    <form action="<%= request.getContextPath() %>/role-test" method="get">
        <input type="hidden" name="action" value="login">
        <label>Nom : <input type="text" name="nom" value="Chiu"></label>
        <label>Rôle :
            <select name="role">
                <option value="USER">USER</option>
                <option value="ADMIN">ADMIN</option>
            </select>
        </label>
        <button type="submit">Connexion</button>
    </form>

    <br>

    <form action="<%= request.getContextPath() %>/role-test" method="get">
        <input type="hidden" name="action" value="logout">
        <button type="submit">Déconnexion</button>
    </form>

    <h3>Liens de test</h3>
    <ul>
        <li><a href="<%= request.getContextPath() %>/role-test/user">/role-test/user (rôle USER)</a></li>
        <li><a href="<%= request.getContextPath() %>/role-test/admin">/role-test/admin (rôle ADMIN)</a></li>
    </ul>
</body>
</html>