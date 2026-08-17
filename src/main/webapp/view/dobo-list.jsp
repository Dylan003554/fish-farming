<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dobos - Trondro</title>
    <%-- <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"> --%>
    
<style>
:root {
    --bg-main: #0b0d10;
    --bg-card: #141821;
    --bg-soft: #1c2230;

    --text-main: #e5e7eb;
    --text-muted: #9ca3af;

    --border: #2a2f3a;

    --primary: #6b7280;
    --primary-hover: #9ca3af;

    --success: #22c55e;
    --danger: #ef4444;
}

/* Reset */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    background: var(--bg-main);
    color: var(--text-main);
    font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Arial, sans-serif;
    padding: 40px 20px;
}

.container {
    max-width: 1200px;
    margin: auto;
}

/* Titles */
h1 {
    text-align: center;
    font-size: 2.4rem;
    font-weight: 800;
    margin-bottom: 40px;
}

/* Links */
a {
    color: inherit;
    text-decoration: none;
}

.back-link {
    display: inline-flex;
    align-items: center;
    color: var(--text-muted);
    margin-bottom: 24px;
}

.back-link::before {
    content: "←";
    margin-right: 8px;
}

.back-link:hover {
    color: var(--text-main);
}

/* Card */
.card {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 32px;
}

/* Buttons */
.btn {
    background: var(--primary);
    color: #111;
    padding: 10px 20px;
    border-radius: 8px;
    font-weight: 600;
    transition: 0.2s;
}

.btn:hover {
    background: var(--primary-hover);
}

/* Table */
table {
    width: 100%;
    border-collapse: collapse;
    border-radius: 12px;
    overflow: hidden;
}

thead {
    background: #0f131b;
}

th {
    text-align: left;
    padding: 16px;
    font-size: 0.9rem;
    color: var(--text-muted);
    border-bottom: 1px solid var(--border);
}

td {
    padding: 16px;
    border-bottom: 1px solid var(--border);
}

tbody tr:hover {
    background: rgba(255,255,255,0.03);
}

/* Badges */
.capacite-badge {
    padding: 4px 12px;
    border-radius: 999px;
    font-size: 0.85rem;
    font-weight: 600;
}

.capacite-ok {
    background: rgba(34,197,94,0.2);
    color: var(--success);
}

.capacite-plein {
    background: rgba(239,68,68,0.2);
    color: var(--danger);
}

/* Empty */
.empty-message {
    text-align: center;
    color: var(--text-muted);
    padding: 40px;
}
</style>


</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← Retour à l'accueil</a>
        
        <h1>Liste des Dobos (Bassins)</h1>
        
        <div class="card">
            <c:choose>
                <c:when test="${empty dobos}">
                    <p class="empty-message">Aucun Dobo trouvé</p>
                </c:when>
                <c:otherwise>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nom du Dobo</th>
                                <th>Capacité</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="dobo" items="${dobos}">
                                <c:set var="estPlein" value="${dobo.poissons.size() >= dobo.tailleMax}" />
                                <tr>
                                    <td>${dobo.id}</td>
                                    <td>${dobo.nomDobo}</td>
                                    <td>
                                        <span class="capacite-badge ${estPlein ? 'capacite-plein' : 'capacite-ok'}">
                                            ${dobo.poissons.size()} / ${dobo.tailleMax}
                                        </span>
                                    </td>
                                    <td>
                                        <a href="dobo?action=detail&id=${dobo.id}" class="btn">Voir détail</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
