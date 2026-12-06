
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Step 1: Build graph
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.putIfAbsent(u, new ArrayDeque<>());
            graph.putIfAbsent(v, new ArrayDeque<>());

            graph.get(u).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : graph.keySet()) {

            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out == in + 1) {
                start = node;
                break;
            }
        }

        // Step 3: Hierholzer's Algorithm
        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int curr = st.peek();

            if (graph.get(curr).isEmpty()) {

                path.add(st.pop());

            } else {

                int next = graph.get(curr).removeLast();

                st.push(next);
            }
        }

        // Step 4: Reverse path
        Collections.reverse(path);

        // Step 5: Convert vertices into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
