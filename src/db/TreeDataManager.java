package db;

import trees.Tree;

import java.util.ArrayList;

public class TreeDataManager {
    private ArrayList<Tree> trees;
    private ArrayList<Tree> plantedTrees;
    public TreeDataManager(DataSet dataSet) {
        this.trees = dataSet.getTrees();
        this.plantedTrees = dataSet.getPlantedTrees();

    }

    public ArrayList<Tree> getTrees() {
        return trees;
    }

    public Tree getTreeById(int id) {
        for (Tree tree : this.trees) {
            if (tree.getId() == id) {
                return tree;
            }
        }
        return null;
    }
    public Tree getPlantedTree(int id) {
        for (Tree tree : this.plantedTrees) {
            if (tree.getId() == id) {
                return tree;
            }
        }
        return null;
    }
}
