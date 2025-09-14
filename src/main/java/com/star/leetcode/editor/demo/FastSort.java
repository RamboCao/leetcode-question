package star.leetcode.editor.demo;

public class FastSort {

    private int[] fast(int[] nums){

        fastCore(nums, 0, nums.length - 1);
        return nums;
    }

    private void fastCore(int[] nums, int left, int right){
        if(left >= right){
            return;
        }
        int index = partition(nums, left, right);
        fastCore(nums, left, index - 1);
        fastCore(nums, index + 1, right);
    }

    private int partition(int[] nums, int left, int right){
        int pivot = nums[left];
        int j = left;
        for(int i = left + 1; i < right; i++){
            if(nums[i] < pivot){
                j += 1;
                swap(nums, i, j);
            }
        }
        swap(nums, j, left);
        return j;
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


    public static void main(String[] args) {

    }

}
