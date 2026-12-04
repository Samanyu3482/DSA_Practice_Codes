import java.util.*;

public class MaxTree {
    private static int[] tree;
    private static void init(int n) {
        tree = new int[4 * n];
    }
    private static int buildTree(int[] arr, int sIdx, int start, int end) {
        if(start == end) {
            tree[sIdx] = arr[start];
            return tree[sIdx];
        }
        int mid = (end - start) / 2 + start;

        int left = buildTree(arr, 2 * sIdx + 1, start, mid);
        int right = buildTree(arr, 2 * sIdx + 2, mid + 1, end);
        tree[sIdx] = Math.max(left, right);
        return tree[sIdx];
    }
    private static int searchMax(int idx, int si, int sj, int qi, int qj) {
        if(qj < si || qi > sj) {
            return Integer.MIN_VALUE;
        } else if(si >= qi && sj <= qj) {
            return tree[idx];
        } else {
            int mid = (si + sj) / 2;
            int left = searchMax(2 * idx + 1, si, mid, qi, qj);
            int right = searchMax(2 * idx + 2, mid + 1, sj, qi, qj);
            return Math.max(left, right);
        }
    }
    private static void updateUtil(int i, int si, int sj, int idx, int val) {
        if(idx < si || idx > sj) {
            return;
        }
        if(si == sj) {
            tree[i] = val;
            return;
        }
       
        int mid = (si + sj) / 2;
        updateUtil(2 * i + 1, si, mid, idx, val);
        updateUtil(2 * i + 2, mid + 1, sj, idx, val);

        tree[i] = Math.max(tree[2 * i + 1], tree[2 * i + 2]);
        return;
    }
    private static void update(int[] arr, int idx, int val) {
        arr[idx] = val;
        int n = arr.length;
        updateUtil(0, 0, n - 1, idx, val);
    }
    public static void main(String[] args) {
        int[] arr = {6, 8, -1, 2, 17, 1, 3, 2, 4};
        int n = arr.length;
        init(n);
        buildTree(arr, 0, 0, n - 1);
        System.out.println(searchMax(0, 0, n - 1, 0, 3));
        update(arr, 2, 20);
        System.out.println(searchMax(0, 0, n - 1, 0, 3));
    }
}