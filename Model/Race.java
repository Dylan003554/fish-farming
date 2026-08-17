package Model;

import java.util.ArrayList;
import java.util.List;
    
    public class Race {
        private int id;
        private String nom;
        private Double prixAchat;
        private Double prixVente;
        private Double poidsMax;
        private Double CapaciteAugmentation;
        private List<RaceNutriment> nutriments = new ArrayList<>();

        public Race(String nom, Double prixAchat, Double prixVente, Double poidsMax, Double capaciteAugmentation) {
            this.nom = nom;
            this.prixAchat = prixAchat;
            this.prixVente = prixVente;
            this.poidsMax = poidsMax;
            CapaciteAugmentation = capaciteAugmentation;
        }

        public Race(int id, String nom, Double prixAchat, Double prixVente, Double poidsMax, Double capaciteAugmentation) {
            this.id = id;
            this.nom = nom;
            this.prixAchat = prixAchat;
            this.prixVente = prixVente;
            this.poidsMax = poidsMax;
            CapaciteAugmentation = capaciteAugmentation;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
        
        public String getNom() {
            return nom;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }
        public Double getPrixAchat() {
            return prixAchat;
        }
        public void setPrixAchat(Double prixAchat) {
            this.prixAchat = prixAchat;
        }
        public Double getPrixVente() {
            return prixVente;
        }
        public void setPrixVente(Double prixVente) {
            this.prixVente = prixVente;
        }
        public Double getPoidsMax() {
            return poidsMax;
        }
        public void setPoidsMax(Double poidsMax) {
            this.poidsMax = poidsMax;
        }
        public Double getCapaciteAugmentation() {
            return CapaciteAugmentation;
        }
        public void setCapaciteAugmentation(Double capaciteAugmentation) {
            CapaciteAugmentation = capaciteAugmentation;
        }

        public List<RaceNutriment> getNutriments() {
            return nutriments;
        }

        public void setNutriments(List<RaceNutriment> nutriments) {
            this.nutriments = nutriments;
        }

        /**
         * Retourne le besoin en grammes pour un nutriment donné (par son id).
         * Retourne 0.0 si le nutriment n'est pas défini pour cette race.
         */
        public Double getBesoinParNutriment(int nutrimentId) {
            for (RaceNutriment rn : nutriments) {
                if (rn.getNutriment().getId() == nutrimentId) {
                    return rn.getQuantite();
                }
            }
            return 0.0;
        }
    }