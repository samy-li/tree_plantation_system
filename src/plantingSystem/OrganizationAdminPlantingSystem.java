package plantingSystem;

import tasks.SystemAdminTaskManager;

import java.util.Scanner;

public class OrganizationAdminPlantingSystem {

    private SystemAdminTaskManager taskManager;
    private Scanner scanner;
    private PlantingSystem plantingSystem;

    public OrganizationAdminPlantingSystem(PlantingSystem plantingSystem, SystemAdminTaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
        this.plantingSystem = plantingSystem;
    }

    public void startSystem() {}
}
