package SmartCityRoutePlanner;

import java.util.*;

// Enum to represent the different outcomes of adding a road
enum AddRoadStatus {
    SUCCESS,
    LOCATION1_NOT_FOUND,
    LOCATION2_NOT_FOUND,
    SAME_LOCATION
}

// AVL Tree Node for storing location data
class AVLNode {
    String location;
    AVLNode left, right;
    int height;

    public AVLNode(String location) {
        this.location = location;
        this.height = 1;
    }
}

// AVL Tree implementation for storing locations
class AVLTree {
    AVLNode root;

    // Get height of node
    int height(AVLNode node) {
        if (node == null) return 0;
        return node.height;
    }

    // Get maximum of two integers
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

     // Right rotate subtree rooted with y
    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;
        return x;
    }
    
    // Left rotate subtree rooted with x
    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;
        return y;
    }
   
    // Get balance factor of node
    int getBalance(AVLNode node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

