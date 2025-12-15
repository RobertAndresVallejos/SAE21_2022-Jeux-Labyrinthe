Labyrinthe.class : Labyrinthe.java
        ${JC} ${JCFLAGS} Labyrinthe.java

import javax.swing.*;
import java.awt.*;
public class Labyrinthe extends Algorithme_de_Lee_le_chemin_le_plus_court {

    /** Les dimensions de grille et des obstacles en constantes */
    private static final int dimGL = 10; /** dimension de la grille */
    private static final int pctObstacles = 40; /** pourcentage des blocs innaccessibles */

    public static void main(String[] args) {
        int nbObstacles = (int) dimGL * dimGL * pctObstacles / 100; /* blocs innaccessibles */
        int numObstacles;

        JFrame fenetre = new JFrame("Labyrinthe");
        fenetre.setSize(50 * dimGL, 50 * dimGL);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(null);

        int t, xt, yt; /** position aléatoire de Thesee */
        int s, xs, ys; /** position aléatoire de Sortie */
        int o, xo, yo; /** position aléatoire d'un Obstacle */
        int x, y; /* coordonnées des points de la grille */
        int dimGR = dimGL * dimGL;
        /* génération d'un entier >= 0 et < dimGR */
        t = (int)(Math.random() * dimGR);
        s = (int)(Math.random() * dimGR);
        xt = t / dimGL;
        yt = t % dimGL;
        xs = s / dimGL;
        ys = s % dimGL;

        /* Fabrication de la grille si pctObstacles<>0 */
        int[][] mat;
        mat  = new int[dimGL][dimGL];
        numObstacles = 0;
        while (numObstacles < nbObstacles) {
            o = (int)(Math.random() * dimGR);
            xo = o / dimGL;
            yo = o % dimGL;
            numObstacles++;
            mat[xo][yo] = 1; /* Obstacle mis à 1 - Erreur acceptée si obstacle déjà choisi */
        }
        mat[xt][yt] = 0; /* libération de la position de Thesee */
        mat[xs][ys] = 0; /* libération de la position de Sortie */

        GridLayout gestionnaire = new GridLayout(dimGL, dimGL);
        fenetre.setLayout(gestionnaire);
        for(int i = 0; i < dimGR; i++){
            JButton thisButton = new JButton();
            x = i / dimGL;
            y = i % dimGL;
            if (mat[x][y]==1) { thisButton.setText(""); thisButton.setBackground(new Color(0,0,0)); }
            if (i==t) { thisButton.setText("T"); thisButton.setBackground(new Color(0,255,0)); }
            if (i==s) { thisButton.setText("S"); thisButton.setBackground(new Color(255,255,0)); }
            fenetre.add(thisButton);
        }
        fenetre.setVisible(true);
        /** Trouver le chemin le plus court pour libérer Thesee */
        int distance_minimale = Trouver_le_chemin_le_plus_court(mat, xt, yt, xs, ys);

        String str;
        if (distance_minimale != -1) {
            str = "Thesee trouve la destination " + " en " + distance_minimale + " pas";
        } else {
            str = "Thesee ne peut pas trouver la sortie";
        }
        fenetre.setTitle(str);
        System.out.println(str);
    }
}
