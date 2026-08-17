<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${titre} - Trondro</title>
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
}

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
    margin-bottom: 40px;
    font-size: 2.4rem;
    font-weight: 800;
}

/* Back link */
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

/* Navigation */
.nav-links {
    display: flex;
    gap: 12px;
    justify-content: center;
    margin-bottom: 24px;
}

.nav-link {
    padding: 10px 18px;
    border-radius: 8px;
    border: 1px solid var(--border);
    background: var(--bg-card);
    color: var(--text-muted);
    font-weight: 600;
    transition: 0.2s;
}

.nav-link:hover {
    color: var(--text-main);
    border-color: var(--primary);
}

.nav-link.active {
    background: var(--primary);
    color: #111;
    border-color: var(--primary);
}

/* Card */
.card {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 28px;
}

/* Table */
table {
    width: 100%;
    border-collapse: collapse;
    background: var(--bg-soft);
    border-radius: 12px;
    overflow: hidden;
    border: 1px solid var(--border);
}

th {
    text-align: left;
    padding: 16px;
    font-size: 0.85rem;
    letter-spacing: 0.05em;
    text-transform: uppercase;
    color: var(--text-muted);
    background: #0f131b;
    border-bottom: 1px solid var(--border);
}

td {
    padding: 16px;
    border-bottom: 1px solid var(--border);
}

tr:last-child td {
    border-bottom: none;
}

tr:hover {
    background: rgba(255,255,255,0.03);
}

/* Badges */
.race-badge {
    background: #1e293b;
    color: #c7d2fe;
    padding: 4px 12px;
    border-radius: 999px;
    font-size: 0.8rem;
    font-weight: 600;
}

.pret-badge {
    background: rgba(34,197,94,0.2);
    color: var(--success);
    padding: 4px 12px;
    border-radius: 999px;
    font-size: 0.75rem;
    font-weight: 700;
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
        <a href="index.jsp" class="back-link">Retour à l'accueil</a>
        
        <h1>${titre}</h1>
        
        <div class="nav-links">
            <a href="poisson" class="nav-link ${titre == 'Tous les poissons' ? 'active' : ''}">
                Tous les poissons
            </a>
            <a href="poisson?action=prets" class="nav-link ${titre == 'Poissons prêts pour la vente' ? 'active' : ''}">
                Prêts à vendre
            </a>
        </div>
        
        <div class="card">
            <c:choose>
                <c:when test="${empty poissons}">
                    <p class="empty-message">Aucun poisson trouvé</p>
                </c:when>
                <c:otherwise>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nom</th>
                                <th>Race</th>
                                <th>Poids (g)</th>
                                <th>Prix Vente</th>
                                <th>Statut</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="poisson" items="${poissons}">
                                <tr>
                                    <td>${poisson.id}</td>
                                    <td>${poisson.nom}</td>
                                    <td>
                                        <span class="race-badge">${poisson.race.nom}</span>
                                    </td>
                                    <td>${poisson.poidsActuel != null ? poisson.poidsActuel : 'N/A'}</td>
                                    <td>${poisson.race.prixVente} Ar</td>
                                    <td>
                                        <c:if test="${titre == 'Poissons prêts pour la vente'}">
                                            <span class="pret-badge">Prêt</span>
                                        </c:if>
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