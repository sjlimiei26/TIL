count = int(input())
numbers = input()

result = 0


if count == 1: 
    result = int(numbers)
    result *= result
else:
    arrNumbers = numbers.split(" ")
    minN, maxN = 0, 0

    for strN in arrNumbers:
        dNum = int(strN)

        if (minN == 0): minN = dNum
        if (maxN == 0): maxN = dNum

        minN = min(minN, dNum)
        maxN = max(maxN, dNum)

    result = minN * maxN


print(result)
