public class Tree {

    private String type;
    private int age;
    private double height;
    //declaration d'un constructeur 
    public Tree(String type, int age, double height) {
        this.type = type;
        this.age = age;
        this.height = height;
    }
    // declaration d'un accesseur pour la variable type
    public String getType() {
        return type;
    }
    //declaration d'un accesseur pour la variable age 
    public int getAge() {
        return age;
    }
    //declaration d'un accesseur pour la variable height
    public double getHeight() {
        return height ;
    }
    //methode qui affiche les details du Tree
    public String afficherDetails() {
        return "Type: " + type + ", Âge: " + age + " ans, Hauteur: " + height + " m";
    }

}