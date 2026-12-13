// Longest Cycle in Special Graph

import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitedTime = new int[n];
        int[] ownerWalk = new int[n];
        int maxCycle = -1;
        int walkId = 0;

        for (int i = 0; i < n; i++) {
            if (visitedTime[i] != 0) continue;

            walkId++;
            int curr = i;
            int step = 0;

            while (curr != -1) {
                if (visitedTime[curr] != 0) {
                    // Cycle exists only if we hit a node from the current walk
                    if (ownerWalk[curr] == walkId) {
                        int cycleLen = step - visitedTime[curr];
                        if (cycleLen > maxCycle) {
                            maxCycle = cycleLen;
                        }
                    }
                    break;
                }

                visitedTime[curr] = step;
                ownerWalk[curr] = walkId;
                step++;

                ArrayList<Integer> neighbors = adj.get(curr);
                curr = neighbors.isEmpty() ? -1 : neighbors.get(0);
            }
        }

        return maxCycle;
    }
}
