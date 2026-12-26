/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Raphael
 */
package morpion;

public class Grille {

    private char[][] cases = new char[3][3];

    public Grille() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cases[i][j] = '.';
            }
        }
    }

    public void afficher() {
        System.out.println("  1 2 3");
        for (int i = 0; i < 3; i++) {
            String texte = "" + (i + 1);
            for (int j = 0; j < 3; j++) {
                texte = texte + " " + cases[i][j];
            }
            System.out.println(texte);
        }
    }
    public boolean estLibre(int i, int j) {
        return cases[i][j] == '.';
    }

    public void placer(int i, int j, char symbole) {
        cases[i][j] = symbole;
    }
        public boolean aGagne(char s) {
        for (int i = 0; i < 3; i++) {
            if (cases[i][0] == s && cases[i][1] == s && cases[i][2] == s) {
                return true;
            }
            if (cases[0][i] == s && cases[1][i] == s && cases[2][i] == s) {
                return true;
            }
        }
        if (cases[0][0] == s && cases[1][1] == s && cases[2][2] == s) {
            return true;
        }
        return cases[0][2] == s && cases[1][1] == s && cases[2][0] == s;
    }

    public boolean estPleine() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (cases[i][j] == '.') {
                    return false;
                }
            }
        }
        return true;
    }
}