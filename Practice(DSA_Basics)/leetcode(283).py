# Leetcode -- 74 Move Zeros

# Example 1:

# Input: nums = [0,1,0,3,12]
# Output: [1,3,12,0,0]

# Example 2:

# Input: nums = [0]
# Output: [0]

'''Problem statement

Given an integer array nums, move all zeroes to the end while maintaining the relative order of non-zero elements.

'''
class Solution:
    def moveZeroes(self, nums):
        left = 0

        for right in range(len(nums)):
            if nums[right]!=0:
                nums[left], nums[right] = nums[right],nums[left]
                left += 1
        return nums
nums=[0,0,5,0,8]
sol=Solution()
print(sol.moveZeroes(nums))
