import java.util.ArrayList;

/**
 * Cette classe représente una association.
 */
public class Association {
    private String name;
    private ArrayList<Volunteer> volunteers;

    /**
     * Constructeur pour initialiser une association avec un nom.
     *
     * @param name Le nom de l'association.
     */
    public Association(String name){
        this.name = name;
        this.volunteers = new ArrayList<>();

    }

    /**
     * Ajoute un volontaire à l'association.
     *
     * @param volunteer Le volontaire à ajouter.
     */
    public void addVolunteer(Volunteer volunteer){
        this.volunteers.add(volunteer);
    }


    /**
     * Retourne la liste des volontaires d'une association.
     *
     * @return Une liste des volontaires membres.
     */
    public ArrayList<Volunteer> getVolunteers(){
        return this.volunteers;
    }


    /**
     * Compte et retourne le nombre d'arbres plantés par les membres d'une association.
     *
     * @return Le nombre total d'arbres plantés.
     */
    private int getNumberOfPlantedTrees() {
        int count = 0;
        for(Volunteer volunteer:this.volunteers){
            if(volunteer.getPlantedTrees() != null){
                count += volunteer.getPlantedTrees().size();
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
        for (Volunteer volunteer:this.volunteers){
            ArrayList<Tree> VolunteerTrees = volunteer.getPlantedTrees();
            if(VolunteerTrees != null){
                plantedTrees.addAll(VolunteerTrees);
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
                ", nombre de membres: " + this.volunteers.size() +
                ", nombre d'arbres plantés: " + this.getNumberOfPlantedTrees()+
                '}';
    }

}