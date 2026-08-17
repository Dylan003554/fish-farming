<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nourrissage - Trondro</title>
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
.results {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 28px;
    margin-bottom: 24px;
}

/* Forms */
label {
    display: block;
    margin-bottom: 6px;
    font-weight: 600;
}

.form-group {
    margin-bottom: 18px;
}

select,
input[type="text"],
input[type="number"],
input[type="date"],
input[type="datetime-local"] {
    width: 100%;
    padding: 10px 12px;
    background: #0f131b;
    color: var(--text-main);
    border: 1px solid var(--border);
    border-radius: 8px;
}

select[multiple] {
    height: 160px;
}

select:focus,
input:focus {
    outline: none;
    border-color: var(--primary-hover);
}

/* Help text */
.help-text {
    font-size: 0.75rem;
    color: var(--text-muted);
    margin-top: 4px;
}

/* Buttons */
.btn,
button {
    background: var(--primary);
    color: #111;
    padding: 10px 22px;
    border-radius: 8px;
    font-weight: 700;
    border: none;
    cursor: pointer;
    transition: 0.2s;
}

.btn:hover,
button:hover {
    background: var(--primary-hover);
}

/* Alerts */
.alert {
    padding: 16px;
    border-radius: 10px;
    margin-bottom: 24px;
    font-weight: 600;
}

.alert-success {
    background: rgba(34,197,94,0.15);
    border: 1px solid var(--success);
    color: var(--success);
}

.alert-error {
    background: rgba(239,68,68,0.15);
    border: 1px solid var(--danger);
    color: var(--danger);
}

/* Results */
.poisson-result {
    background: var(--bg-soft);
    border: 1px solid var(--border);
    border-radius: 10px;
    padding: 16px;
    margin-bottom: 12px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.poisson-name {
    font-weight: 700;
}

.poisson-race {
    font-size: 0.85rem;
    color: var(--text-muted);
}

.poids-gagne {
    background: var(--primary);
    color: #111;
    padding: 6px 16px;
    border-radius: 999px;
    font-weight: 700;
    font-size: 0.85rem;
}

.pret-vente {
    background: var(--success);
    color: #111;
    padding: 4px 10px;
    border-radius: 999px;
    font-size: 0.7rem;
    margin-left: 8px;
    font-weight: 700;
}
</style>



</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← Retour à l'accueil</a>
        
        <h1>🍽️ Nourrissage des Poissons</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">
                ${error}
            </div>
        </c:if>
        
        <c:if test="${success}">
            <div class="alert alert-success">
                ✅ Nourrissage effectué avec succès !
            </div>
        </c:if>
        
        <div class="form-card">
            <form method="post" action="nourrissage">
                <div class="form-group">
                    <label for="doboId">🏊 Sélectionner un Dobo (bassin)</label>
                    <select name="doboId" id="doboId" required>
                        <option value="">-- Choisir un bassin --</option>
                        <c:forEach var="dobo" items="${dobos}">
                            <option value="${dobo.id}">
                                ${dobo.nomDobo} (${dobo.poissons.size()} poissons)
                            </option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="sakafoIds">🍽️ Sélectionner les Sakafo (aliments)</label>
                    <select name="sakafoIds" id="sakafoIds" multiple required>
                        <c:forEach var="sakafo" items="${sakafos}">
                            <option value="${sakafo.id}">
                                ${sakafo.aliment.nomAliment} - ${sakafo.quantite}g
                            </option>
                        </c:forEach>
                    </select>
                    <p class="help-text">Maintenez Ctrl pour sélectionner plusieurs aliments</p>
                </div>

                <div class="form-group">
                    <label for="dateNourrissage">📅 Date et heure du nourrissage</label>
                    <input type="datetime-local" name="dateNourrissage" id="dateNourrissage" required>
                </div>
                
                <button type="submit" class="btn">🐟 Nourrir les poissons</button>
            </form>
        </div>
        
        <c:if test="${success && not empty resultats}">
            <div class="results">
                <h2>📊 Résultats du nourrissage - ${dobo.nomDobo}</h2>
                
                <c:forEach var="entry" items="${resultats}">
                    <div class="poisson-result">
                        <div class="poisson-info">
                            <span class="poisson-name">🐟 ${entry.key.nom}</span>
                            <span class="poisson-race">(${entry.key.race.nom})</span>
                            <c:forEach var="pret" items="${poissonsPrets}">
                                <c:if test="${pret.id == entry.key.id}">
                                    <span class="pret-vente">✓ Prêt à vendre</span>
                                </c:if>
                            </c:forEach>
                        </div>
                        <span class="poids-gagne">+${entry.value}g</span>
                    </div>
                </c:forEach>
            </div>
        </c:if>
    </div>
</body>
</html>
