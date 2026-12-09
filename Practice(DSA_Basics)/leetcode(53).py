# LeetCode #53 — Maximum Subarray

# Easy / Medium
#  Arrays · Kadane's Algorithm
# Problem
# Given an integer array nums, find the contiguous subarray (containing at least one number) with the largest sum and return its sum.
# Examples
# nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
# Output: 6

def maxSubArray(nums):
    current_sum = nums[0]
    max_sum = nums[0]

    for num in nums[1:]:
        # Update current_sum
        current_sum=max(num,current_sum+num)
        # Update max_sum
        if current_sum>max_sum:
            max_sum=current_sum


    return max_sum

nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
print(maxSubArray(nums))

# Completed
