<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Modifier un Employé</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f5f7fa;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 400px;
        }
        h2 {
            text-align: center;
            color: #2d3436;
            margin-bottom: 20px;
        }
        label {
            font-weight: bold;
            color: #2d3436;
        }
        input {
            width: 100%;
            padding: 10px;
            margin: 10px 0 20px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .btn {
            width: 100%;
            background-color: #00b894;
            color: white;
            padding: 10px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }
        .btn:hover {
            background-color: #55efc4;
        }
        .back {
            display: block;
            text-align: center;
            margin-top: 10px;
            text-decoration: none;
            color: #0984e3;
            font-weight: bold;
        }
    </style>
</head>
<body>
<div class="card">
    <h2>✏️ Modifier un Employé</h2>
    <form action="/employes/update/${employe.id}" method="post">
        <label>Nom :</label>
        <input type="text" name="nom" value="${employe.nom}" required>

        <label>Poste :</label>
        <input type="text" name="poste" value="${employe.poste}" required>

        <label>Salaire :</label>
        <input type="number" name="salaire" value="${employe.salaire}" step="0.01" required>

        <button type="submit" class="btn">Mettre à jour</button>
    </form>
    <a href="/employes" class="back">← Retour à la liste</a>
</div>
</body>
</html>
