/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


package morpion;

import java.util.Scanner;

public class Morpion {

    private static Scanner clavier = new Scanner(System.in);

    private static int demanderNombre(String message) {
        System.out.print(message);
        String reponse = clavier.nextLine();
        while (!reponse.equals("1") && !reponse.equals("2") && !reponse.equals("3")) {
            System.out.print("Tape 1, 2 ou 3 : ");
            reponse = clavier.nextLine();
        }
        return Integer.parseInt(reponse) - 1;
    }

    private static void jouerHumain(Grille grille, char symbole) {
        System.out.println("Joueur " + symbole);
        int i = demanderNombre("Ligne : ");
        int j = demanderNombre("Colonne : ");
        while (!grille.estLibre(i, j)) {
            System.out.println("Case déjà prise.");
            i = demanderNombre("Ligne : ");
            j = demanderNombre("Colonne : ");
        }
        grille.placer(i, j, symbole);
    }

    private static char partie() {
        Grille grille = new Grille();
        char symbole = 'X';
        while (true) {
            grille.afficher();
            jouerHumain(grille, symbole);
            if (grille.aGagne(symbole)) {
                grille.afficher();
                System.out.println("Le joueur " + symbole + " a gagné !");
                return symbole;
            }
            if (grille.estPleine()) {
                grille.afficher();
                System.out.println("Match nul.");
                return 'N';
            }
            if (symbole == 'X') {
                symbole = 'O';
            } else {
                symbole = 'X';
            }
        }
    }

    public static void main(String[] args) {
        partie();
    }
}