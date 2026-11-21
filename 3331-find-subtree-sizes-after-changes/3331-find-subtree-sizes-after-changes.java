import java.util.*;

class Solution {
    private int[] newParent;
    private int[] lastSeen;

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> origTree = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            origTree.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            origTree.get(parent[i]).add(i);
        }

        newParent = new int[n];
        newParent[0] = -1;
        lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        dfsAssignParents(0, origTree, parent, s);
        List<List<Integer>> finalTree = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            finalTree.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            finalTree.get(newParent[i]).add(i);
        }
        int[] ans = new int[n];
        dfsSubtreeSize(0, finalTree, ans);
        return ans;
    }

    private void dfsAssignParents(int u, List<List<Integer>> origTree, int[] parent, String s) {
        int c = s.charAt(u) - 'a';
        if (u == 0) {
            newParent[u] = -1;
        } else if (lastSeen[c] != -1) {
            newParent[u] = lastSeen[c];
        } else {
            newParent[u] = parent[u];
        }

        int prev = lastSeen[c];
        lastSeen[c] = u;

        for (int v : origTree.get(u)) {
            dfsAssignParents(v, origTree, parent, s);
        }
        lastSeen[c] = prev;
    }

    private int dfsSubtreeSize(int u, List<List<Integer>> finalTree, int[] ans) {
        int size = 1;
        for (int v : finalTree.get(u)) {
            size += dfsSubtreeSize(v, finalTree, ans);
        }
        ans[u] = size;
        return size;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna