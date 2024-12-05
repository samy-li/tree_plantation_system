package users;


import java.util.ArrayList;

/**
 * Cette classe représente un volontaire d'une association il est caractérisé
 * par un nom et un arbre planté.
 */


public class Volunteer {

    private String name;
    private ArrayList<Tree> plantedTrees;

    /**
     * Constructeur pour initialiser un volontaire avec un nom.
     *
     * @param name Le nom du volontaire.
     */
    public Volunteer(int id, String name, String role, ArrayList<Task> tasks){
        super(id, name, role);
        this.tasks = tasks;
        this.plantedTrees = new ArrayList<>();
    }

     /**
     * Permet à un volontaire de planter un arbre.
     *
     * @param type   Le type de l'arbre à planter.
     * @param age    L'âge de l'arbre à planter.
     * @param height La hauteur de l'arbre à planter.
     */
    public void plantTree(String type, int age, double height){
        Tree plantedTree = new Tree(type, age, height);
        this.plantedTrees.add(plantedTree);
    }

    /**
     * Récupère l'arbre planté par un volontaire.
     *
     * @return L'arbre planté, ou null si aucun arbre n'a été planté.
     */
    public ArrayList<Tree> getPlantedTrees(){
        return this.plantedTrees;
    }


/**
     * Retourne le nom du volontaire.
     *
     * @return Le nom du volontaire.
     */
    public String getName() {
        return name;
    }
}