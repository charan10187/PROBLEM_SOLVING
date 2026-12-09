# class Solution:
    # def minimumBuckets(self, hamsters: str):
        
hamsters=list("H.H")
for i in range(len(hamsters)):
    if i>0 and hamsters[i-1]=='.':
        if i+1<len(hamsters) and hamsters[i+1]=='.':

    if hamsters[i]=="H":
        if i+1<len(hamsters) and hamsters[i+1]=='.':
            hamsters[i+1]='B'
        elif i>0 and hamsters[i-1]=='B' :
            print("fed")


print(hamsters)

        