package trees;

public class Birch extends Tree{
    
    String barkTexture;
    int coldResistance;
    public Birch(int id, String postalCode, double height, int age, String condition) {
        super(id, "Bouleau", postalCode, height, age, "Hiver", condition);
        
    }

    public Birch(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Birch", postalCode, height, age, season, etat);
    }

    /**
     * Simule la perte de l'écorce du bouleau.
     */
    public void shedBark() {
        System.out.println("Le bouleau " + getId() + " perd son écorce avec une texture " + barkTexture + ".");
    }
    
    public void testColdResistance() {
    if (coldResistance >= 8) {

            
        System.out.println("Le bouleau " + getId() + " est très résistant au froid.");
    } else {
        System.out.println("Le bouleau " + getId() + " ne résiste pas bien au froid.");
    }

}
public void uniqueAction(){
shedBark();
        testColdResistance();}
        }
