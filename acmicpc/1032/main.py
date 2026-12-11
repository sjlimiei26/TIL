count = int(input())

result = ''
for _ in range(count):
    newInput = input()

    if len(result) == 0:
        result = newInput
    else:
        result = ''.join([ '?' if result[i] != newInput[i] else result[i] for i in range(len(result)) ])

print(result)
