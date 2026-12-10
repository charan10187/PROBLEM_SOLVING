# LeetCode 1283 — Find the Smallest Divisor Given a Threshold
# Today's problem introduces an important algorithm: Binary Search on Answer.
# 1. Understand the problem
# You are given:
# - nums: a list of positive integers.
# - threshold: a maximum allowed sum.
# You must find the smallest positive divisor such that the sum of the rounded-up divisions of every number is less than or equal to the threshold.

# For example:
nums = [1, 2, 5, 9] 
threshold = 6

left=1
right=max(nums)

while left<=right:
    total=0
    mid=(left+right)//2

    for num in nums:
        current=(num+mid-1)//mid
        total=total+current

    if total<= threshold:
        right=mid-1
    else:
        left=mid+1
        
print(left)
