package techstore;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static int lireInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static double lireDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine().trim());
    }

    static String lireTexte(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static SystemeExploitation lireSE() {
        System.out.println("Systeme : 0 FreeDos, 1 Windows, 2 Ubuntu, 3 Android, 4 IOS");
        int c = lireInt("Choix : ");
        return SystemeExploitation.values()[c];
    }

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur(1, "Ben Ali", "Sami", stock);
        Client client = new Client(2, "Rjab", "Ameni");

        // articles de départ
        gerant.ajouterArticle(1, "Galaxy S24", "M1", 3200, 6.2, "Exynos", 8,
                SystemeExploitation.Android, 50, 12, 2, 4000, 10);
        gerant.ajouterArticle(2, "Dell OptiPlex", "B1", 1800, 23.8, "Intel i5", 16,
                SystemeExploitation.Windows, 512, "Intel UHD", "500W", 5);
        gerant.ajouterArticle(3, "HP ProBook", "P1", 2500, 15.6, "Intel i7", 16,
                SystemeExploitation.Ubuntu, 1000, "NVIDIA MX", 5000L, 7);
        gerant.ajouterArticle(4, "Disque SSD", "S1", 250, 1000, 20);
        gerant.ajouterArticle(5, "Souris", "R1", 40, "Bluetooth", "sans fil", 30);

        int choix;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            choix = lireInt("Votre choix : ");

            if (choix == 0) {
                menuGerant(gerant);
            } else if (choix == 1) {
                menuClient(client, stock);
            }
        } while (choix != 2);

        System.out.println("Au revoir !");
    }

    static void menuGerant(Administrateur gerant) {
        int c;
        do {
            System.out.println("\n--- Menu Gérant ---");
            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Modifier un article");
            System.out.println("2 : Supprimer un article");
            System.out.println("3 : Afficher le stock");
            System.out.println("4 : Afficher le gérant (toString)");
            System.out.println("5 : Quitter");
            c = lireInt("Votre choix : ");

            switch (c) {
                case 0:
                    ajouterArticleMenu(gerant);
                    break;
                case 1: {
                    String ref = lireTexte("Référence : ");
                    String nom = lireTexte("Nouveau nom : ");
                    double prix = lireDouble("Nouveau prix : ");
                    int q = lireInt("Nouvelle quantité : ");
                    gerant.modifierArticle(ref, nom, prix, q);
                    break;
                }
                case 2:
                    gerant.supprimerArticle(lireTexte("Référence : "));
                    break;
                case 3:
                    gerant.afficherStock();
                    break;
                case 4:
                    System.out.println(gerant);
                    break;
            }
        } while (c != 5);
    }

    static void ajouterArticleMenu(Administrateur gerant) {
        System.out.println("Catégorie : 0 Mobile, 1 Ordinateur de bureau, 2 Ordinateur portable, "
                + "3 Composant de stockage, 4 Périphérique");
        int cat = lireInt("Choix : ");
        int id = lireInt("Id : ");
        String nom = lireTexte("Nom : ");
        String ref = lireTexte("Référence : ");
        double prix = lireDouble("Prix : ");

        if (cat == 0 || cat == 1 || cat == 2) {
            double ecran = lireDouble("Résolution écran : ");
            String proc = lireTexte("Processeur : ");
            long ram = lireInt("RAM : ");
            SystemeExploitation se = lireSE();
            if (cat == 0) {
                double ar = lireDouble("Photo arrière : ");
                double fr = lireDouble("Photo frontale : ");
                int sim = lireInt("Nombre de SIM : ");
                long bat = lireInt("Batterie : ");
                int q = lireInt("Quantité : ");
                gerant.ajouterArticle(id, nom, ref, prix, ecran, proc, ram, se, ar, fr, sim, bat, q);
            } else {
                long dd = lireInt("Disque dur : ");
                String cg = lireTexte("Carte graphique : ");
                if (cat == 1) {
                    String alim = lireTexte("Alimentation : ");
                    int q = lireInt("Quantité : ");
                    gerant.ajouterArticle(id, nom, ref, prix, ecran, proc, ram, se, dd, cg, alim, q);
                } else {
                    long bat = lireInt("Batterie : ");
                    int q = lireInt("Quantité : ");
                    gerant.ajouterArticle(id, nom, ref, prix, ecran, proc, ram, se, dd, cg, bat, q);
                }
            }
        } else if (cat == 3) {
            int capa = lireInt("Capacité : ");
            int q = lireInt("Quantité : ");
            gerant.ajouterArticle(id, nom, ref, prix, capa, q);
        } else if (cat == 4) {
            String tech = lireTexte("Technologie de connexion : ");
            String inter = lireTexte("Interface avec ordinateur : ");
            int q = lireInt("Quantité : ");
            gerant.ajouterArticle(id, nom, ref, prix, tech, inter, q);
        }
        System.out.println("Article ajouté au stock");
    }

    static void menuClient(Client client, Stock stock) {
        System.out.println("\nBonjour cher/chère client(e)");
        int c;
        do {
            System.out.println("\n--- Menu Client ---");
            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            c = lireInt("Votre choix : ");

            switch (c) {
                case 0: {
                    String ref = lireTexte("Référence : ");
                    int q = lireInt("Quantité : ");
                    client.ajouterAuPanier(stock, ref, q);
                    break;
                }
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2: {
                    int o = lireInt("0 : prix croissant, 1 : prix décroissant : ");
                    if (o == 0) {
                        client.afficherStockCroissant(stock);
                    } else {
                        client.afficherStockDecroissant(stock);
                    }
                    break;
                }
                case 3: {
                    String ref = lireTexte("Référence : ");
                    int q = lireInt("Nouvelle quantité : ");
                    client.mettreAjourQuantite(ref, q);
                    break;
                }
                case 4:
                    client.supprimerArticle(lireTexte("Référence : "));
                    break;
                case 5:
                    client.finaliserCommande(stock);
                    break;
                case 6:
                    client.annulerCommande();
                    break;
            }
        } while (c != 7);
    }
}
