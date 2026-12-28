class DSU {

    int[] roots;
    int[] ranks;
    BitSet[] restrictions;
    BitSet[] elements;

    public DSU(int n, int[][] res) {
        roots = new int[n];
        ranks = new int[n];
        restrictions = new BitSet[n];
        elements = new BitSet[n];

        for (int i = 0; i < n; i++) {
            roots[i] = i;
            ranks[i] = 1;
            elements[i] = new BitSet(n);
            elements[i].set(i);
            restrictions[i] = new BitSet(n);
        }

        for (int i = 0; i < res.length; i++) {
            int ii = res[i][0], j = res[i][1];

            restrictions[ii].set(j);
            restrictions[j].set(ii);
        } 
    }


    public int find(int i) {
        if (this.roots[i] != i) {
            this.roots[i] = this.find(this.roots[i]);
        }
        return this.roots[i];
    }

    public boolean join(int i, int j) {

        int ri = find(i), rj = find(j);

        if (ri == rj) return true;
        if (this.restrictions[ri].intersects(this.elements[rj])) return false;
        if (this.restrictions[rj].intersects(this.elements[ri])) return false;

        if (this.ranks[ri] < this.ranks[rj]) {
            int temp = ri;
            ri = rj;
            rj = temp;
        }

        this.roots[rj] = ri;
        this.ranks[ri] += this.ranks[rj];
        this.restrictions[ri].or(this.restrictions[rj]);
        this.elements[ri].or(this.elements[rj]);

        return true;
    }

}

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] res = new boolean[requests.length];
        DSU dsu = new DSU(n, restrictions);
        for (int i = 0; i < requests.length; i++) {
            res[i] = dsu.join(requests[i][0], requests[i][1]);
        }

        return res;
    }
}