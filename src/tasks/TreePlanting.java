package tasks;

import db.DataSet;
import trees.Tree;

import java.util.ArrayList;

public class TreePlanting {
    private ArrayList<Tree> plantedTrees;
    private DataSet dataset;
    private UserInputManager userInputManager;
    public TreePlanting(ArrayList<Tree> plantedTrees, DataSet dataSet, UserInputManager inputManager) {
        this.plantedTrees = plantedTrees;
        this.dataset = dataSet;
        this.userInputManager = inputManager;
    }

    public void planTree() {
        int id = userInputManager.readTreeInput();
        ArrayList<Tree> trees = dataset.getTrees();
        for(Tree tree : trees) {
            if(tree.getId() == id) {
                if(!plantedTrees.contains(tree)) {
                    plantedTrees.add(tree);
                }
                else {
                    System.out.println("Cet arbre a déjà été planté");
                }
            }else {
                System.out.println("Aucun arbre avec cet ID");
            }
        }

    }
}
