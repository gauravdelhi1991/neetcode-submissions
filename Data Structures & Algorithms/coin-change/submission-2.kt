class Solution {
    fun coinChange(coins: IntArray, amount: Int): Int {
        coins.sort()
        return dfs(coins, amount, mutableMapOf())
    }

    private fun dfs(coins: IntArray, amount: Int, dp: MutableMap<Int, Int>): Int {
        if (amount < 0) return -1
        if (amount == 0) return 0

        dp[amount]?.let { return it }

        var min = Int.MAX_VALUE

        for (coin in coins) {
            val res = dfs(coins, amount - coin, dp)

            if (res != -1) {
                min = Math.min(min, 1 + res)
            }
        }

        dp[amount] = if (min == Int.MAX_VALUE) -1 else min

        return dp[amount] ?: -1
    }
}
