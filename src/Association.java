import java.util.ArrayList;

public class Association {
    private String name;
    private ArrayList<Member> members;

    /**
     * Constructeur de la classe Association.
     *
     * @param name Le nom de l'association.
     */
    public Association(String name){
        this.name = name;
        this.members = new ArrayList<>();

    }



    /**
     * Ajoute un membre à l'association.
     *
     * @param member Le membre à ajouter.
     */
    public void addMember(Member member){
        this.members.add(member);
    }


    /**
     * Retourne la liste des membres de l'association.
     *
     * @return Une liste d'objets Member représentant les membres de l'association.
     */
    public ArrayList<Member> getMembers(){
        return this.members;
    }


    /**
     * Retourne le nombre total d'arbres plantés par l'association.
     *
     * @return Le nombre d'arbres plantés.
     */
    private int getNumberOfPlantedTrees() {
        int count = 0;
        for(Member member:this.members){
            if(member.getPlantedTree() != null){
                count++;
            }
        }
        return count;
    }


    /**
     * Retourne la liste des arbres plantés par les membres de l'association.
     *
     * @return Une liste d'objets Tree représentant les arbres plantés.
     */
    public ArrayList<Tree> getPlantedTrees(){
        ArrayList<Tree> plantedTrees = new ArrayList<>();
        for (Member member:this.members){
            Tree plantedTree = member.getPlantedTree();
            if(plantedTree != null){
                plantedTrees.add(plantedTree);
            }
        }
        return plantedTrees;

    }


    /**
     * Retourne le nom de l'association.
     *
     * @return Le nom de l'association.
     */
    public String getName() {
        return name;
    }


    /**
     * Retourne les informations de l'association.
     *
     * @return Une chaîne contenant les informations de l'association.
     */
    @Override
    public String toString() {
        return "Association{" +
                "Nom association='" + this.name + '\'' +
                ", nombre de membres: " + this.members.size() +
                ", nombre d'arbres plantés: " + this.getNumberOfPlantedTrees()+
                '}';
    }

}