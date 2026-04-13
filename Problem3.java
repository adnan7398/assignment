import java.util.ArrayList;
import java.util.List;

public class Problem3 {

    // Approach:
    // This problem can be modeled as finding all connected components within a grid, often solved
    // using Depth First Search (DFS). We iterate across the 2D matrix looking for the presence 
    // of a tree ('T'). When one is found, it signifies a new orchard.
    // 
    // We launch a recursive DFS from this initial tree spot. During the DFS, the current cell 
    // is mutated to 'O' to mark it as visited, preventing infinite loops or counting a tree twice. 
    // The DFS explores all 8 directions (vertical, horizontal, diagonal) from the current space.
    // We keep an accumulating counter of visited nodes to find the total size of each component/orchard.
    // Finally, sizes are recorded and output together.

    public static void main(String[] args) {
        // Example input matrix provided in the problem description
        char[][] matrix = {
            {'O','T','O','O'},
            {'O','T','O','T'},
            {'T','T','O','T'},
            {'O','T','O','T'}
        };

        List<Integer> orchardSizes = getOrchardSizes(matrix);
        
        System.out.println("Output: " + formatOutput(orchardSizes));
    }

    public static List<Integer> getOrchardSizes(char[][] matrix) {
        List<Integer> sizes = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return sizes;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // Direction vectors mapping the 8 surrounding neighbor cells
        int[] dRow = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dCol = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 'T') {
                    // Start DFS to establish the size of an unvisited component
                    int size = dfs(matrix, i, j, rows, cols, dRow, dCol);
                    sizes.add(size);
                }
            }
        }
        return sizes;
    }

    private static int dfs(char[][] matrix, int row, int col, int rows, int cols, int[] dRow, int[] dCol) {
        // Flip the cell immediately to mark it visited
        matrix[row][col] = 'O';
        int size = 1;

        for (int i = 0; i < 8; i++) {
            int newRow = row + dRow[i];
            int newCol = col + dCol[i];

            if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && matrix[newRow][newCol] == 'T') {
                size += dfs(matrix, newRow, newCol, rows, cols, dRow, dCol);
            }
        }
        return size;
    }

    private static String formatOutput(List<Integer> sizes) {
        if (sizes.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sizes.size(); i++) {
            sb.append(sizes.get(i));
            if (i < sizes.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
