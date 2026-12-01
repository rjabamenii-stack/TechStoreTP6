package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public ArrayList<Element> getArticleList() { return articleList; }
    public void setArticleList(ArrayList<Element> articleList) { this.articleList = articleList; }

    public int getArticleNb() {
        return articleList.size();
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouter(Article a, int quantite) {
        Element e = trouverArticle(a.getReference());
        if (e != null) {
            e.setQuantite(e.getQuantite() + quantite);
        } else {
            articleList.add(new Element(a, quantite));
        }
    }

    public boolean supprimer(String reference) {
        Element e = trouverArticle(reference);
        if (e != null) {
            articleList.remove(e);
            return true;
        }
        return false;
    }

    public void afficher() {
        if (articleList.isEmpty()) {
            System.out.println("Stock vide");
        }
        for (Element e : articleList) {
            System.out.println(e);
        }
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }

    @Override
    public String toString() {
        String s = "";
        for (Element e : articleList) {
            s += e.toString() + "\n";
        }
        return s;
    }
}
