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
