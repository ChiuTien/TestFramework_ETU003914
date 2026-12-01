<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Test Upload</title>
</head>
<body>
    <h2>Test Upload de fichier</h2>

    <form action="<%= request.getContextPath() %>/upload" method="post" enctype="multipart/form-data">
        <div>
            <label for="fichier">Fichier :</label>
            <input type="file" id="fichier" name="fichier" required>
        </div>
        <br>
        <button type="submit">Envoyer</button>
    </form>
</body>
</html>