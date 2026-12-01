package leetcode;

public class lc2428_max_hourglass_sum {

    public int maxSum(int[][] g) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i + 2 < g.length; i++) {
            for (int j = 0; j + 2 < g[0].length; j++) {
                int s = g[i][j] + g[i][j + 1] + g[i][j + 2]
                        + g[i + 1][j + 1]
                        + g[i + 2][j] + g[i + 2][j + 1] + g[i + 2][j + 2];
                best = Math.max(best, s);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] grid = {{6, 2, 1, 3}, {4, 2, 1, 5}, {9, 2, 8, 7}, {4, 1, 2, 9}};
        System.out.println(new lc2428_max_hourglass_sum().maxSum(grid));
    }
}