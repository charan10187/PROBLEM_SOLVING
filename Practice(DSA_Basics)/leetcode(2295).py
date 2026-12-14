
# LeetCode 2295 — Replace Elements in an Array

# nums = [1, 2, 4, 6]
# operations = [[1, 3], [4, 7], [6, 1]]
# Output:[3,2,7,1]


nums = [1, 2, 4, 6]
operations = [[1, 3], [4, 7], [6, 1]]
positions={}

for i in range(len(nums)):
    positions[nums[i]]=i

for key,value in operations:
    if key in positions:
        idx=positions[key]
        nums[idx]=value
        positions[value] = idx
        del positions[key]
print(nums)



    
    














