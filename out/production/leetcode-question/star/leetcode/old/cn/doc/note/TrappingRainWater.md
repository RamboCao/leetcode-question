## 采用备忘录方法
```
public int trap(int[] height) {
        int len = height.length;
        int[] leftMax = new int[len];
        int[] rightMax = new int[len];
        int lMax = 0;
        int rMax = 0;
        for (int i = 0; i < len; i++) {
            int max = Math.max(height[i], lMax);
            leftMax[i] = max;
            lMax = max;
        }
        for (int j = len - 1; j >= 0; j--){
            int max = Math.max(height[j], rMax);
            rightMax[j] = max;
            rMax = max;
        }
        int res = 0;
        for (int i = 0; i < len; i++) {
            res += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return res;
    }
```

## 采用双指针方法