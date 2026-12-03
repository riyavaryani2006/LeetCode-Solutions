class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        int[] itemGroup = new int[n];
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                itemGroup[i] = nextGroupId++;
            } else {
                itemGroup[i] = group[i];
            }
        }

        int totalGroups = nextGroupId;

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int gi = itemGroup[i];
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemInDegree[i]++;

                int gPrev = itemGroup[prev];
                if (gPrev != gi) {
                    groupGraph.get(gPrev).add(gi);
                    groupInDegree[gi]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree, n);
        if (itemOrder.size() < n) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, totalGroups);
        if (groupOrder.size() < totalGroups) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupItems = new HashMap<>();
        for (int item : itemOrder) {
            groupItems.computeIfAbsent(itemGroup[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = groupItems.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int nodeCount) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodeCount; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna