package SmartCityRoutePlanner;

import java.util.*;

// Enum to represent the different outcomes of adding a road
enum AddRoadStatus {
    SUCCESS,
    LOCATION1_NOT_FOUND,
    LOCATION2_NOT_FOUND,
    SAME_LOCATION
}