<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Historique - Trondro</title>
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
    --warning: #f59e0b;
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

h2 {
    font-size: 1.4rem;
    font-weight: 700;
    margin-bottom: 20px;
}

h3 {
    font-weight: 700;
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

/* Cards */
.card,
.form-card,
.stat-box,
.poisson-card {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 24px;
    margin-bottom: 24px;
}

/* Form */
label {
    font-weight: 600;
    margin-bottom: 6px;
    display: block;
}

select,
input[type="date"] {
    width: 100%;
    padding: 10px 12px;
    background: #0f131b;
    color: var(--text-main);
    border: 1px solid var(--border);
    border-radius: 8px;
}

select:focus,
input[type="date"]:focus {
    outline: none;
    border-color: var(--primary-hover);
}

/* Buttons */
.btn,
button {
    background: var(--primary);
    color: #111;
    padding: 10px 20px;
    border-radius: 8px;
    font-weight: 600;
    border: none;
    cursor: pointer;
    transition: 0.2s;
}

.btn:hover,
button:hover {
    background: var(--primary-hover);
}

/* Alerts */
.alert-success {
    background: rgba(34,197,94,0.15);
    border: 1px solid var(--success);
    color: var(--success);
    padding: 16px;
    border-radius: 10px;
}

.alert-error {
    background: rgba(239,68,68,0.15);
    border: 1px solid var(--danger);
    color: var(--danger);
    padding: 16px;
    border-radius: 10px;
}

/* Stats */
.stats-row {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
    gap: 16px;
}

.stat-box {
    text-align: center;
}

.stat-value {
    font-size: 2rem;
    font-weight: 800;
    color: var(--primary-hover);
}

.stat-label {
    font-size: 0.85rem;
    color: var(--text-muted);
}

/* Poisson cards */
.poisson-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 12px;
}

.poisson-name {
    font-weight: 600;
}

.race-badge,
.pret-badge {
    padding: 4px 12px;
    border-radius: 999px;
    font-size: 0.8rem;
    margin-left: 8px;
}

.race-badge {
    background: #1f2937;
}

.pret-badge {
    background: var(--success);
    color: #052e16;
}

/* Progress */
.progress-container {
    background: #1f2937;
    border-radius: 999px;
    height: 12px;
    margin: 10px 0;
    overflow: hidden;
    position: relative;
}

.progress-bar {
    height: 100%;
    background: linear-gradient(90deg, #9ca3af, #e5e7eb);
    transition: width 0.4s ease;
}

.progress-text {
    position: absolute;
    inset: 0;
    text-align: center;
    font-size: 0.75rem;
    font-weight: 600;
    color: #111;
}

/* Stats row poisson */
.poisson-stats {
    display: flex;
    flex-wrap: wrap;
    gap: 12px;
    font-size: 0.85rem;
    color: var(--text-muted);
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
        
        <h1>Historique et Situation</h1>
        
        <div class="form-card">
            <h2>Sélectionner une date et un dobo</h2>
            
            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            
            <form method="POST" action="historique">
                <div class="form-row">
                    <div class="form-group">
                        <label for="date">Date</label>
                        <input type="date" id="date" name="date" value="${date}" required>
                    </div>
                    <div class="form-group">
                        <label for="doboId">Dobo</label>
                        <select id="doboId" name="doboId" required>
                            <option value="">-- Choisir un dobo --</option>
                            <c:forEach var="dobo" items="${dobos}">
                                <option value="${dobo.id}" ${dobo.id == param.doboId ? 'selected' : ''}>${dobo.nomDobo}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group" style="display: flex; align-items: flex-end;">
                        <button type="submit" class="btn">Consulter</button>
                    </div>
                </div>
            </form>
        </div>
        
        <c:if test="${not empty situation}">
            <div class="card">
                <h2>${dobo.nomDobo} - Situation au ${date}</h2>
                
                <div class="stats-row">
                    <div class="stat-box">
                        <div class="stat-value">${fn:length(situation)}</div>
                        <div class="stat-label">Poissons</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-value">${prets}</div>
                        <div class="stat-label">Prêts à vendre</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-value">${totalPoids}</div>
                        <div class="stat-label">Poids total (g)</div>
                    </div>
                </div>

                <div style="margin-top: 24px; padding-top: 24px; border-top: 1px solid var(--border);">
                    <h3 style="color: var(--text-main); margin-bottom: 16px; font-weight: 700;">Analyse Financière</h3>
                    
                    <div class="stats-row">
                        <div class="stat-box" style="border-left: 4px solid #ef4444;">
                            <div class="stat-label">Dépense Poissons</div>
                            <div class="stat-value" style="color: #ef4444;">${depensePoissons} Ar</div>
                        </div>
                        <div class="stat-box" style="border-left: 4px solid #f59e0b;">
                            <div class="stat-label">Dépense Nourriture (${date})</div>
                            <div class="stat-value" style="color: #f59e0b;">${depenseNourriture} Ar</div>
                        </div>
                        <div class="stat-box" style="border-left: 4px solid #64748b;">
                            <div class="stat-label">Dépense Totale</div>
                            <div class="stat-value" style="color: #64748b;">${depenseTotal} Ar</div>
                        </div>
                    </div>

                    <div class="stats-row" style="margin-top: 16px;">
                        <div class="stat-box" style="border-left: 4px solid #10b981;">
                            <div class="stat-label">Recette (poids × prix/kg)</div>
                            <div class="stat-value" style="color: #10b981;">${recette} Ar</div>
                        </div>
                        <div class="stat-box" style="border-left: 4px solid ${benefice >= 0 ? '#059669' : '#dc2626'};">
                            <div class="stat-label">Bénéfice Net</div>
                            <div class="stat-value" style="color: ${benefice >= 0 ? '#059669' : '#dc2626'};">${beneficeFormate} Ar</div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="card">
                <h2>Détail des Poissons</h2>
                
                <c:choose>
                    <c:when test="${empty situation}">
                        <p class="empty-message">Aucun poisson dans ce dobo</p>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="item" items="${situation}">
                            <div class="poisson-card">
                                <div class="poisson-header">
                                    <span class="poisson-name">
                                        ${item.poisson.nom}
                                        <c:if test="${item.estPret}">
                                            <span class="pret-badge">Prêt à vendre</span>
                                        </c:if>
                                    </span>
                                    <span class="race-badge">${item.poisson.race.nom}</span>
                                </div>
                                
                                <div class="progress-container">
                                    <div class="progress-bar ${item.estPret ? 'complete' : ''}" 
                                         style="width: ${item.progression}%"></div>
                                    <span class="progress-text">
                                        ${item.poids}g / ${item.poisson.race.poidsMax}g
                                    </span>
                                </div>
                                
                                <div class="poisson-stats">
                                    <span>Prix/kg: ${item.prixVenteKg} Ar</span>
                                    <span>Poids: ${item.poidsKg} kg</span>
                                    <span style="font-weight: 600; color: #10b981;">Recette: ${item.recettePoisson} Ar</span>
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>
    </div>
</body>
</html>
