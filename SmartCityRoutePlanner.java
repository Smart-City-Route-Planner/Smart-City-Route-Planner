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

