<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Test Authentification</title>
</head>
<body>
    <h2>Test Sécurité &amp; Session</h2>

    <%
        String message = (String) request.getAttribute("message");
        Object currentUser = request.getAttribute("currentUser");
        if (message != null) {
    %>
        <p><strong><%= message %></strong></p>
    <%
        }
    %>

    <p>
        État en session :
        <strong><%= currentUser != null ? currentUser.getClass().getSimpleName() : "Non connecté" %></strong>
    </p>

    <form action="<%= request.getContextPath() %>/auth" method="get">
        <input type="hidden" name="action" value="login">
        <label>Nom : <input type="text" name="nom" value="Chiu"></label>
        <label>Type :
            <select name="role">
                <option value="user">UserSession</option>
                <option value="admin">AdminSession</option>
            </select>
        </label>
        <button type="submit">Connexion</button>
    </form>

    <br>

    <form action="<%= request.getContextPath() %>/auth" method="get">
        <input type="hidden" name="action" value="logout">
        <button type="submit">Déconnexion</button>
    </form>

    <h3>Routes à tester</h3>
    <ul>
        <li><a href="<%= request.getContextPath() %>/auth/profil">/auth/profil (@Authentification)</a></li>
        <li><a href="<%= request.getContextPath() %>/auth/admin">/auth/admin (@Authentification(AdminSession.class))</a></li>
    </ul>
</body>
</html>