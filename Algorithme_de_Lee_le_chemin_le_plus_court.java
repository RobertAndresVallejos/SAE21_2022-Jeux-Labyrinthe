Algorithme_de_Lee_le_chemin_le_plus_court.class : Algorithme_de_Lee_le_chemin_le_plus_court.java
        ${JC} ${JCFLAGS} Algorithme_de_Lee_le_chemin_le_plus_court.java

import java.util.ArrayDeque;
import java.util.Queue;
// Un noeud du labyrinthe
class Noeud
{
    /** "x, y" représentent les coordonnées des éléments de la matrice, et */
    /** "distance" représente la distance en nombre de cellules minimale depuis la position de Thesee */
    int x, y, distance;
    Noeud(int x, int y, int distance)
    {
        this.x = x;
        this.y = y;
        this.distance = distance;
    }
}
class Algorithme_de_Lee_le_chemin_le_plus_court
{
    // Les tableaux ci-dessous donnent les quatre mouvements possibles
    //(-1,0) gauche ; (0,-1) bas ; (0,1) haut ; (1,0) droite
    private static final int[] ligne = { -1, 0, 0, 1 };
    private static final int[] colonne = { 0, -1, 1, 0 };
    /**
     * Fonction pour vérifier s'il est possible d'aller à la position
     * @param ligne
     * @param colonne
     * à partir de la position actuelle. La fonction renvoie faux si
     * ligne<0 ou ligne>dimension matrice
     * colonne<0 ou colonne>dimension matrice
     * (ligne, colonne) n'est pas une position valide
     * ou a une valeur 0 = bloquée
     * ou cellule déjà visitée CellulesVisitees[ligne][colonne]=true
     */
    public static boolean CelluleValide(int[][] mat, boolean[][] CellulesVisitees, int ligne, int colonne)
    {
        return (ligne >= 0) && (ligne < mat.length) && (colonne >= 0) && (colonne < mat[0].length)
                && mat[ligne][colonne] == 0 && !CellulesVisitees[ligne][colonne];
    }
    // Trouve le chemin le plus court possible dans une matrice "mat" depuis la source
    // cellule (i, j) vers cellule de destination (x, y)
    public static int Trouver_le_chemin_le_plus_court(int[][] mat, int i, int j, int x, int y)
    {
        // cas de base : entrée invalide
        if (mat == null || mat.length == 0 || mat[i][j] == 1 || mat[x][y] == 1) {
            return -1;
        }
        // Matrice (M × N), ici M=N par construction
        int M = mat.length;
        int N = mat[0].length;
        // construit une matrice pour garder une trace des cellules visitées
        boolean[][] CellulesVisitees = new boolean[M][N];
        // crée une Queue vide
        Queue<Noeud> q = new ArrayDeque<>();
        // marque la cellule source comme visitée et met en file d'attente le noeud source
        CellulesVisitees[i][j] = true;
        q.add(new Noeud(i, j, 0));
        // stocke la longueur du chemin le plus long de la source à la destination
        int distance_minimale = Integer.MAX_VALUE;
        // boucle jusqu’à ce que queue soit vide
        while (!q.isEmpty())
        {
            // retirer de la file d'attente le noeud frontal et le traiter
            Noeud noeud = q.poll();
            // (i, j) représente une cellule courante, et "dist" stocke sa
            // distance minimale de la source
            i = noeud.x;
            j = noeud.y;
            int dist = noeud.distance;
            // si la destination est trouvée, modifier "distance_minimale" et stopper
            if (i == x && j == y)
            {
                distance_minimale = dist;
                break;
            }
            // vérifie les quatre mouvements possibles à partir de la cellule actuelle
            // et mettre en file d'attente chaque mouvement valide
            for (int k = 0; k < 4; k++)
            {
                // vérifie s'il est possible d'aller à la position
                // (i + ligne[k], j + colonne[k]) à partir de la position actuelle
                if (CelluleValide(mat, CellulesVisitees, i + ligne[k], j + colonne[k]))
                {
                    // marque la cellule suivante comme visitée et la met en file d'attente
                    CellulesVisitees[i + ligne[k]][j + colonne[k]] = true;
                    q.add(new Noeud(i + ligne[k], j + colonne[k], dist + 1));
                }
            }
        }
        if (distance_minimale != Integer.MAX_VALUE) {
            return distance_minimale;
        }
        return -1;
    }
}
