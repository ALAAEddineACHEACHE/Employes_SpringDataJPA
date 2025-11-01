<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Liste des Employés</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f5f7fa;
            margin: 0;
            padding: 20px;
        }
        h1 {
            text-align: center;
            color: #2d3436;
            margin-bottom: 30px;
        }
        a.add-btn {
            display: inline-block;
            background-color: #0984e3;
            color: white;
            padding: 10px 20px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            margin-bottom: 20px;
        }
        a.add-btn:hover {
            background-color: #74b9ff;
        }
        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }
        th, td {
            padding: 15px;
            text-align: center;
        }
        th {
            background-color: #0984e3;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f6fc;
        }
        a.action-link {
            color: #0984e3;
            text-decoration: none;
            font-weight: bold;
            margin: 0 5px;
        }
        a.action-link:hover {
            text-decoration: underline;
        }
        .delete-btn {
            color: red;
            font-weight: bold;
        }
    </style>

    <script>
        // ⚠️ Fonction de confirmation avant suppression
        function confirmDelete(id) {
            const confirmation = confirm("⚠️ Êtes-vous sûr de vouloir supprimer cet employé ?");
            if (confirmation) {
                window.location.href = "/employes/delete/" + id;
            }
        }
    </script>
</head>
<body>
<h1>👩‍💼 Liste des Employés</h1>

<div style="text-align:center;">
    <a href="/employes/add" class="add-btn">+ Ajouter un Employé</a>
</div>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Poste</th>
        <th>Salaire</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="emp" items="${employes}">
        <tr>
            <td>${emp.id}</td>
            <td>${emp.nom}</td>
            <td>${emp.poste}</td>
            <td>${emp.salaire}</td>
            <td>
                <a href="/employes/edit/${emp.id}" class="action-link">✏️ Modifier</a> |
                <a href="javascript:void(0)" class="action-link delete-btn"
                   onclick="confirmDelete(${emp.id})">🗑️ Supprimer</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
