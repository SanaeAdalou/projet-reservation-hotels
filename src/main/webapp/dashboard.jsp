<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Gestion Hotel</title>
<link rel="stylesheet" href="style.css"></head>
<body>
<div class="layout">
  <div class="sidebar">
    <h2>Gestion Hotel</h2>
    <a href="dashboard">Tableau de bord</a>
    <a href="clients">Clients</a>
    <a href="chambres">Chambres</a>
    <a href="reservations">Reservations</a>
    <a href="logout">Deconnexion</a>
  </div>
  <div class="main">
    <div class="banner">
      <img src="https://images.unsplash.com/photo-1566073771259-6a8506099945?w=1200">
      <h1>Bienvenue, Admin</h1>
    </div>
    <div class="cards">
      <div class="card"><img src="https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=400"><h3>Chambres</h3><p>24 Chambres</p></div>
      <div class="card"><h3>Clients</h3><p>128 Clients</p></div>
      <div class="card"><h3>Reservations</h3><p>17 Reservations</p></div>
    </div>
    <div class="table-box">
      <h3>Liste des clients</h3>
      <table><tr><th>Client</th><th>Email</th><th>Telephone</th></tr>
      <tr><td><img class="avatar" src="https://i.pravatar.cc/40?img=12"> Marie Lambert</td><td>marie@gmail.com</td><td>0612345678</td></tr>
      <tr><td><img class="avatar" src="https://i.pravatar.cc/40?img=32"> John Doe</td><td>john@gmail.com</td><td>0698765432</td></tr>
      </table>
    </div>
  </div>
</div>
</body></html>