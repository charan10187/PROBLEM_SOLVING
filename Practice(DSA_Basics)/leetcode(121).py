# LeetCode #121 — Best Time to Buy and Sell Stock
# Easy problem
# Arrays · Greedy Algorithm
 
# You are given an array prices where prices[i] represents the stock price on day i Choose one day to buy a stock and a different future day to sell it.
# Return the maximum profit you can achieve. If no profit is possible, return 0.

# Example 1:
# Input:
# prices = [7, 1, 5, 3, 6, 4]
# Output: 5
# Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
# Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.

# Example 2:
# Input:
# prices = [7, 6, 4, 3, 1]
# Output: 0
# Explanation: In this case, no transactions are done and the max profit = 0.
 
# Constraints:
# 1 <= prices.length <= 105
# 0 <= prices[i] <= 104


prices=[7,6,5,3,6,4,1]
min_price=prices[0]
profit=0

for i in range(len(prices)):
    current_profit = prices[i]-min_price
    if current_profit>profit:
        profit=current_profit
    if prices[i]<min_price:
        min_price=prices[i]
print(profit)

# Completed 





