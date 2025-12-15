Fenetre.class : Fenetre.java
        ${JC} ${JCFLAGS} Fenetre.java

import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
//class Fenetre
public class Fenetre extends JFrame {
    public Fenetre() {
        //creation de la fenetre
        this.setTitle("Accueil");
        this.setSize(1920, 1080);
        this.setLocation(0, 0);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //creation d'un gridlayout pour un bon encadrage
        GridLayout g = new GridLayout(2, 1);
        this.setLayout(g);
        //rajout de l'image labyrinthe.jpg
        BufferedImage img = null;
        try {
            img = ImageIO.read(new File("labyrinthe.jpg"));
        } catch (Exception e) {
            System.out.println("Erreur de changement de l'image :" + e.getMessage());
        }
        //Dans JLabel il y a img
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        //Creation du premier panneau avec ces elements qui se situerons pas rapport au GridLayout en (1, 1)
        JPanel p1 = new JPanel();
        JLabel txt1 = new JLabel("The Labyrinth");
        txt1.setVerticalAlignment(JLabel.CENTER);
        txt1.setHorizontalAlignment(JLabel.CENTER);
        txt1.setFont(new Font("Arial", Font.PLAIN, 96));
        p1.setBackground(Color.GRAY);
        p1.add(txt1);
        //Creation du 2eme panneau avec bouton qui se situera par rapport au GridLayout en (2, 2)
        JPanel p2 = new JPanel();
        JButton b2 = new JButton("Play");
        //JPanel qui accueilleira imageLabel
        JPanel p2_overlay = new JPanel();
        p2_overlay.setLayout(new OverlayLayout(p2_overlay));
        p2_overlay.add(imageLabel);
        p2.add(b2);
        p2.add(p2_overlay);
        //JPanel qui proposera 2 solutions en 2 boutons
        JPanel p4 = new JPanel();
        JButton b3 = new JButton("Chargez une grille existante");
        JButton b4 = new JButton("Construire une nouvelle grille");
        p4.add(b3);
        p4.add(b4);
        //1er actionlistener, quand b2 sera appuyer alors on afficher le JPanel 3 avec :
        //- le txt3 en (1,1) dans le nouveau gridlayout
        //- les bouton p3 et p4 en (1,1) dans le nouveau gridlayout
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel p3 = new JPanel(new GridLayout(2, 1));
                JLabel txt3 = new JLabel("Choix de la grille");
                txt3.setVerticalAlignment(JLabel.CENTER);
                txt3.setHorizontalAlignment(JLabel.CENTER);
                txt3.setFont(new Font("Arial", Font.PLAIN, 72));
                p3.add(txt3);
                getContentPane().removeAll();
                getContentPane().add(p3);
                getContentPane().add(p4);
                revalidate();
                repaint();
            }
        });
        //2eme actionlistener, qui chargera une grille existante aleatoirement
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                p4.remove(b3);
                p4.remove(b4);
                Labyrinthe.main(new String[0]);
            }
        });
        //3eme actionlistener, qui lorque l'on appuyera sur b4, une saisie de texte apparaitre pour pouvoir mettre un nombre paire de 4 à 20 pour la taille de la grille désirer
        b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JPanel p3 = new JPanel(new GridLayout(2, 1));
                JLabel txt3 = new JLabel("Choisissez une taille de 2 à 20");
                txt3.setVerticalAlignment(JLabel.CENTER);
                txt3.setHorizontalAlignment(JLabel.CENTER);
                txt3.setFont(new Font("Arial", Font.PLAIN, 72));
                p3.add(txt3);
                JTextField textfield = new JTextField("Saisissez du texte ici",20);
                p3.add(textfield);

                getContentPane().removeAll();
                getContentPane().add(p3);
                revalidate();
                repaint();
            }
        });
        add(p1);
        add(p2);
        setVisible(true);
    }
}
