

public class Volunteer {

    private String name;
    private Tree plantedTree;
    public Volunteer(String name){
        this.name = name;
    }
    public void plantTree(String type, int age, int height){
        this.plantedTree = new Tree(type, age, height);
    }
    public Tree getPlantedTree(){
        return this.plantedTree;
    }

    public String getName() {
        return name;
    }
}