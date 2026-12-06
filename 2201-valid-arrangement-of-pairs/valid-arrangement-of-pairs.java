// import java.util.*;

// class Solution {
//     public int[][] validArrangement(int[][] pairs) {
//         Map<Integer, Deque<Integer>> adj = new HashMap<>();
//         Map<Integer, Integer> balance = new HashMap<>();

//         for (int[] edge : pairs) {
//             adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
//             balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
//             balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
//         }

//         int start = pairs[0][0];
//         for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
//             if (entry.getValue() == 1) {
//                 start = entry.getKey();
//                 break;
//             }
//         }

//         int[][] result = new int[pairs.length][2];
//         int write_idx = pairs.length - 1;
//         Deque<Integer> st = new ArrayDeque<>();
//         st.push(start);

//         int prev_node = -1;
//         boolean has_prev = false;

//         while (!st.isEmpty()) {
//             int curr = st.peek();
//             Deque<Integer> neighbors = adj.get(curr);
//             if (neighbors != null && !neighbors.isEmpty()) {
//                 int next = neighbors.pop();
//                 st.push(next);
//             } else {
//                 st.pop();
//                 if (has_prev) {
//                     result[write_idx--] = new int[]{curr, prev_node};
//                 }
//                 prev_node = curr;
//                 has_prev = true;
//             }
//         }

//         return result;
//     }
// }

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
        Map<Integer, Integer> inOutDegree = new HashMap<>();
        
        // Build graph and count in/out degrees
        for (int[] pair : pairs) {
            adjacencyList.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            inOutDegree.merge(pair[0], 1, Integer::sum);  // out-degree
            inOutDegree.merge(pair[1], -1, Integer::sum);  // in-degree
        }
        
        // Find starting node
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : inOutDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }
        
        List<Integer> path = new ArrayList<>();
        Deque<Integer> nodeStack = new ArrayDeque<>();
        nodeStack.push(startNode);
        
        while (!nodeStack.isEmpty()) {
            List<Integer> neighbors = adjacencyList.getOrDefault(nodeStack.peek(), new ArrayList<>());
            if (neighbors.isEmpty()) {
                path.add(nodeStack.pop());
            } else {
                int nextNode = neighbors.get(neighbors.size() - 1);
                nodeStack.push(nextNode);
                neighbors.remove(neighbors.size() - 1);
            }
        }
        
        int pathSize = path.size();
        int[][] arrangement = new int[pathSize - 1][2];
        
        for (int i = pathSize - 1; i > 0; --i) {
            arrangement[pathSize - 1 - i] = new int[]{path.get(i), path.get(i-1)};
        }
        
        return arrangement;
    }
}