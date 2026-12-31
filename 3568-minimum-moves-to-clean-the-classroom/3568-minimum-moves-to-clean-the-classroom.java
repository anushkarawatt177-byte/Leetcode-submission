
import java.util.*;

class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int[][] litter = new int[m][n];
        for (int[] row : litter) {
            Arrays.fill(row, -1);
        }

        int sx = 0, sy = 0, count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = classroom[i].charAt(j);

                if (c == 'S') {
                    sx = i;
                    sy = j;
                } else if (c == 'L') {
                    litter[i][j] = count++;
                }
            }
        }

        if (count == 0) return 0;

        int target = (1 << count) - 1;

        int[][][][] visited =
            new int[m][n][energy + 1][1 << count];

        for (int[][][] a : visited)
            for (int[][] b : a)
                for (int[] c : b)
                    Arrays.fill(c, -1);

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{sx, sy, energy, 0, 0});
        visited[sx][sy][energy][0] = 0;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int x = cur[0];
            int y = cur[1];
            int e = cur[2];
            int mask = cur[3];
            int steps = cur[4];

            if (mask == target) return steps;

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];

                if (nx < 0 || nx >= m ||
                    ny < 0 || ny >= n ||
                    classroom[nx].charAt(ny) == 'X') {
                    continue;
                }

                int ne = e - 1;

                if (ne < 0) continue;

                if (classroom[nx].charAt(ny) == 'R') {
                    ne = energy;
                }

                int nm = mask;

                if (litter[nx][ny] != -1) {
                    nm |= (1 << litter[nx][ny]);
                }

                if (visited[nx][ny][ne][nm] != -1) {
                    continue;
                }

                visited[nx][ny][ne][nm] = steps + 1;

                q.offer(new int[]{
                    nx, ny, ne, nm, steps + 1
                });
            }
        }

        return -1;
    }
}
