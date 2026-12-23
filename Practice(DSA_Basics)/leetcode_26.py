# LeetCode #26 — Remove Duplicates from Sorted Array

nums = [1,1,2,2,3,4,4]

j=1

for i in range(1,len(nums)):
    if nums[i]!=nums[i-1]:
        print(nums[i],"!=",nums[i-1])
        nums[j]=nums[i]
        print(nums[j],"=",nums[i])
        j+=1
        print("i",i)
        print("j",j)
print(j)