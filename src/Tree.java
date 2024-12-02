/**
 * Classe représentant un arbre avec des attributs pour le type, l'âge et la hauteur.
 */
public class Tree {

    private String type;
    private int age;
    private double height;
    private String condition;

    /**
     * Constructeur de la classe Tree*/
    public Tree(String type, int age, double height,String condition) {
        this.type = type;
        this.age = age;
        this.height = height;
        this.condition= condition;
    }

    /**
     * Retourne le type de l'arbre.
     *
     * @return Le type de l'arbre.
     */
    public String getType() {
        return type;
    }

    /**
     * Retourne l'âge de l'arbre en années.
     *
     * @return L'âge de l'arbre.
     */
    public int getAge() {
        return age;
    }

    /**
     * Retourne la hauteur de l'arbre en mètres.
     *
     * @return La hauteur de l'arbre.
     */
    public double getHeight() {
        return height;
    }

    /**
     * Retourne les détails de l'arbre sous forme de chaîne de caractères.
     *
     * @return Les détails de l'arbre incluant le type, l'âge et la hauteur.
     */
    public String afficherDetails() {
        return "Type: " + type + ", Âge: " + age + " ans, Hauteur: " + height;
    }
}