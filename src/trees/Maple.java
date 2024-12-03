package trees;

public class Maple extends Tree {
    
    private boolean producesSap;
    public Maple(int id, String postalCode, double height, int age, String condition, boolean producesSap){
        
            super(id, "Érable", postalCode, height, age, "Printemps", condition);
            this.producesSap = producesSap;
    }
    public void produceSap(){}
}
