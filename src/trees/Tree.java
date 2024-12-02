package trees;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Tree {
    private int id;
    private String type;
    private String postalCode;
    private  double height;
    private  int age;
    private String season;
    private String etat;
    private static final String DEFAULT_FILE_PATH = "C:\\Users\\PC\\Desktop\\projet 2\\mgl-7010-projet-2\\src\\trees";
    public Tree(int id, String type, String postalCode, double height, int age, String season, String condition){
        this.id = id;
        this.type = type;
        this.postalCode = postalCode;
        this.height = height;
        this.age = age;
        this.season = season;
        this.etat = condition;

    }
        // Getters et setters pour les attributs
        public int getId() {
            return id;
        }
        public String getType() {
            return type;
        }
    
        public String getPostalCode() {
            return postalCode;
        }
        public double getHeight() {
            return height;
        }
    
        public int getAge() {
            return age;
        } 
        public String getSeason() {
            return season;
        }
        public String getEtat() {
            return etat;
        }
      /* Affiche les informations générales de l'arbre.
     */  
    public void displayInfo(){
        System.out.println("ID: " + id + ", Type: " + type + ", Code Postal: " + postalCode +
        ", Hauteur: " + height + " m, Âge: " + age + " ans, Saison: " + season + ", État: " + condition);
    } 
      /**
     * Charge les arbres depuis un fichier CSV.
     *
     * @param filePath Le chemin du fichier CSV.
     * @return Une liste d'arbres.
     */
     /**
 * Charge les arbres depuis un fichier CSV et les instancie en tant qu'objets de type Tree.
 * 
 * @param filePath Le chemin du fichier CSV contenant les informations des arbres.
 * @return Une liste d'objets Tree représentant les arbres chargés.
 */
public static List<Tree> loadTreesFromCSV(String filePath) {
   

}
}