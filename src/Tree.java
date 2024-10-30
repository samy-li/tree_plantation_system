public class Tree {

    private String type;
    private int age;
    private double height;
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