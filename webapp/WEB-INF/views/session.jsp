<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Test Session Framework</title>
</head>
<body>
    <h2>Test Session</h2>

    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
    %>
        <p><strong><%= message %></strong></p>
    <%
        }
    %>

    <form action="<%= request.getContextPath() %>/session" method="get">
        <input type="hidden" name="action" value="set">
        <label>Clé : <input type="text" name="cle" value="user" required></label>
        <label>Valeur : <input type="text" name="valeur" value="Chiu"></label>
        <button type="submit">Enregistrer en session</button>
    </form>

    <br>

    <form action="<%= request.getContextPath() %>/session" method="get">
        <input type="hidden" name="action" value="remove">
        <label>Clé à supprimer : <input type="text" name="cle" value="user" required></label>
        <button type="submit">Supprimer</button>
    </form>

    <br>

    <form action="<%= request.getContextPath() %>/session" method="get">
        <input type="hidden" name="action" value="clear">
        <button type="submit">Tout vider</button>
    </form>

    <h3>Contenu actuel de la session</h3>
    <ul>
    <%
        Map<?, ?> data = (Map<?, ?>) request.getAttribute("sessionData");
        if (data != null && !data.isEmpty()) {
            for (Map.Entry<?, ?> entry : data.entrySet()) {
    %>
        <li><code><%= entry.getKey() %></code> : <%= entry.getValue() %></li>
    <%
            }
        } else {
    %>
        <li><em>Session vide</em></li>
    <%
        }
    %>
    </ul>
</body>
</html>