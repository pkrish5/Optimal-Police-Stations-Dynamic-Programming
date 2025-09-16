/*
 * Name: Pranav Krishnan
 * EID: pk23377
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

/**
 * Your solution goes in this class.
 * 
 * Please do not modify the other files we have provided for you, as we will use
 * our own versions of those files when grading your project. You are
 * responsible for ensuring that your solution works with the original version
 * of all the other files we have provided for you.
 * 
 * That said, please feel free to add additional files and classes to your
 * solution, as you see fit. We will use ALL of your additional files when
 * grading your solution.
 */
public class Program3 extends AbstractProgram3 {
    
    /**
     * Determines the solution of the optimal response time for the given input TownPlan. Study the
     * project description to understand the variables which represent the input to your solution.
     *
     * @return Updated TownPlan town with the "responseTime" field set to the optimal response time
     */
    @Override
    public TownPlan findOptimalResponseTime(TownPlan town) {
        int n = town.getHouseCount();
        int k = town.getStationCount();
        ArrayList<Integer> houses = town.getHousePositions();
        
        int[][] dp = new int[n + 1][k + 1];
        
        // Initialize DP table with infinity

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= k; j++) {
                dp[i][j] = Integer.MAX_VALUE;
            }
        }
        
        dp[0][0] = 0;
        
        // Fill the DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                // Try all possible positions for the last station
                for (int split = j - 1; split < i; split++) {
                    if (dp[split][j - 1] == Integer.MAX_VALUE) continue;
                    int segmentCost = calcSplitCost(houses, split, i - 1);
                    
                    // Update dp[i][j] with the maximum of previous cost and current segment cost
                    int totalCost = Math.max(dp[split][j - 1], segmentCost);
                    dp[i][j] = Math.min(dp[i][j], totalCost);
                }
            }
        }
        
        town.setResponseTime(dp[n][k]);
        return town;
    }
    
      /**
     * Determines the solution of the set of police station positions that optimize response time for the given input TownPlan. Study the
     * project description to understand the variables which represent the input to your solution.
     *
     * @return Updated TownPlan town with the "policeStationPositions" field set to the optimal police station positions
     */
    @Override
    public TownPlan findOptimalPoliceStationPositions(TownPlan town) {
        int n = town.getHouseCount();
        int k = town.getStationCount();
        ArrayList<Integer> houses = town.getHousePositions();
        
        int[][] dp = new int[n + 1][k + 1];
        int[][] parent = new int[n + 1][k + 1];
        
        // Initialize DP matrix with infinity
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= k; j++) {
                dp[i][j] = Integer.MAX_VALUE;
                parent[i][j] = -1;
            }
        }
        
        // Base case
        dp[0][0] = 0;
        
        // Fill the DP 
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                // Try all possible positions for the j-th station
                for (int split = j - 1; split < i; split++) {
                    if (dp[split][j - 1] == Integer.MAX_VALUE) continue;
                    
                    int segmentCost = calcSplitCost(houses, split, i - 1);
                    
                    // Calculate total cost
                    int totalCost = Math.max(dp[split][j - 1], segmentCost);
                    
                    // Update if better
                    if (totalCost < dp[i][j]) {
                        dp[i][j] = totalCost;
                        parent[i][j] = split;
                    }
                }
            }
        }
        
        // Reconstruct solution
        ArrayList<Integer> stations = new ArrayList<>();
        int numHouses = n;
        int numStations = k;
        
        while (numStations > 0) {
            int split = parent[numHouses][numStations];
            
            // Calculate optimal position 
            int stationPos = calcOptimalStation(houses, split, numHouses - 1);
            stations.add(stationPos);
            
            numHouses = split;
            numStations--;
        }
        
        // Reverse to get in ascending 
        for (int i = 0; i < stations.size() / 2; i++) {
            Integer temp = stations.get(i);
            stations.set(i, stations.get(stations.size() - 1 - i));
            stations.set(stations.size() - 1 - i, temp);
        }
        
        town.setPoliceStationPositions(stations);
        return town;
    }
    
    
    private int calcSplitCost(ArrayList<Integer> houses, int start, int end) {
        if (start > end) return 0;
        
        int left = houses.get(start);
        int right = houses.get(end);
        return (right - left) / 2;
    }
    

    private int calcOptimalStation(ArrayList<Integer> houses, int start, int end) {
        if (start > end) return 0;
        
        int left = houses.get(start);
        int right = houses.get(end);
        return (left + right) / 2;
    }
}