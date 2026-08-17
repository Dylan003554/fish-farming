<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Détail Dobo - Trondro</title>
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
.info-card,
.deplacement-section,
.poisson-card {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 24px;
    margin-bottom: 24px;
}

/* Info card */
.info-card {
    background: var(--bg-soft);
    color: var(--text-muted);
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

/* Danger button */
.btn-danger {
    background: var(--danger);
    color: white;
}

.btn-danger:hover {
    background: #dc2626;
}

/* Alerts */
.alert-success {
    background: rgba(34,197,94,0.15);
    border: 1px solid var(--success);
    color: var(--success);
    padding: 16px;
    border-radius: 10px;
    margin-bottom: 24px;
}

/* Poisson cards */
.poisson-card {
    background: #0f131b;
}

.poisson-card.au-seuil {
    border: 2px solid var(--danger);
    background: rgba(239,68,68,0.08);
}

.poisson-card.deplace {
    opacity: 0.6;
    border: 1px dashed var(--border);
}

/* Header poisson */
.poisson-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 14px;
}

.poisson-name {
    font-weight: 600;
    font-size: 1.05rem;
}

/* Badges */
.race-badge,
.count-badge,
.seuil-badge,
.deplace-badge,
.pret-badge {
    background: #1f2937;
    color: #e5e7eb;
    padding: 4px 12px;
    border-radius: 999px;
    font-size: 0.8rem;
    margin-left: 8px;
}

.seuil-badge {
    background: var(--danger);
}

.deplace-badge {
    background: #6b7280;
}

.pret-badge {
    background: var(--success);
    color: #052e16;
}

/* Progress bar */
.progress-container {
    background: #1f2937;
    border-radius: 999px;
    height: 12px;
    overflow: hidden;
    margin: 10px 0;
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

/* Stats */
.poisson-stats {
    display: flex;
    flex-wrap: wrap;
    gap: 12px;
    font-size: 0.85rem;
    color: var(--text-muted);
    margin-top: 10px;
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
        <a href="dobo" class="back-link">Retour à la liste</a>
        
        <h1>${dobo.nomDobo}</h1>
        
        <!-- Message de succès après déplacement -->
        <c:if test="${not empty messageSuccess}">
            <div class="alert-success">${messageSuccess}</div>
        </c:if>
        
        <!-- Informations sur le bassin -->
        <div class="info-card">
            <strong>Capacité du bassin:</strong> ${dobo.poissons.size()} / ${dobo.tailleMax} poissons |
            <strong>Seuil de poids:</strong> ${seuil}g
        </div>
        
        <!-- Section de déplacement si des poissons ont atteint le seuil -->
        <c:if test="${nombrePoissonsAuSeuil > 0}">
            <div class="deplacement-section">
                <div>
                    <strong>${nombrePoissonsAuSeuil} poisson(s)</strong> ont atteint le seuil de <strong>${seuil}g</strong> et doivent être déplacés.
                </div>
                <form action="deplacement" method="post" style="margin: 0;">
                    <input type="hidden" name="action" value="deplacer">
                    <input type="hidden" name="doboId" value="${dobo.id}">
                    <button type="submit" class="btn btn-danger">Déplacer les poissons</button>
                </form>
            </div>
        </c:if>
        
        <div class="card">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px;">
                <h2 style="margin-bottom: 0;">Poissons dans ce bassin <span class="count-badge">${dobo.poissons.size()}</span></h2>
                <a href="nourrissage" class="btn">Nourrir ce bassin</a>
            </div>
            
            <c:choose>
                <c:when test="${empty poissonsAvecPoids}">
                    <p class="empty-message">Aucun poisson dans ce bassin</p>
                </c:when>
                <c:otherwise>
                    <c:forEach var="poisson" items="${poissonsAvecPoids}">
                        <c:set var="progression" value="${(poisson.poidsActuel / poisson.race.poidsMax) * 100}" />
                        <c:set var="isComplete" value="${poisson.poidsActuel >= poisson.race.poidsMax}" />
                        <c:set var="auSeuil" value="${poisson.poidsActuel >= seuil}" />
                        <c:set var="estDeplace" value="${poisson.estDeplace}" />
                        
                        <%-- Classe CSS: déplacé (gris) > au seuil (rouge) > normal --%>
                        <div class="poisson-card ${estDeplace ? 'deplace' : (auSeuil ? 'au-seuil' : '')}">
                            <div class="poisson-header">
                                <span class="poisson-name">
                                    ${poisson.nom}
                                    <c:choose>
                                        <c:when test="${estDeplace}">
                                            <span class="deplace-badge">Déjà déplacé</span>
                                        </c:when>
                                        <c:when test="${auSeuil}">
                                            <span class="seuil-badge">À déplacer (${poisson.poidsActuel}g >= ${seuil}g)</span>
                                        </c:when>
                                        <c:when test="${isComplete}">
                                            <span class="pret-badge">Prêt à vendre</span>
                                        </c:when>
                                    </c:choose>
                                </span>
                                <span class="race-badge">${poisson.race.nom}</span>
                            </div>
                            
                            <div class="progress-container">
                                <div class="progress-bar ${isComplete ? 'complete' : ''}" 
                                     style="width: ${progression > 100 ? 100 : progression}%"></div>
                                <span class="progress-text">
                                    ${poisson.poidsActuel}g / ${poisson.race.poidsMax}g
                                </span>
                            </div>
                            
                            <div class="poisson-stats">
                                <span>Prix vente: ${poisson.race.prixVente} Ar</span>
                                <span>Gain: +${poisson.race.capaciteAugmentation}g/repas</span>
                                <span>Besoins: 
                                    <c:forEach var="rn" items="${poisson.race.nutriments}" varStatus="status">
                                        ${rn.nutriment.nutrimentNom}: ${rn.quantite}g<c:if test="${!status.last}">, </c:if>
                                    </c:forEach>
                                </span>
                            </div>
                        </div>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
