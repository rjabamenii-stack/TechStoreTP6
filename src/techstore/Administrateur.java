package techstore;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(int id, String nom, String prenom) {
        super(id, nom, prenom);
        this.stock = new Stock();
    }

    public Administrateur(int id, String nom, String prenom, Stock stock) {
        super(id, nom, prenom);
        this.stock = stock;
    }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    // ajouterArticle : les paramètres dépendent de la catégorie de l'article
    public void ajouterArticle(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram, SystemeExploitation se,
            double photoArriere, double photoFrontal, int nbSim, long batterie, int quantite) {
        Mobile m = new Mobile(id, nom, reference, prix, resolutionEcran, processeur, ram, se,
                photoArriere, photoFrontal, nbSim, batterie);
        stock.ajouter(m, quantite);
    }

    public void ajouterArticle(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram, SystemeExploitation se,
            long disqueDur, String carteGraphique, String alimentation, int quantite) {
        OrdinateurDeBureau o = new OrdinateurDeBureau(id, nom, reference, prix, resolutionEcran,
                processeur, ram, se, disqueDur, carteGraphique, alimentation);
        stock.ajouter(o, quantite);
    }

    public void ajouterArticle(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram, SystemeExploitation se,
            long disqueDur, String carteGraphique, long batterie, int quantite) {
        OrdinateurPortable o = new OrdinateurPortable(id, nom, reference, prix, resolutionEcran,
                processeur, ram, se, disqueDur, carteGraphique, batterie);
        stock.ajouter(o, quantite);
    }

    public void ajouterArticle(int id, String nom, String reference, double prix,
            int capacite, int quantite) {
        ComposantStockage c = new ComposantStockage(id, nom, reference, prix, capacite);
        stock.ajouter(c, quantite);
    }

    public void ajouterArticle(int id, String nom, String reference, double prix,
            String technologie, String interfaceOrdi, int quantite) {
        Peripheriques p = new Peripheriques(id, nom, reference, prix, technologie, interfaceOrdi);
        stock.ajouter(p, quantite);
    }

    public void modifierArticle(String reference, String nom, double prix, int quantite) {
        Element e = stock.trouverArticle(reference);
        if (e != null) {
            e.getArticle().setNom(nom);
            e.getArticle().setPrix(prix);
            e.setQuantite(quantite);
            System.out.println("Article modifié");
        } else {
            System.out.println("Article introuvable");
        }
    }

    public void supprimerArticle(String reference) {
        if (stock.supprimer(reference)) {
            System.out.println("Article supprimé");
        } else {
            System.out.println("Article introuvable");
        }
    }

    public void afficherStock() {
        stock.afficher();
    }

    @Override
    public String toString() {
        return "Administrateur [" + super.toString() + "]\nStock :\n" + stock.toString();
    }
}
