package star.leetcode.editor.demo;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class KthFrequencyNodePrint {



    private int[] kthNode(int[] nums, int k){
        int[] result = new int[k];
        int len = nums.length;

        Map<Integer, Integer> map = new HashMap<>();
        for (int j : nums) {
            map.merge(j, 1, Integer::sum);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(k, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return map.get(o2) - map.get(o1);
            }
        });

        map.forEach((key, value) -> {
            pq.add(key);
        });

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }
        return result;
    }


    public static void main(String[] args) {

    }
}
