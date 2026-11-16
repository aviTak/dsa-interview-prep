import java.util.*;

class Solution {
    public static void main(String args[]) {
        int[] gas = {1,2,3,4}, cost = {2,2,4,1};

        System.out.println(canTravel(gas, cost));
    }

    public static int canTravel(int[] gas, int[] cost) {
        if (gas == null || cost == null) {
            return -1;
        }

        int M = gas.length, N = cost.length;

        if (N == 0 || M != N) {
            return -1;
        }

        int total = 0, current = 0, startIndex = 0;

        for (int i = 0; i < N; i++) {
            int net = gas[i] - cost[i];
            total+= net;
            current+= net;

            if (current < 0) {
                current = 0;
                startIndex = i + 1;
            }
        }

        return total >= 0? startIndex : -1;
    }
}
