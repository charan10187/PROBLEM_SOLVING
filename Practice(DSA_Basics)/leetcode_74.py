# Leetcode 74 -- Search a 2D Matrix

# Problem

# matrix = [
#     [1,  3,  5,  7],
#     [10, 11, 16, 20],
#     [23, 30, 34, 60]
# ]

# target = 3

# Output : True

matrix = [[1, 3, 5, 7], [10, 11, 16, 20], [23, 30, 34, 60]]
target = 3


# for i in range (len(matrix)):
# for j in range(len(matrix[0])):
# if target==matrix[i][j]:
# print("True")


row = len(matrix)
cols = len(matrix[0])

left = 0
right = row * cols - 1

while left <= right:
    mid = (left + right) // 2

    row = mid // cols
    col = mid % cols

    value = matrix[row][col]
    if value == target:
        print("True")
        break
    elif value < target:
        left = mid + 1
    else:
        right = mid - 1
print("False")
