
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: add item dependency
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: add group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort of items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 6: Store sorted items according to groups
        List<Integer>[] groups = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groups[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groups[group[item]].add(item);
        }

        // Step 7: Combine groups in topological order
        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groups[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int neighbour : graph[node]) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.offer(neighbour);
                }
            }
        }

        return result;
    }
}
