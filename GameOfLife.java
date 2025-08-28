// permet de gerer les grilles et leurs modifications
// il s'agit du fichier central 

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameOfLife {
    private int size = 5;  
    private Cell[][] grid;
    private Random random = new Random();

    // On initiale la grille avec des valeurs aléatoires
    public GameOfLife() {
        grid = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boolean alive = random.nextBoolean();
                grid[i][j] = new Cell(alive);
            }
        }
    }

    // on Compte les voisines vivantes
    private int countAliveNeighbors(int x, int y) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue; 
                int nx = x + i;
                int ny = y + j;
                if (nx >= 0 && nx < size && ny >= 0 && ny < size) {
                    if (grid[nx][ny].isAlive()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // On applique une génération
    public void nextGeneration() {
        Cell[][] newGrid = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int aliveNeighbors = countAliveNeighbors(i, j);
                boolean alive = grid[i][j].isAlive();

                if (alive && (aliveNeighbors == 2 || aliveNeighbors == 3)) {
                    newGrid[i][j] = new Cell(true); 
                } else if (!alive && aliveNeighbors == 3) {
                    newGrid[i][j] = new Cell(true); 
                } else {
                    newGrid[i][j] = new Cell(false); 
                }
            }
        }
        grid = newGrid;
    }

    // On affiche la grille et les statistiques
    public void printStats(int iteration) {
        int aliveCount = 0;
        int deadCount = 0;
        List<String> aliveCells = new ArrayList<>();
        List<String> deadCells = new ArrayList<>();

        System.out.println("\n **** Génération " + iteration + " ****");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j].isAlive()) {
                    System.out.print("1 ");
                    aliveCount++;
                    aliveCells.add("(" + i + "," + j + ")");
                } else {
                    System.out.print("0 ");
                    deadCount++;
                    deadCells.add("(" + i + "," + j + ")");
                }
            }
            System.out.println();
        }

        System.out.println("Cellules vivantes : " + aliveCount);
        System.out.println("Cellules mortes   : " + deadCount);
        System.out.println("Liste vivantes    : " + aliveCells);
        System.out.println("Liste mortes      : " + deadCells);
    }
}
