package techstore;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(int id, String nom, String prenom, ArrayList<Element> panier) {
        super(id, nom, prenom);
        this.panier = panier;
    }

    public Client(int id, String nom, String prenom) {
        super(id, nom, prenom);
        this.panier = new ArrayList<Element>();
    }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, int quantite) {
        Element es = stock.trouverArticle(reference);
        if (es == null) {
            System.out.println("Article introuvable dans le stock");
            return;
        }
        Element ep = trouverArticle(reference);
        int dejaDansPanier = (ep == null) ? 0 : ep.getQuantite();
        if (dejaDansPanier + quantite > es.getQuantite()) {
            System.out.println("Quantité non disponible en stock");
            return;
        }
        if (ep != null) {
            ep.setQuantite(ep.getQuantite() + quantite);
        } else {
            panier.add(new Element(es.getArticle(), quantite));
        }
        System.out.println("Article ajouté au panier");
    }

    public void mettreAjourQuantite(String reference, int quantite) {
        Element e = trouverArticle(reference);
        if (e != null) {
            e.setQuantite(quantite);
            System.out.println("Quantité mise à jour");
        } else {
            System.out.println("Article introuvable dans le panier");
        }
    }

    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e != null) {
            panier.remove(e);
            System.out.println("Article supprimé du panier");
        } else {
            System.out.println("Article introuvable dans le panier");
        }
    }

    public void annulerCommande() {
        panier.clear();
        System.out.println("Commande annulée");
    }

    @Override
    public String toString() {
        String s = "Client [" + super.toString() + "]\nPanier :\n";
        if (panier.isEmpty()) {
            s += "Panier vide\n";
        }
        for (Element e : panier) {
            s += e.toString() + "\n";
        }
        return s;
    }

    public void afficherMonPanier() {
        System.out.println(toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String path = "factures/";
        new File(path).mkdirs();
        String file = path + "Facture_" + getNom() + "_" + idFacture + ".txt";

        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                    + "\t\t\t" + e.getQuantite()
                    + "\t\t\t" + e.getPrixArticle() + "\n";
        }

        facture += "\n------------------------------\n"
                + "\t\tTotal : \t" + total;

        BufferedWriter br;
        try {
            br = new BufferedWriter(new FileWriter(file));
            br.write(facture + "\n\n");
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        idFacture++;
        return total;
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Panier vide");
            return;
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " TND");

        for (Element e : panier) {
            Element es = stock.trouverArticle(e.getReferenceArticle());
            if (es != null) {
                es.setQuantite(es.getQuantite() - e.getQuantite());
                if (es.getQuantite() <= 0) {
                    stock.supprimer(es.getReferenceArticle());
                }
            }
        }
        panier.clear();
        System.out.println("Commande finalisée, facture générée");
    }
}
