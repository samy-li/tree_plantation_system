package db;

import trees.Tree;

import java.util.ArrayList;

public class TreeDataManager {
    private ArrayList<Tree> trees;
    public TreeDataManager(ArrayList<Tree> trees) {
        this.trees = trees;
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
}
