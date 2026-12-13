
class Solution {

    int[] parent;
    int[] rank;

    // Find the parent of a node
    int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Connect two nodes
    void union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if(px == py) {
            return;
        }

        if(rank[px] < rank[py]) {
            parent[px] = py;
        }
        else if(rank[px] > rank[py]) {
            parent[py] = px;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {

        parent = new int[n];
        rank = new int[n];

        // Initially, every node is its own parent
        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect the nodes using edges
        for(int i = 0; i < edges.length; i++) {
            union(edges[i][0], edges[i][1]);
        }

        // Check whether source and destination belong to same group
        return find(source) == find(destination);
    }
}
