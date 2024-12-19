package trees;

public class Cerisier extends Tree{
    
    private boolean isFragrant;
    
    public Cerisier(int id, String postalCode, double height, int age, String condition, String bloomingSeason, boolean isFragrant, int petalCount){
        super(id, "Ceriser", postalCode, height, age, bloomingSeason, condition);
        
        this.isFragrant = isFragrant;
        
    }
    
    public void diffuseParfum(){
        if (isFragrant) {
            System.out.println("Le cerisier " + getId() + " diffuse un doux parfum.");
        } else {
            System.out.println("Le cerisier " + getId() + " n'a pas de parfum.");
        }
    }
    public void uniqueAction() {
        diffuseParfum();
    }
}

