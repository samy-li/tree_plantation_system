package trees;

import tasks.Task;

import java.util.ArrayList;

public class Tree {


    private int id;
    private String type;
    private String postalCode;
    private  double height;
    private  int age;
    private String season;
    private String condition;
    private ArrayList<Task> tasks;


    public Tree(int id,String type, String postalCode, double height, int age, String season, String condition){
       this.type=type;
        this.id = id;
        this.postalCode = postalCode;
        this.height = height;
        this.age = age;
        this.season = season;
        this.condition = condition;
        this.tasks = new ArrayList<>();
    }

    public Tree(int id, String postalCode, double height, int age, String condition) {
        this.id = id;
        this.postalCode = postalCode;
        this.height = height;
        this.age = age;
        this.condition = condition;
        this.tasks = new ArrayList<>();
    }

    // Getters et setters pour les attributs
        public int getId() {
            return this.id;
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
        public String getCondition() {
            return condition;
        }
        public void setCondition(String condition) {
        this.condition = condition;
        }
        public void setType(String type) {
            this.type = type;
        }
      /* Affiche les informations générales de l'arbre.
     */  


   /**
     * Retourne les détails de l'arbre sous forme de chaîne de caractères.
     *
     * @return Les détails de l'arbre incluant le type, l'âge et la hauteur.
     */
    public String afficherDetails() {
        return "ID: " + this.getId() +" Type: " + type + ", Âge: " + age + " ans, Hauteur: " + height;
    }

    public void addTask(Task task) {
        this.tasks.add(task);
    }

    public ArrayList<Task> getTasks() {
        return tasks;

    }
}
