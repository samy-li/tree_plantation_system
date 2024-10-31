import java.util.ArrayList;

public class Association {
    private String name;
    private ArrayList<Member> members;
    public Association(String name){
        this.name = name;
        this.members = new ArrayList<>();

    }
    public void addMember(Member member){
        this.members.add(member);
    }

    public ArrayList<Member> getMembers(){
        return this.members;
    }

    @Override
    public String toString() {
        return "Association{" +
                "Nom association='" + this.name + '\'' +
                ", nombre de membres: " + this.members.size() +
                ", nombre d'arbres plantés: " + this.getNumberOfPlantedTrees()+
                '}';
    }
}