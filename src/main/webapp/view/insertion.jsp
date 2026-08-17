<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Insertions - Trondro</title>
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
    margin-bottom: 16px;
}

h3 {
    font-weight: 600;
    margin-bottom: 12px;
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
.form-section {
    background: var(--bg-card);
    border: 1px solid var(--border);
    border-radius: 14px;
    padding: 28px;
    margin-bottom: 24px;
}

/* Tabs */
.tabs {
    display: flex;
    flex-wrap: wrap;
    gap: 10px;
    justify-content: center;
    margin-bottom: 32px;
}

.tab-btn {
    background: #0f131b;
    color: var(--text-muted);
    padding: 10px 18px;
    border: 1px solid var(--border);
    border-radius: 999px;
    cursor: pointer;
    font-weight: 600;
    transition: 0.2s;
}

.tab-btn:hover {
    color: var(--text-main);
}

.tab-btn.active {
    background: var(--primary);
    color: #111;
    border-color: var(--primary);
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

.form-row {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
    gap: 16px;
}

select,
input[type="text"],
input[type="number"],
input[type="date"] {
    width: 100%;
    padding: 10px 12px;
    background: #0f131b;
    color: var(--text-main);
    border: 1px solid var(--border);
    border-radius: 8px;
}

select:focus,
input:focus {
    outline: none;
    border-color: var(--primary-hover);
}

/* Help text */
.help-text {
    font-size: 0.8rem;
    color: var(--text-muted);
    margin-top: 4px;
}

/* Buttons */
.btn,
.btn-submit,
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
.btn-submit:hover,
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

/* Lists */
ul {
    margin-top: 12px;
    padding-left: 20px;
}

li {
    color: var(--text-muted);
    margin-bottom: 6px;
}

/* Form sections */
.form-section {
    display: none;
}

.form-section.active {
    display: block;
}
</style>



</head>
<body>
    <div class="container">
        <a href="index.jsp" class="back-link">← Retour à l'accueil</a>
        
        <h1> Insertions</h1>
        
        <c:if test="${not empty message}">
            <div class="alert alert-${messageType}">
                ${message}
            </div>
        </c:if>
        
        <!-- Tabs -->
        <div class="tabs">
            <button class="tab-btn active" onclick="showTab('race')"> Race</button>
            <button class="tab-btn" onclick="showTab('poisson')"> Poisson</button>
            <button class="tab-btn" onclick="showTab('dobo')"> Dobo</button>
            <button class="tab-btn" onclick="showTab('poissonDobo')"> Poisson → Dobo</button>
            <button class="tab-btn" onclick="showTab('nutriment')"> Nutriment</button>
            <button class="tab-btn" onclick="showTab('aliment')"> Aliment</button>
            <button class="tab-btn" onclick="showTab('sakafo')"> Sakafo</button>
        </div>
        
        <!-- Form: Race -->
        <div id="race" class="form-section active">
            <h2><span class="emoji"></span> Ajouter une Race</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addRace">
                
                <div class="form-group">
                    <label>Nom de la race</label>
                    <input type="text" name="nomRace" required placeholder="Ex: Tilapia">
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Prix d'achat (Ar)</label>
                        <input type="number" step="0.01" name="prixAchat" required placeholder="Ex: 100">
                    </div>
                    <div class="form-group">
                        <label>Prix de vente (Ar)</label>
                        <input type="number" step="0.01" name="prixVente" required placeholder="Ex: 1200">
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Poids max (g)</label>
                        <input type="number" step="0.01" name="poidsMax" required placeholder="Ex: 1000">
                    </div>
                    <div class="form-group">
                        <label>Capacité augmentation (g)</label>
                        <input type="number" step="0.01" name="capaciteAugmentation" required placeholder="Ex: 10">
                        <p class="help-text">Poids gagné si besoins 100% satisfaits</p>
                    </div>
                </div>
                
                <c:if test="${not empty nutriments}">
                    <h3 style="margin-top: 16px; margin-bottom: 12px;">Besoins en nutriments (g)</h3>
                    <div class="form-row">
                        <c:forEach var="nutriment" items="${nutriments}">
                            <div class="form-group">
                                <label>Besoin ${nutriment.nutrimentNom} (g)</label>
                                <input type="number" step="0.01" name="besoinNutriment_${nutriment.id}" placeholder="Ex: 5">
                            </div>
                        </c:forEach>
                    </div>
                </c:if>
                <c:if test="${empty nutriments}">
                    <p class="help-text">Aucun nutriment défini. Ajoutez d'abord des nutriments via l'onglet Nutriment.</p>
                </c:if>
                
                <button type="submit" class="btn-submit">Ajouter la race</button>
            </form>
        </div>
        
        <!-- Form: Poisson -->
        <div id="poisson" class="form-section">
            <h2><span class="emoji"></span> Ajouter un Poisson</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addPoisson">
                
                <div class="form-group">
                    <label>Nom du poisson</label>
                    <input type="text" name="nomPoisson" required placeholder="Ex: Nemo">
                </div>
                
                <div class="form-group">
                    <label>Race</label>
                    <select name="raceId" required>
                        <option value="">-- Sélectionner une race --</option>
                        <c:forEach var="race" items="${races}">
                            <option value="${race.id}">${race.nom} (max: ${race.poidsMax}g)</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label>Poids de départ (g)</label>
                    <input type="number" step="0.01" name="poidsDepart" required placeholder="Ex: 50">
                    <p class="help-text">Le poids initial du poisson en grammes</p>
                </div>
                
                <button type="submit" class="btn-submit">Ajouter le poisson</button>
            </form>
        </div>
        
        <!-- Form: Dobo -->
        <div id="dobo" class="form-section">
            <h2><span class="emoji"></span> Ajouter un Dobo (Bassin)</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addDobo">
                
                <div class="form-group">
                    <label>Nom du bassin</label>
                    <input type="text" name="nomDobo" required placeholder="Ex: Bassin Principal">
                </div>
                
                <button type="submit" class="btn-submit">Créer le bassin</button>
            </form>
        </div>
        
        <!-- Form: Poisson to Dobo -->
        <div id="poissonDobo" class="form-section">
            <h2><span class="emoji"></span> Ajouter un Poisson dans un Dobo</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addPoissonToDobo">
                
                <div class="form-group">
                    <label>Sélectionner le Dobo (bassin)</label>
                    <select name="doboIdForPoisson" required>
                        <option value="">-- Sélectionner un bassin --</option>
                        <c:forEach var="dobo" items="${dobos}">
                            <option value="${dobo.id}">${dobo.nomDobo}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label>Sélectionner le Poisson</label>
                    <select name="poissonIdForDobo" required>
                        <option value="">-- Sélectionner un poisson --</option>
                        <c:forEach var="poisson" items="${poissons}">
                            <option value="${poisson.id}">${poisson.nom} (${poisson.race.nom})</option>
                        </c:forEach>
                    </select>
                </div>
                
                <button type="submit" class="btn-submit">Ajouter au bassin</button>
            </form>
        </div>
        
        <!-- Form: Nutriment -->
        <div id="nutriment" class="form-section">
            <h2><span class="emoji"></span> Ajouter un Nutriment</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addNutriment">
                
                <div class="form-group">
                    <label>Nom du nutriment</label>
                    <input type="text" name="nutrimentNom" required placeholder="Ex: Protéines, Glucides, Calcium...">
                </div>
                
                <button type="submit" class="btn-submit">Ajouter le nutriment</button>
            </form>
            
            <c:if test="${not empty nutriments}">
                <h3 style="margin-top: 20px;">Nutriments existants</h3>
                <ul>
                    <c:forEach var="n" items="${nutriments}">
                        <li>${n.nutrimentNom}</li>
                    </c:forEach>
                </ul>
            </c:if>
        </div>

        <!-- Form: Aliment -->
        <div id="aliment" class="form-section">
            <h2><span class="emoji"></span> Ajouter un Aliment</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addAliment">
                
                <div class="form-group">
                    <label>Nom de l'aliment</label>
                    <input type="text" name="nomAliment" required placeholder="Ex: Carotte">
                </div>
                
                <div class="form-group">
                    <label>Prix par kilo (Ar)</label>
                    <input type="number" step="0.01" name="prixParKilo" required placeholder="Ex: 5000">
                </div>

                <c:if test="${not empty nutriments}">
                    <h3 style="margin-top: 16px; margin-bottom: 12px;">Taux de nutriments (%)</h3>
                    <div class="form-row">
                        <c:forEach var="nutriment" items="${nutriments}">
                            <div class="form-group">
                                <label>Taux ${nutriment.nutrimentNom} (%)</label>
                                <input type="number" step="0.01" name="tauxNutriment_${nutriment.id}" placeholder="Ex: 50">
                            </div>
                        </c:forEach>
                    </div>
                </c:if>
                <c:if test="${empty nutriments}">
                    <p class="help-text">Aucun nutriment défini. Ajoutez d'abord des nutriments via l'onglet Nutriment.</p>
                </c:if>
                
                <button type="submit" class="btn-submit">Ajouter l'aliment</button>
            </form>
        </div>
        
        <!-- Form: Sakafo -->
        <div id="sakafo" class="form-section">
            <h2><span class="emoji">🍽️</span> Créer un Sakafo (Aliment + Quantité)</h2>
            <form method="post" action="insertion">
                <input type="hidden" name="action" value="addSakafo">
                
                <div class="form-group">
                    <label>Sélectionner l'aliment</label>
                    <select name="alimentId" required>
                        <option value="">-- Sélectionner un aliment --</option>
                        <c:forEach var="aliment" items="${aliments}">
                            <option value="${aliment.id}">
                                ${aliment.nomAliment} - ${aliment.prixParKilos} Ar/kg
                            </option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label>Quantité (grammes)</label>
                    <input type="number" step="0.01" name="quantiteSakafo" required placeholder="Ex: 200">
                </div>
                
                <button type="submit" class="btn-submit">Créer le Sakafo</button>
            </form>
        </div>
    </div>
    
    <script>
        function showTab(tabId) {
            // Hide all sections
            document.querySelectorAll('.form-section').forEach(section => {
                section.classList.remove('active');
            });
            // Remove active from all buttons
            document.querySelectorAll('.tab-btn').forEach(btn => {
                btn.classList.remove('active');
            });
            // Show selected section
            document.getElementById(tabId).classList.add('active');
            // Add active to clicked button
            event.target.classList.add('active');
        }
    </script>
</body>
</html>
