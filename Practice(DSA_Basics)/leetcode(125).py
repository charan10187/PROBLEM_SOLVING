# LeetCode #125 — Valid Palindrome
# Easy
#  Two Pointers · Strings

# Problem: Given a string, determine whether it is a palindrome after:
# - Converting uppercase letters to lowercase.
# - Removing all non-alphanumeric characters.
# A palindrome reads the same forward and backward.
# Examples

# Input: "A man, a plan, a canal: Panama"
# Output: True

# Input: "race a car"
# Output: False

# Input: " "
# Output: True

import re
def isPalindrome(s) -> bool:
    rev = ""
    cleared_s= re.sub(r'[^a-zA-Z0-9]', '', s)
    upper_s = cleared_s.upper()
    for ch in upper_s:
        rev = ch + rev
    if rev == upper_s:
        print(rev)
        return True
    else:
        return False
s="0rac a car0"
print(isPalindrome(s))

# Completed 