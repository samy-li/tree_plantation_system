package trees;

public class Mango extends Tree {
    private double fruitSize; // Taille moyenne des mangues en grammes
    public Mango(int id, String postalCode, double height, int age, String condition, double fruitSize){
        super(id, "Manguier", postalCode, height, age, "Été", condition);
        if (fruitSize < 0) {
            throw new IllegalArgumentException("La taille des fruits doit être positive.");
        }
        this.fruitSize = fruitSize;
    }

    public void setFruitSize(double fruitSize) {
        if (fruitSize < 0) {
            throw new IllegalArgumentException("La taille des fruits doit être positive.");
        }
        this.fruitSize = fruitSize;
    }
    public double getFruitSize(){
        return fruitSize;
    }
    /**
     * Simule la production de mangues par le manguier.
     */
    public void produceMangoes(){
        System.out.println("Le manguier ID: " + getId() + " produit des mangues de " + fruitSize + " grammes.");
    }
    }

