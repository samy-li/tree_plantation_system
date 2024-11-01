import java.util.ArrayList;

/**
 * Cette classe représente una association.
 */
public class Association {
    private String name;
    private ArrayList<Volunteer> members;

    /**
     * Constructeur pour initialiser une association avec un nom.
     *
     * @param name Le nom de l'association.
     */
    public Association(String name){
        this.name = name;
        this.members = new ArrayList<>();

    }

    /**
     * Ajoute un volontaire à l'association.
     *
     * @param member Le volontaire à ajouter.
     */
    public void addVolunteer(Volunteer member){
        this.members.add(member);
    }


    /**
     * Retourne la liste des volontaires d'une association.
     *
     * @return Une liste des volontaires membres.
     */
    public ArrayList<Volunteer> getVolunteers(){
        return this.members;
    }


    /**
     * Compte et retourne le nombre d'arbres plantés par les membres d'une association.
     *
     * @return Le nombre total d'arbres plantés.
     */
    private int getNumberOfPlantedTrees() {
        int count = 0;
        for(Volunteer member:this.members){
            if(member.getPlantedTree() != null){
                count++;
            }
        }
        return count;
    }


    /**
     * Retourne la liste des arbres plantés par les volontaires d'une association.
     *
     * @return Une liste des arbres plantés.
     */
    public ArrayList<Tree> getPlantedTrees(){
        ArrayList<Tree> plantedTrees = new ArrayList<>();
        for (Volunteer member:this.members){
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
     * Retourne les informations d'une association.
     *
     * @return Une chaîne contenant les détails de l'association.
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