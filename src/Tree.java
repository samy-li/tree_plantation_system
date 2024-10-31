public class Tree {

    private String type;
    private int age;
    private double height;
    public Tree(String type, int age, double height) {
        this.type = type;
        this.age = age;
        this.height = height;
    }
    public String getType() {
        return type;
    }
    public int getAge() {
        return age;
    }
    public double getHeight() {
        return height ;
    }
    public String afficherDetails() {
        return "Type: " + type + ", Âge: " + age + " ans, Hauteur: " + height + " m";
    }

}