package star.leetcode.editor.demo;

import java.util.Arrays;

public class SmallestK {

    public int[] smallestK(int[] arr, int k) {
        int len = arr.length;
        if (len < k) {
            return arr;
        }
        fast(arr, 0, len - 1);
        System.out.println(Arrays.toString(Arrays.stream(arr).toArray()));
        int[] result = new int[k];
        System.arraycopy(arr, 0, result, 0, k);
        return result;
    }

    private void fast(int[] arr, int left, int right){
        if (left >= right){
            return;
        }
        int index = fastCore(arr, left, right);
        fast(arr, left, index - 1);
        fast(arr, index + 1, right);
    }

    private int fastCore(int[] arr,int left, int right){
        int pivot = arr[left];
        int j = left;
        for (int i = left + 1; i <= right; i++) {
            if (arr[i] < pivot){
                j++;
                swap(arr, i, j);
            }
        }
        swap(arr, j, left);
        return j;
    }

    private void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        SmallestK smallestK = new SmallestK();
        int[] nums = new int[] {1,3,5,7,2,4,6,8};
        smallestK.smallestK(nums, 4);

    }
}
