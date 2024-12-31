package trees;

public class Cherry extends Tree{
    
    private boolean isFragrant;
    
    public Cherry(int id, String postalCode, double height, int age, String condition, String bloomingSeason, boolean isFragrant, int petalCount){
        super(id, "Ceriser", postalCode, height, age, bloomingSeason, condition);
        
        this.isFragrant = isFragrant;
        
    }

    public Cherry(int id, String postalCode, double height, int age, String season, String etat) {
        super(id, "Ceriser", postalCode, height, age, season, etat);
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
