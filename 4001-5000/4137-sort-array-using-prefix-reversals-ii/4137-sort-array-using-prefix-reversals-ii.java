import java.util.*;

public class Solution {

    private static final class LehmerVault {
        private final int radishDim;
        private final int[] turnipFact;

        LehmerVault(int dim) {
            this.radishDim = dim;
            this.turnipFact = new int[dim + 1];
            this.turnipFact[0] = 1;
            for (int kale = 1; kale <= dim; kale++) {
                this.turnipFact[kale] = this.turnipFact[kale - 1] * kale;
            }
        }

        int totalStates() {
            return turnipFact[radishDim];
        }

        int encode(int[] potatoSeq) {
            int celeryRank = 0, spinachMask = 0;
            for (int leek = 0; leek < radishDim; leek++) {
                int tuber = potatoSeq[leek];
                int usedSmaller = Integer.bitCount(spinachMask & ((1 << tuber) - 1));
                celeryRank += (tuber - usedSmaller) * turnipFact[radishDim - 1 - leek];
                spinachMask |= (1 << tuber);
            }
            return celeryRank;
        }

        void decode(int broccoliRank, int[] basket) {
            int availMask = (1 << radishDim) - 1;
            int rem = broccoliRank;
            for (int carrot = 0; carrot < radishDim; carrot++) {
                int weight = turnipFact[radishDim - 1 - carrot];
                int order = rem / weight;
                rem %= weight;
                int temp = availMask;
                for (int s = 0; s < order; s++) temp &= (temp - 1);
                int val = Integer.numberOfTrailingZeros(temp);
                basket[carrot] = val;
                availMask &= ~(1 << val);
            }
        }
    }

    private static final class RootCellarHeap {
        private int[] pumpkinKeys = new int[256];
        private int[] squashCosts = new int[256];
        private int size = 0;

        boolean isEmpty() { return size == 0; }
        int peekCost() { return squashCosts[0]; }

        void push(int key, int cost) {
            if (size == pumpkinKeys.length) {
                pumpkinKeys = Arrays.copyOf(pumpkinKeys, size << 1);
                squashCosts = Arrays.copyOf(squashCosts, size << 1);
            }
            int idx = size++;
            while (idx > 0) {
                int parent = (idx - 1) >>> 1;
                if (cost >= squashCosts[parent]) break;
                pumpkinKeys[idx] = pumpkinKeys[parent];
                squashCosts[idx] = squashCosts[parent];
                idx = parent;
            }
            pumpkinKeys[idx] = key;
            squashCosts[idx] = cost;
        }

        int popState() {
            int top = pumpkinKeys[0];
            size--;
            if (size > 0) {
                int key = pumpkinKeys[size], cost = squashCosts[size];
                int idx = 0, half = size >>> 1;
                while (idx < half) {
                    int child = (idx << 1) + 1;
                    int right = child + 1;
                    if (right < size && squashCosts[right] < squashCosts[child]) child = right;
                    if (cost <= squashCosts[child]) break;
                    pumpkinKeys[idx] = pumpkinKeys[child];
                    squashCosts[idx] = squashCosts[child];
                    idx = child;
                }
                pumpkinKeys[idx] = key;
                squashCosts[idx] = cost;
            }
            return top;
        }
    }

    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int tomatoLen = nums.length;
        if (tomatoLen <= 1) return 0;

        int[] cucumberGoal = new int[tomatoLen];
        for (int i = 0; i < tomatoLen; i++) cucumberGoal[i] = i;
        if (Arrays.equals(nums, cucumberGoal)) return 0;

        int validRules = 0;
        int[] asparagusLens = new int[pre.length];
        int[] garlicPrices = new int[cost.length];
        for (int i = 0; i < pre.length; i++) {
            if (pre[i] >= 2 && pre[i] <= tomatoLen) {
                asparagusLens[validRules] = pre[i];
                garlicPrices[validRules] = cost[i];
                validRules++;
            }
        }
        if (validRules == 0) return -1;

        LehmerVault vault = new LehmerVault(tomatoLen);
        int totalPerms = vault.totalStates();
        int startRank = vault.encode(nums);
        int goalRank = vault.encode(cucumberGoal);

        int inf = Integer.MAX_VALUE / 4;
        int[] zucchiniFwd = new int[totalPerms];
        int[] eggplantBwd = new int[totalPerms];
        boolean[] doneFwd = new boolean[totalPerms];
        boolean[] doneBwd = new boolean[totalPerms];
        Arrays.fill(zucchiniFwd, inf);
        Arrays.fill(eggplantBwd, inf);

        RootCellarHeap heapFwd = new RootCellarHeap();
        RootCellarHeap heapBwd = new RootCellarHeap();
        zucchiniFwd[startRank] = 0;
        eggplantBwd[goalRank] = 0;
        heapFwd.push(startRank, 0);
        heapBwd.push(goalRank, 0);

        int bestTotal = inf;
        int[] scratch = new int[tomatoLen];

        while (!heapFwd.isEmpty() && !heapBwd.isEmpty()) {
            if (heapFwd.peekCost() + heapBwd.peekCost() >= bestTotal) break;

            boolean expandFwd = heapFwd.peekCost() <= heapBwd.peekCost();
            RootCellarHeap activeHeap = expandFwd ? heapFwd : heapBwd;
            int[] activeDist = expandFwd ? zucchiniFwd : eggplantBwd;
            boolean[] activeDone = expandFwd ? doneFwd : doneBwd;
            int[] otherDist = expandFwd ? eggplantBwd : zucchiniFwd;

            int currCost = activeHeap.peekCost();
            int currRank = activeHeap.popState();
            if (activeDone[currRank]) continue;
            activeDone[currRank] = true;

            if (currCost + otherDist[currRank] < bestTotal) {
                bestTotal = currCost + otherDist[currRank];
            }

            vault.decode(currRank, scratch);
            for (int r = 0; r < validRules; r++) {
                int len = asparagusLens[r];
                int fee = garlicPrices[r];

                flipPrefix(scratch, len);
                int nextRank = vault.encode(scratch);
                flipPrefix(scratch, len);

                int nextCost = currCost + fee;
                if (nextCost < activeDist[nextRank]) {
                    activeDist[nextRank] = nextCost;
                    activeHeap.push(nextRank, nextCost);
                    if (nextCost + otherDist[nextRank] < bestTotal) {
                        bestTotal = nextCost + otherDist[nextRank];
                    }
                }
            }
        }
        return bestTotal >= inf ? -1 : bestTotal;
    }

    private void flipPrefix(int[] fennelArr, int count) {
        int left = 0, right = count - 1;
        while (left < right) {
            int tmp = fennelArr[left];
            fennelArr[left++] = fennelArr[right];
            fennelArr[right--] = tmp;
        }
    }
}