package tasks;

import db.DataManager;
import db.DataSet;
import trees.Tree;
import users.Member;
import users.User;

public class TreePlanter {
    private DataSet dataSet;
    private UserInputManager userInputManager;
    private DataManager dataManager;

    public TreePlanter(UserInputManager userInputManager, DataManager dataManager, DataSet dataSet) {
        this.userInputManager = userInputManager;
        this.dataSet = dataSet;
        this.dataManager = dataManager;

    }
    public void planTree() {
        int id = userInputManager.readTreeInput();
        Tree tree = dataManager.getTreeDataManager().getTreeById(id);
        if(tree == null) {
            System.out.println("Aucun arbre avec cet ID dans le système.");
            return;
        }
        int memberId = userInputManager.readMemberInput();
        Member member = dataManager.getMemberDataManager().getMemberById(memberId);
        if(member != null) {
            if(tree.getId() != dataManager.getTreeDataManager().getPlantedTree(id).getId()){
                member.getPlantedTrees().add(tree);
                dataSet.addAPlantedTree(tree);
                System.out.println("L'arbre: " + tree.getType() + " avec l'ID:" + tree.getId() +" a été planté avec succés!");
            }else{
                System.out.println("Cet arbre a déjà été planté");
            }

        }else{
            System.out.println("Aucun membre avec cet ID.");
        }
    }
}
