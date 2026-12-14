<%
java.util.List<com.gestionhotel.model.Client> clients =
    (java.util.List<com.gestionhotel.model.Client>)
    request.getAttribute("clients");

if (clients != null) {
    for (com.gestionhotel.model.Client c : clients) {
%>

<tr>
    <td><%= c.getId() %></td>
    <td><%= c.getNom() %></td>
    <td><%= c.getPrenom() %></td>
    <td><%= c.getTelephone() %></td>
    <td><%= c.getEmail() %></td>
    <td>
        <form action="clients" method="post">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="id" value="<%= c.getId() %>">
            <button type="submit">Supprimer</button>
        </form>
    </td>
</tr>

<%
    }
}
%>