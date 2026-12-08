class Solution {
    record Pair(int index, boolean buying) {}

    public int maxProfit(int[] prices) {
        return dfs(prices, true, 0, new HashMap<>());
    }

    private int dfs(int[] prices, boolean buying, int index, Map<Pair, Integer> dp) {
        if (index >= prices.length) return 0;

        final Pair pair = new Pair(index, buying);
        if (dp.get(pair) != null) return dp.get(pair);

        final int cooldown = dfs(prices, buying, index + 1, dp);
        if (buying) {
            final int buy = dfs(prices, !buying, index + 1, dp) - prices[index];
            dp.put(pair, Math.max(cooldown, buy));
        } else {
            final int sell = dfs(prices, !buying, index + 2, dp) + prices[index];
            dp.put(pair, Math.max(cooldown, sell));
        }

        return dp.get(pair);
    }
}
