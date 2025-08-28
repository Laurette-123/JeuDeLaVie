        ***** Presentation de la solution *****
Pour resoudre ce probleme (celui du jeu de vie), nous avons: 

- Cree une classe Cell: qui représente une cellule du jeu, 
son seul état important ici est si elle est vivante (true = 1) ou morte (false = 0). 
C’est une classe simple qui encapsule cet état et fournit des méthodes pour le lire et le modifier.

- Cree une Classe GameOfLife: qui est la classe principale ou toutes les interactions sont gerees 
    - Elle ajoute aleatoirement des valeurs booleenes dans la grille 
    - Elle permet a chaque eexcution de demarrer avec une grille differente 
    - Elle permet de faire les statiques en comptant le nombre de cellules vivantes dans une grille (cellule dont la valeur est a 1)
    - Elle permet d'appliquer les regles de transitions du jeu et bien sur pour chaque cellule, s'interesse a 8 voisins 
    - Elle permet aussi d'aficher tous ces resultats.

- Cree un fichier Main: qui permet de porter le processus d'execution du projet. 


        ***** Pour tester notre solution vous devez *****: 
- Apres avoir telecharge le code depuis Github en suivant ce lien : 
- Ouvrir le dossier  contenant le projet dans un terminal ou alors sur VsCode 
- Executer les commandes :  - javac .*java
                            - java Main


Merci !!!! 