
class Solution {

    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public int[] findRedundantDirectedConnection(int[][] edges) {

        int n = edges.length;

        int[] indegree = new int[n + 1];

        int[] first = null;
        int[] second = null;

       
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (indegree[v] == 0) {
                indegree[v] = u;
            } else {
                first = new int[]{indegree[v], v};
                second = edge;
                break;
            }
        }

        parent = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {

            if (edge == second) {
                continue;
            }

            int u = edge[0];
            int v = edge[1];

            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {

            
                if (second == null) {
                    return edge;
                }

                
                return first;
            }

            parent[pu] = pv;
        }

        
        return second;
    }
}
