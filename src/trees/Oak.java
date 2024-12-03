package trees;

public class Oak extends Tree{
    private boolean producesAcorns;

    public Oak(int id, String postalCode, double height, int age, String condition, boolean producesAcorns) {
        super(id, "Chêne", postalCode, height, age, "Automne", condition);
        this.producesAcorns = producesAcorns;
}
public void produceAcorns(){
    if (producesAcorns) {
        System.out.println("Le chêne " + getId() + " produit des glands.");
    } else {
        System.out.println("Le chêne " + getId() + " ne produit pas de glands.");
    }
}
}