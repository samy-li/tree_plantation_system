package db;

import organization.Organization;

import java.util.ArrayList;

public class OrganizationDataManager {
    private ArrayList<Organization> organizations;
    public OrganizationDataManager(ArrayList<Organization> organizations) {
        this.organizations = organizations;
    }
    public ArrayList<Organization> getOrganizations() {
        return organizations;
    }
    public Organization getOrganizationById(int id) {
        for (Organization organization : organizations) {
            if (organization.getId() == id) {
                return organization;
            }
        }
        return null;
    }
}
