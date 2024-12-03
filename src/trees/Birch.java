package trees;

public class Birch extends Tree{
    
    String barkTexture;
    int coldResistance;
    public Birch(int id, String postalCode, double height, int age, String condition) {
        super(id, "Bouleau", postalCode, height, age, "Hiver", condition);
        
    }
     /**
     * Simule la perte de l'écorce du bouleau.
     */
    public void shedBark() {
        System.out.println("Le bouleau " + getId() + " perd son écorce avec une texture " + barkTexture + ".");
    }
    public void testColdResistance() {}
    
}
