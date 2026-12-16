
class Solution {
    public int nearestExit(char[][] maze, int[] ent) {
        int m = maze.length;
        int n = maze[0].length;
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        q1.add(ent[0]);
        q2.add(ent[1]);

        maze[ent[0]][ent[1]] = '+';
        int count = 0;

        while (!q1.isEmpty()) {
            int ns = q1.size();

            for (int i = 0; i < ns; i++) {
                int r = q1.remove();
                int c = q2.remove();

                if (r+1 < m && maze[r+1][c] == '.') {
                    if (r+1 == m-1 || c == 0 || c == n-1) return count+1;
                    maze[r+1][c] = '+';
                    q1.add(r+1);
                    q2.add(c);
                }

                if (r-1 >= 0 && maze[r-1][c] == '.') {
                    if (r-1 == 0 || c == 0 || c == n-1) return count+1;
                    maze[r-1][c] = '+';
                    q1.add(r-1);
                    q2.add(c);
                }

                if (c+1 < n && maze[r][c+1] == '.') {
                    if (c+1 == n-1 || r == 0 || r == m-1) return count+1;
                    maze[r][c+1] = '+';
                    q1.add(r);
                    q2.add(c+1);
                }

                if (c-1 >= 0 && maze[r][c-1] == '.') {
                    if (c-1 == 0 || r == 0 || r == m-1) return count+1;
                    maze[r][c-1] = '+';
                    q1.add(r);
                    q2.add(c-1);
                }
            }
            count++;
        }
        return -1;
    }
}
