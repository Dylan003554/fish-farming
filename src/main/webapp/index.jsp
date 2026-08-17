<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trondro - Gestion de Poissons</title>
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
    padding: 48px 20px;
}

.container {
    max-width: 900px;
    margin: auto;
}

/* Title */
h1 {
    text-align: center;
    font-size: 2.6rem;
    font-weight: 900;
    margin-bottom: 48px;
}

/* LIST instead of cards */
.cards {
    display: flex;
    flex-direction: column;
    gap: 18px;
}

/* Item */
.card {
    background: linear-gradient(180deg, var(--bg-card), #10141c);
    border: 1px solid var(--border);
    border-radius: 16px;
    padding: 26px 30px;
    transition: 0.25s;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.card:hover {
    transform: translateX(6px);
    border-color: var(--primary);
}

/* Text */
.card h2 {
    font-size: 1.25rem;
    font-weight: 700;
    margin-bottom: 6px;
}

.card p {
    font-size: 0.9rem;
    color: var(--text-muted);
}

/* Action link */
.card a {
    background: var(--primary);
    color: #111;
    padding: 10px 22px;
    border-radius: 999px;
    font-weight: 700;
    text-decoration: none;
    transition: 0.2s;
    white-space: nowrap;
}

.card a:hover {
    background: var(--primary-hover);
}

/* Responsive */
@media (max-width: 640px) {
    .card {
        flex-direction: column;
        align-items: flex-start;
        gap: 14px;
    }

    .card a {
        align-self: flex-end;
    }
}
</style>


</head>
<body>
    <div class="container">
        <h1>Trondro - Gestion de Poissons</h1>
        
        <div class="cards">
            <div class="card">
                <h2>Nourrissage</h2>
                <p>Nourrir les poissons dans un bassin avec des aliments.</p>
                <a href="nourrissage">Nourrir les poissons</a>
            </div>
            
            <div class="card">
                <h2>Dobo</h2>
                <p>Voir et gérer les bassins de poissons.</p>
                <a href="dobo">Voir les bassins</a>
            </div>
            
            <div class="card">
                <h2>Poissons</h2>
                <p>Voir tous les poissons et leur état.</p>
                <a href="poisson">Voir les poissons</a>
            </div>
            
            <div class="card">
                <h2>Prêts à vendre</h2>
                <p>Voir les poissons ayant atteint leur poids optimal.</p>
                <a href="poisson?action=prets">Poissons prêts</a>
            </div>
            
            <div class="card">
                <h2>Historique</h2>
                <p>Consulter la situation à une date donnée.</p>
                <a href="historique">Voir l'historique</a>
            </div>
            
            <div class="card">
                <h2>Insertions</h2>
                <p>Ajouter des races, poissons, bassins, aliments...</p>
                <a href="insertion">Gérer les insertions</a>
            </div>
        </div>
    </div>
</body>
</html>