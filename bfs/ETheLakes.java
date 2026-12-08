// codeforces - 1829E

// mistake - used recursive dfs
// correction - changed it to bfs (itrative dfs also works)

package bfs;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ETheLakes {

    private static class Cell {
        int row;
        int col;

        Cell(int row, int col){
            this.row = row;
            this.col = col;
        }
    }

    private static int[] dr = {1, -1, 0, 0};
    private static int[] dc = {0, 0, 1, -1};

    private static int bfs(int[][] grid, boolean[][] vis, int row, int col){

        Queue<Cell> q = new LinkedList<>();
        q.offer(new Cell(row, col));

        int volume = 0;

        while (! q.isEmpty()) {
            
            Cell cell = q.poll();
            volume += grid[cell.row][cell.col];

            for (int i=0; i<4; i++){

                int r = cell.row + dr[i];
                int c = cell.col + dc[i];

                if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) continue;

                if (! vis[r][c] && grid[r][c] > 0){
                    vis[r][c] = true;
                    q.offer(new Cell(r, c));
                }
            }
        }

        return volume;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] grid = new int[n][m];

            for (int r=0; r<n; r++){
                for (int c=0; c<m; c++) grid[r][c] = sc.nextInt();
            }

            boolean[][] vis = new boolean[n][m];
            int maxVolume = 0;

            for (int r=0; r<n; r++){

                for (int c=0; c<m; c++){

                    if (! vis[r][c] && grid[r][c] > 0){
                        vis[r][c] = true;
                        maxVolume = Math.max(maxVolume, bfs(grid, vis, r, c));
                    }
                }
            }
        
            System.out.println(maxVolume);
        }

        sc.close();
    }

}