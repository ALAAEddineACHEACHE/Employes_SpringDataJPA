<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Ajouter un Employé</title>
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
            background-color: #0984e3;
            color: white;
            padding: 10px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }
        .btn:hover {
            background-color: #74b9ff;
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
    <h2>➕ Ajouter un Employé</h2>
    <form action="/employes/save" method="post">
        <label>Nom :</label>
        <input type="text" name="nom" required>

        <label>Poste :</label>
        <input type="text" name="poste" required>

        <label>Salaire :</label>
        <input type="number" name="salaire" step="0.01" required>

        <button type="submit" class="btn">Enregistrer</button>
    </form>
    <a href="/employes" class="back">← Retour à la liste</a>
</div>
</body>
</html>
