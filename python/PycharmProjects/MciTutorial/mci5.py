myList = [1,2.3,"eren",True]
print(myList[2])
print(len(myList))

index = 0
print("**********************************")
for item in myList:
    print(index,item)
    index+=1

print("+++++++++++++++++++++++++")
for index,item in enumerate(myList):
    print(index,item)
print("**********************************")




