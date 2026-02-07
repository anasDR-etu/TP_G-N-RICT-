package tp_gen;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        while (choix != 5) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par son id");
            System.out.println("3. Ajouter un nouveau produit");
            System.out.println("4. Supprimer un produit par id");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    for (Produit p : metier.getAll()) System.out.println(p);
                    break;
                case 2:
                    System.out.print("Entrez l'ID : ");
                    long idR = scanner.nextLong();
                    Produit pFound = metier.findById(idR);
                    System.out.println(pFound != null ? pFound : "Produit non trouvé.");
                    break;
                case 3:
                    System.out.print("ID : "); long id = scanner.nextLong();
                    scanner.nextLine(); // Consommer le retour ligne
                    System.out.print("Nom : "); String nom = scanner.nextLine();
                    System.out.print("Marque : "); String marque = scanner.nextLine();
                    System.out.print("Prix : "); double prix = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Description : "); String desc = scanner.nextLine();
                    System.out.print("Stock : "); int stock = scanner.nextInt();
                    metier.add(new Produit(id, nom, marque, prix, desc, stock));
                    break;
                case 4:
                    System.out.print("ID à supprimer : ");
                    long idS = scanner.nextLong();
                    metier.delete(idS);
                    System.out.println("Opération effectuée.");
                    break;
            }
        }
        scanner.close();
    }
}
