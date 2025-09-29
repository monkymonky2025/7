//Warshall (alcanzabilidad booleana)

import java.util.Arrays;

public class WarshallAlcanzabilidad {
    static boolean[][] warshall(boolean[][] reach) {
        int n = reach.length;
        boolean[][] r = new boolean[n][n];
        for (int i=0;i<n;i++) r[i] = Arrays.copyOf(reach[i], n);
        for (int k=0;k<n;k++)
            for (int i=0;i<n;i++)
                for (int j=0;j<n;j++)
                    r[i][j] = r[i][j] || (r[i][k] && r[k][j]);
        return r;
    }

    public static void main(String[] args) {
        boolean[][] reach = {
            {true, true, false, false},   // desde 0 → 1
            {false, true, true, false},   // desde 1 → 2
            {true, false, true, true},    // desde 2 → 0 y 2 → 3
            {false, false, false, true}   // desde 3 (sin salidas)
        };
        boolean[][] res = warshall(reach);
        System.out.println("Matriz de alcanzabilidad:");
        for (boolean[] row : res) System.out.println(Arrays.toString(row));
    }
}
