class Solution {
    public int amountOfTime(TreeNode root, int start) {
        boolean[] seen = new boolean[100001];
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode t = q.poll();
            map.putIfAbsent(t.val, new ArrayList<>());

            if (t.left != null) {
                map.get(t.val).add(t.left.val);
                map.putIfAbsent(t.left.val, new ArrayList<>());
                map.get(t.left.val).add(t.val);
                q.offer(t.left);
            }

            if (t.right != null) {
                map.get(t.val).add(t.right.val);
                map.putIfAbsent(t.right.val, new ArrayList<>());
                map.get(t.right.val).add(t.val);
                q.offer(t.right);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        seen[start] = true;
        int time = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            time++;

            for (int i = 0; i < size; i++) {
                int top = queue.poll();

                for (int x : map.get(top)) {
                    if (!seen[x]) {
                        seen[x] = true;
                        queue.offer(x);
                    }
                }
            }
        }

        return time;
    }
}