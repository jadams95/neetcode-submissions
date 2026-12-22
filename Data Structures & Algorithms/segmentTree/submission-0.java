class SegmentTree {

    private final int[] tree;
    private final int n;

    public SegmentTree(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("nums must not be empty");
        }
        this.n = nums.length;
        this.tree = new int[4 * n];
        build(nums, 1, 0, n - 1);
    }

    public void update(int index, int val) {
        update(1, 0, n - 1, index, val);
    }

    public int query(int ql, int qr) {
        return query(1, 0, n - 1, ql, qr);
    }

    private int merge(int a, int b) {
        return a + b;
    }

    private void build(int[] nums, int node, int left, int right) {
        if (left == right) {
            tree[node] = nums[left];
            return;
        }
        int mid = left + (right - left) / 2;
        build(nums, 2 * node, left, mid);
        build(nums, 2 * node + 1, mid + 1, right);
        tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
    }

    private void update(int node, int left, int right, int index, int val) {
        if (left == right) {
            tree[node] = val;
            return;
        }
        int mid = left + (right - left) / 2;
        if (index <= mid) {
            update(2 * node, left, mid, index, val);
        } else {
            update(2 * node + 1, mid + 1, right, index, val);
        }
        tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
    }

    private int query(int node, int left, int right, int ql, int qr) {
        // No overlap
        if (qr < left || right < ql) {
            return 0; // Identity element for sum
        }
        // Full overlap
        if (ql <= left && right <= qr) {
            return tree[node];
        }
        // Partial overlap
        int mid = left + (right - left) / 2;
        int leftResult = query(2 * node, left, mid, ql, qr);
        int rightResult = query(2 * node + 1, mid + 1, right, ql, qr);
        return merge(leftResult, rightResult);
    }
}
