### VARIABLES ###

JC = javac
JCFLAGS = -encoding UTF-8 -implicit:none -nowarn

JVM = java
JVMFLAGS =

### REGLES ESSENTIELLES ###

Accueil.class : Accueil.java Fenetre.class
    ${JC} ${JCFLAGS} Accueil.java

Fenetre.class : Fenetre.java Labyrinthe.class
    ${JC} ${JCFLAGS} Fenetre.java

Labyrinthe.class : Labyrinthe.java Algorithme_de_Lee_le_chemin_le_plus_court.class
    ${JC} ${JCFLAGS} Labyrinthe.java

Algorithme_de_Lee_le_chemin_le_plus_court.class : Algorithme_de_Lee_le_chemin_le_plus_court.java
    ${JC} ${JCFLAGS} Algorithme_de_Lee_le_chemin_le_plus_court.java

### REGLES OPTIONNELLES ###

run : Accueil.class
    ${JVM} ${JVMFLAGS} Accueil

clean :
    -rm -f *.class

### BUTS FACTICES ###

.PHONY : run clean mrproper

### FIN ###