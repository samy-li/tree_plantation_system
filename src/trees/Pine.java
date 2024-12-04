package trees;

public class Pine extends Tree {
    private int coneCount;
    public Pine(int id, String postalCode, double height, int age, String condition, int coneCount) {
        super(id, "Pin", postalCode, height, age, "Hiver", condition);
        this.coneCount = coneCount;
    }
    public void dropCones() {
        System.out.println("Le pin " + getId() + " laisse tomber " + coneCount + " pommes de pin.");
    }

}
