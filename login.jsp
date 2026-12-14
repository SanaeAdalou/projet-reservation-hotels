<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<title>Login - Gestion Hôtel</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="container">

<h1>Gestion Hôtel</h1>
<h3>Connexion</h3>

<form action="login" method="post">

<label>Email</label>
<input type="email" name="email" required>

<label>Mot de passe</label>
<input type="password" name="password" required>

<button type="submit">Se connecter</button>

</form>

<p style="color:red">${error}</p>

</div>

</body>
</html>