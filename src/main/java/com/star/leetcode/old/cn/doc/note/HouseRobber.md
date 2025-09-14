dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i])
但是需要注意的是初始化

dp[0] = nums[0]
dp[1] = Math.max(nums[0], nums[1])

dp[1] 的初始化需要注意