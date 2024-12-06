package organization;

import trees.Task;
import trees.Tree;
import db.Database;
import users.Member;
import users.Team;
import users.Volunteer;
import java.util.ArrayList;

/**
 * Cette classe représente una organisation.
 */
public class Organization {
    private String postalCode;
    private String country;
    private String contactPerson;
    private String type;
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

    public Organization(int id,String name, String type, String contactPerson,String contactEmail, String telNumber, String address, String country,String postalCode){
        this.id = id;
        this.name = name;
        this.type = type;
        this.contactPerson = contactPerson;
        this.email = contactEmail;
        this.address = address;
        this.telNumber = telNumber;
        this.country = country;
        this.postalCode = postalCode;
        this.members = new ArrayList<>();
        this.teams = new ArrayList<>();
    }

    /**
     * Ajoute un volontaire à l'organization.
     *
     * @param member Le membre à ajouter.
     */
    public void addMember(Member member){
        this.members.add(member);
    }


    /**
     * Retourne la liste des membres d'une organization.
     *
     * @return Une liste de Member.
     */
    public ArrayList<Member> getMembers(){
        return this.members;
    }


    /**
     * Compte et retourne le nombre d'arbres plantés par les membres d'une organization.
     *
     * @return Le nombre total d'arbres plantés.
     */
   /* private int getNumberOfPlantedTrees() {
        int count = 0;
        for(Volunteer volunteer:this.volunteers){
            if(volunteer.getPlantedTrees() != null){
                count += volunteer.getPlantedTrees().size();
            }
        }
        return count;
    }*/


    /**
     * Retourne la liste des arbres plantés par les volontaires d'une organization.
     *
     * @return Une liste des arbres plantés.
     */
   public ArrayList<Tree> getPlantedTrees(){
        ArrayList<Tree> plantedTrees = new ArrayList<>();
        for (Member member:this.members){
            ArrayList<Tree> VolunteerTrees = member.getPlantedTrees();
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


    public String getAddress() {
        return address;
    }


    public String getTelNumber() {
        return telNumber;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public String getType() {
        return type;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTelNumber(String telNumber) {
        this.telNumber = telNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retourne les informations d'une Organization.
     *
     * @return Une chaîne contenant les détails de l'Organization.
     */
    @Override
    public String toString() {
       return "Organisation{" + "\n" +
                "ID de l'organisation: " + this.getId() + "\n" +
                "Nom organisation: " + this.name + '\n' +
                "Nombre d'équipes: " + this.teams.size() + '\n' +
                "Nombre de membres (volontaires et employés): " + this.members.size() + "\n" +
                "Nombre d'arbres surveillès et plantés: " + "this.getNumberOfPlantedTrees()" + "\n" +
                "}\n";
    }

    public void addTeam(Team team) {
        this.teams.add(team);
    }

    public ArrayList<Task> getTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        for(Team team:this.teams){
            for(Member member:team.getMembers()){
                for(Task task:member.getTasks()){
                    tasks.add(task);
                }
            }
        }
        return tasks;
    }
}