package organization;

import trees.Tree;
import db.DataBase;
import users.Member;
import users.Team;
import java.util.ArrayList;

/**
 * Cette classe représente una organisation.
 */
public class Organization {
    private int id;
    private String name;
    private String address;
    private String telNumber;
    private String email;
    private ArrayList<Member> members;
    private ArrayList<Team> teams;

    /**
     * Constructeur pour initialiser une organization avec un nom.
     *
     * @param name Le nom de l'organization.
     */
    public Organization(int id, String name, String address, String telNumber, String email){
        this.id = id;
        this.name = name;
        this.address = address;
        this.telNumber = telNumber;
        this.email = email;
        this.members = new ArrayList<>();
        this.teams = new ArrayList<>();

    }

    /**
     * Ajoute un volontaire à l'organization.
     *
     * @param volunteer Le volontaire à ajouter.
     */
    public void addVolunteer(Volunteer volunteer){
        this.volunteers.add(volunteer);
    }


    /**
     * Retourne la liste des volontaires d'une organization.
     *
     * @return Une liste des volontaires membres.
     */
    public ArrayList<Volunteer> getVolunteers(){
        return this.volunteers;
    }


    /**
     * Compte et retourne le nombre d'arbres plantés par les membres d'une organization.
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
     * Retourne la liste des arbres plantés par les volontaires d'une organization.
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
     * Retourne le nom de l'organization.
     *
     * @return Le nom de l'organization.
     */
    public String getName() {
        return name;
    }


    /**
     * Retourne les informations d'une Organization.
     *
     * @return Une chaîne contenant les détails de l'Organization.
     */
    @Override
    public String toString() {
        return "Organization{" +
                "Nom organization='" + this.name + '\'' +
                ", nombre de membres: " + this.volunteers.size() +
                ", nombre d'arbres plantés: " + this.getNumberOfPlantedTrees()+
                '}';
    }

}