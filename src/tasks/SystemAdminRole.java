package tasks;

public interface SystemAdminRole {
    void afficherListeArbresSurveillesParOrganisation();

    void afficherListeArbresSurveillesParEquipe();

    void afficherListeArbresSurveillesParMembre();

    void ajouterMembreAEquipe();

    void ajouterNouvelleOrganisation();

    void rechercherOrganisationParID();

    void afficherEquipesOrganisation();

    void ajouterEquipeAOrganisation();

    void affichageOrganisations();

    void afficherTachesParZone();
}
