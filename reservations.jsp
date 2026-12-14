<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.gestionhotel.model.Reservation" %>
<%
    List<Reservation> reservations = (List<Reservation>) request.getAttribute("reservations");
    String error = (String) request.getAttribute("error");
%>

<html>
<head>
<title>Réservations</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="container">

<h1>Gestion des réservations</h1>

<% if (error != null) { %>
<p style="color:red"><%= error %></p>
<% } %>

<form action="reservations" method="post">

<label>Client</label>
<input type="number" name="clientId" placeholder="ID Client" required>

<label>Chambre</label>
<input type="number" name="chambreId" placeholder="ID Chambre" required>

<label>Date début</label>
<input type="date" name="dateDebut" required>

<label>Date fin</label>
<input type="date" name="dateFin" required>

<button type="submit">Réserver</button>

</form>

<table>

<tr>
<th>ID</th>
<th>Client ID</th>
<th>Chambre ID</th>
<th>Date début</th>
<th>Date fin</th>
<th>Statut</th>
<th>Action</th>
</tr>

<% if (reservations != null) { 
     for (Reservation r : reservations) { %>

<tr>
<td><%= r.getId() %></td>
<td><%= r.getClientId() %></td>
<td><%= r.getChambreId() %></td>
<td><%= r.getDateDebut() %></td>
<td><%= r.getDateFin() %></td>
<td><%= r.getStatut() %></td>

<td>
<form action="reservations" method="post">
<input type="hidden" name="action" value="delete">
<input type="hidden" name="id" value="<%= r.getId() %>">
<button type="submit">Supprimer</button>
</form>
</td>

</tr>

<%   }
   } %>

</table>

<a href="dashboard">Retour</a>

</div>

</body>
</html>