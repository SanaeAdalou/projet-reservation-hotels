<%@ page import="java.util.List" %>
<%@ page import="com.gestionhotel.model.Chambre" %>

<%
List<Chambre> chambres =
    (List<Chambre>) request.getAttribute("chambres");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des chambres</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
    <h1>Gestion des chambres</h1>

    <h2>Ajouter une chambre</h2>

    <form action="chambres" method="post">
        <input type="text" name="numero" placeholder="Numéro de chambre" required>
        <input type="text" name="type" placeholder="Type de chambre" required>
        <input type="number" step="0.01" name="prix" placeholder="Prix" required>
        <input type="number" name="capacite" placeholder="Capacité" required>
        <button type="submit">Ajouter</button>
    </form>

    <h2>Liste des chambres</h2>

    <table>
        <tr>
            <th>ID</th>
            <th>Numéro</th>
            <th>Type</th>
            <th>Prix</th>
            <th>Capacité</th>
            <th>Statut</th>
            <th>Action</th>
        </tr>

        <% if (chambres != null) {
            for (Chambre c : chambres) { %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getNumero() %></td>
            <td><%= c.getType() %></td>
            <td><%= c.getPrix() %></td>
            <td><%= c.getCapacite() %></td>
            <td><%= c.getStatut() %></td>
            <td>
                <form action="chambres" method="post">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="<%= c.getId() %>">
                    <button type="submit">Supprimer</button>
                </form>
            </td>
        </tr>
        <% }} %>
    </table>

    <a href="dashboard.jsp">Retour</a>
</div>

</body>
</html>>