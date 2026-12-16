# LeetCode 162 — Find Peak Element

nums = [1,4,3,1]

# here i used tow pointer approuch to solve this 

left=0
right=len(nums)-1

while left < right:
    mid=(left+right)//2

# we are first checking the middle value with the rightside element
# if the rightside element is greater thenwe are increminting the left value to mid+1 because the peak value is on the right side of array  
    if nums[mid] < nums[mid+1]:
        left = mid + 1 
    # if the peak is not on the right then there ais a chance that the peak element might be the mid so we consider the right as mid value
    else:
        right = mid
    # case 1: peak element might be at right 
# case 2: peak element might be at left 
# case 3: peak element might be mid value
print(left)

# Completed 