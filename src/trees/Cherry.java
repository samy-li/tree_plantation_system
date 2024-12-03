package trees;

public class Cherry extends Tree{
    private String bloomingSeason;
    private boolean isFragrant;
    private int petalCount;
    public Cherry(int id, String postalCode, double height, int age, String condition, String bloomingSeason, boolean isFragrant, int petalCount){
        super(id, "Ceriser", postalCode, height, age, bloomingSeason, condition);
        this.bloomingSeason = bloomingSeason;
        this.isFragrant = isFragrant;
        this.petalCount = petalCount;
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
