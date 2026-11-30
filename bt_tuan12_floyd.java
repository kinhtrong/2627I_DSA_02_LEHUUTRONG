import java.util.*;

public class bt_tuan12_floyd {
    static final long INF = Long.MAX_VALUE / 4;
    static int n;
    static long[][] d;
    static int[][] nxt;

    static void floyd() {
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                if (d[i][k] == INF) continue;          // chưa tới được k
                for (int j = 1; j <= n; j++) {
                    if (d[k][j] == INF) continue;
                    if (d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        nxt[i][j] = nxt[i][k];        
                    }
                }
            }
        }
    }

    static List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (nxt[u][v] == -1) return path;              // không có đường đi
        while (u != v) {
            path.add(u);
            u = nxt[u][v];
        }
        path.add(v);
        return path;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();

        d = new long[n + 1][n + 1];
        nxt = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                d[i][j] = (i == j) ? 0 : INF;
                nxt[i][j] = (i == j) ? i : -1;
            }
        }

        for (int e = 0; e < m; e++) {
            int u = sc.nextInt(), v = sc.nextInt();
            long w = sc.nextLong();
            if (w < d[u][v]) {                         // xử lý cạnh song song
                d[u][v] = w;
                nxt[u][v] = v;
            }
            // đồ thị vô hướng: thêm
            // if (w < d[v][u]) { d[v][u] = w; nxt[v][u] = u; }
        }

        floyd();

        int s = sc.nextInt(), t = sc.nextInt();
        List<Integer> p = getPath(s, t);
        if (p.isEmpty()) {
            System.out.println("Khong co duong di");
        } else {
            System.out.println("Do dai: " + d[s][t]);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < p.size(); i++) {
                sb.append(p.get(i));
                if (i + 1 < p.size()) sb.append(" -> ");
            }
            System.out.println("Duong di: " + sb);
        }
    }
}