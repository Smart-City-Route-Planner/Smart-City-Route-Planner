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

    // Insert a location into the AVL tree
    AVLNode insert(AVLNode node, String location) {
        if (node == null) return new AVLNode(location);

        if (location.compareTo(node.location) < 0) node.left = insert(node.left, location);
        else if (location.compareTo(node.location) > 0) node.right = insert(node.right, location);
        else return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && location.compareTo(node.left.location) < 0) return rightRotate(node);
        if (balance < -1 && location.compareTo(node.right.location) > 0) return leftRotate(node);
        if (balance > 1 && location.compareTo(node.left.location) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && location.compareTo(node.right.location) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public insert method
    public void insert(String location) {
        root = insert(root, location);
    }

    // Check if location exists in the AVL Tree
    public boolean contains(String location) {
        return contains(root, location);
    }

    private boolean contains(AVLNode node, String location) {
        if (node == null) return false;
        if (location.equals(node.location)) return true;
        if (location.compareTo(node.location) < 0) return contains(node.left, location);
        else return contains(node.right, location);
    }

    // Delete a location from the AVL tree
    public void delete(String location) {
        root = delete(root, location);
    }

    private AVLNode delete(AVLNode root, String location) {
        if (root == null) return root;

        if (location.compareTo(root.location) < 0) root.left = delete(root.left, location);
        else if (location.compareTo(root.location) > 0) root.right = delete(root.right, location);
        else {
            if (root.left == null || root.right == null) {
                AVLNode temp = null;
                if (root.left == null) temp = root.right;
                else temp = root.left;
                if (temp == null) {
                    temp = root;
                    root = null;
                } else root = temp;
            } else {
                AVLNode temp = minValueNode(root.right);
                root.location = temp.location;
                root.right = delete(root.right, temp.location);
            }
        }

        if (root == null) return root;

        root.height = max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0) return rightRotate(root);
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        if (balance < -1 && getBalance(root.right) <= 0) return leftRotate(root);
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // Find the node with minimum value
    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    // In-order traversal to get all locations
    public void inorder(AVLNode node, List<String> locations) {
        if (node != null) {
            inorder(node.left, locations);
            locations.add(node.location);
            inorder(node.right, locations);
        }
    }

    // Public method to get all locations
    public List<String> getAllLocations() {
        List<String> locations = new ArrayList<>();
        inorder(root, locations);
        return locations;
    }
}

// Graph representation using adjacency list
class TransportNetwork {
    private Map<String, List<String>> adjacencyList;
    private AVLTree locationTree;

    public TransportNetwork() {
        adjacencyList = new HashMap<>();
        locationTree = new AVLTree();
    }

    // Add a location to the network
    public boolean addLocation(String location) {
        if (locationTree.contains(location)) {
            return false; // Location already exists
        }

        locationTree.insert(location);
        adjacencyList.put(location, new ArrayList<>());
        return true;
    }

    // Remove a location from the network
    public boolean removeLocation(String location) {
        if (!locationTree.contains(location)) {
            return false; // Location doesn't exist
        }

        // Remove all connections to this location
        for (String loc : adjacencyList.keySet()) {
            adjacencyList.get(loc).remove(location);
        }

        adjacencyList.remove(location);
        locationTree.delete(location);
        return true;
    }

<<<<<<< HEAD
   // Remove a road between two locations
=======
    // Add a road between two locations
    public AddRoadStatus addRoad(String location1, String location2) {
        if (!locationTree.contains(location1)) {
            return AddRoadStatus.LOCATION1_NOT_FOUND;
        }

        if (!locationTree.contains(location2)) {
            return AddRoadStatus.LOCATION2_NOT_FOUND;
        }

        if (location1.equals(location2)) {
            return AddRoadStatus.SAME_LOCATION;
        }

        if (!adjacencyList.get(location1).contains(location2)) {
            adjacencyList.get(location1).add(location2);
        }

        if (!adjacencyList.get(location2).contains(location1)) {
            adjacencyList.get(location2).add(location1);
        }

        return AddRoadStatus.SUCCESS;
    }

    // Remove a road between two locations
>>>>>>> feature/ashen
    public boolean removeRoad(String location1, String location2) {
        if (!locationTree.contains(location1) || !locationTree.contains(location2)) {
            return false; // One or both locations don't exist
        }

        adjacencyList.get(location1).remove(location2);
        adjacencyList.get(location2).remove(location1);
        return true;
    }
<<<<<<< HEAD

    // DFS traversal using a stack
    public void dfsTraversal(String startLocation) {
        if (!locationTree.contains(startLocation)) {
            System.out.println("Location does not exist!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();

        stack.push(startLocation);
        System.out.println("DFS Traversal starting from " + startLocation + ":");

        while (!stack.isEmpty()) {
            String location = stack.pop();
            if (!visited.contains(location)) {
                System.out.print(location + " ");
                visited.add(location);
            }

            for (String neighbor : adjacencyList.get(location)) {
                if (!visited.contains(neighbor)) {
                    stack.push(neighbor);
                }
            }
        }
        System.out.println();
    } 

    // BFS traversal using a queue
    public void bfsTraversal(String startLocation) {
        if (!locationTree.contains(startLocation)) {
            System.out.println("Location does not exist!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(startLocation);
        queue.add(startLocation);
        System.out.println("BFS Traversal starting from " + startLocation + ":");

        while (!queue.isEmpty()) {
            String location = queue.poll();
            System.out.print(location + " ");

            for (String neighbor : adjacencyList.get(location)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Display all connections in the network
    public void displayAllConnections() {
        for (String location : adjacencyList.keySet()) {
            System.out.print(location + " is connected to: ");
            List<String> connections = adjacencyList.get(location);
            if (connections.isEmpty()) {
                System.out.println("No connections");
            } else {
                for (int i = 0; i < connections.size(); i++) {
                    System.out.print(connections.get(i));
                    if (i < connections.size() - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }
        }
    }


    
 // Main class for Smart City Route Planner
    public class SmartCityRoutePlanner {
        private static TransportNetwork network = new TransportNetwork();
        private static Scanner scanner = new Scanner(System.in);
=======
>>>>>>> feature/ashen

    // DFS traversal using a stack
    public void dfsTraversal(String startLocation) {
        if (!locationTree.contains(startLocation)) {
            System.out.println("Location does not exist!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();

        stack.push(startLocation);
        System.out.println("DFS Traversal starting from " + startLocation + ":");

        while (!stack.isEmpty()) {
            String location = stack.pop();
            if (!visited.contains(location)) {
                System.out.print(location + " ");
                visited.add(location);
            }

            for (String neighbor : adjacencyList.get(location)) {
                if (!visited.contains(neighbor)) {
                    stack.push(neighbor);
                }
            }
        }
        System.out.println();
    }

    // BFS traversal using a queue
    public void bfsTraversal(String startLocation) {
        if (!locationTree.contains(startLocation)) {
            System.out.println("Location does not exist!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(startLocation);
        queue.add(startLocation);
        System.out.println("BFS Traversal starting from " + startLocation + ":");

        while (!queue.isEmpty()) {
            String location = queue.poll();
            System.out.print(location + " ");

            for (String neighbor : adjacencyList.get(location)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Display all connections in the network
    public void displayAllConnections() {
        for (String location : adjacencyList.keySet()) {
            System.out.print(location + " is connected to: ");
            List<String> connections = adjacencyList.get(location);
            if (connections.isEmpty()) {
                System.out.println("No connections");
            } else {
                for (int i = 0; i < connections.size(); i++) {
                    System.out.print(connections.get(i));
                    if (i < connections.size() - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }
        }
    }

    // Display all locations in the network
    public void displayAllLocations() {
        System.out.println("\n--- All Locations ---");
        List<String> locations = locationTree.getAllLocations();
        for (String location : locations) {
            System.out.println(location);
        }
    }
}

// Main class for Smart City Route Planner
public class SmartCityRoutePlanner {
    private static TransportNetwork network = new TransportNetwork();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getValidChoice(1, 7);

            switch (choice) {
                case 1:
                    addLocation();
                    break;
                case 2:
                    removeLocation();
                    break;
                case 3:
                    addRoad();
                    break;
                case 4:
                    removeRoad();
                    break;
                case 5:
                    displayAllConnections();
                    break;
                case 6:
                    displayAllLocations();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting Smart City Route Planner. Goodbye!");
                    break;
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Smart City Route Planner ---");
        System.out.println("1. Add a new location");
        System.out.println("2. Remove a location");
        System.out.println("3. Add a road between locations");
        System.out.println("4. Remove a road");
        System.out.println("5. Display all connections");
        System.out.println("6. Display all locations");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getValidChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < min || choice > max) {
                    System.out.print("Invalid choice. Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        return choice;
    }

    private static void addLocation() {
        System.out.print("Enter the name of the new location: ");
        String location = scanner.nextLine().trim();

        if (location.isEmpty()) {
            System.out.println("Location name cannot be empty!");
            return;
        }

        if (network.addLocation(location)) {
            System.out.println("Location '" + location + "' added successfully!");
        } else {
            System.out.println("Location '" + location + "' already exists!");
        }
    }

    private static void removeLocation() {
        System.out.print("Enter the name of the location to remove: ");
        String location = scanner.nextLine().trim();

        if (location.isEmpty()) {
            System.out.println("Location name cannot be empty!");
            return;
        }

        if (network.removeLocation(location)) {
            System.out.println("Location '" + location + "' removed successfully!");
        } else {
            System.out.println("Location '" + location + "' does not exist!");
        }
    }

    private static void addRoad() {
        System.out.print("Enter the first location: ");
        String location1 = scanner.nextLine().trim();

        System.out.print("Enter the second location: ");
        String location2 = scanner.nextLine().trim();

        if (location1.isEmpty() || location2.isEmpty()) {
            System.out.println("Location names cannot be empty!");
            return;
        }

        AddRoadStatus status = network.addRoad(location1, location2);

        switch (status) {
            case SUCCESS:
                System.out.println("Road between '" + location1 + "' and '" + location2 + "' added successfully!");
                break;
            case LOCATION1_NOT_FOUND:
                System.out.println("Failed: Location '" + location1 + "' does not exist. Please add it first.");
                break;
            case LOCATION2_NOT_FOUND:
                System.out.println("Failed: Location '" + location2 + "' does not exist. Please add it first.");
                break;
            case SAME_LOCATION:
                System.out.println("Failed: Cannot connect a location to itself.");
                break;
        }
    }

    private static void removeRoad() {
        System.out.print("Enter the first location: ");
        String location1 = scanner.nextLine().trim();

        System.out.print("Enter the second location: ");
        String location2 = scanner.nextLine().trim();

        if (location1.isEmpty() || location2.isEmpty()) {
            System.out.println("Location names cannot be empty!");
            return;
        }

        if (network.removeRoad(location1, location2)) {
            System.out.println("Road between '" + location1 + "' and '" + location2 + "' removed successfully!");
        } else {
            System.out.println("Failed to remove road. Please check if both locations exist.");
        }
    }

    private static void displayAllConnections() {
        System.out.println("\n--- All Connections ---");
        network.displayAllConnections();
    }

    private static void displayAllLocations() {
        System.out.println("\n--- All Locations ---");
        network.displayAllLocations();
    }
}