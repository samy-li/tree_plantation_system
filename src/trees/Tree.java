package trees;
public abstract class Tree {
    protected int id;
    protected String type;
    protected String postalCode;
    protected double height;
    protected int age;
    protected String season;
    protected String condition;
    public Tree(int id, String type, String postalCode, double height, int age, String season, String condition){
        this.id = id;
        this.type = type;
        this.postalCode = postalCode;
        this.height = height;
        this.age = age;
        this.season = season;
        this.condition = condition;
    }
}