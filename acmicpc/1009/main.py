import sys
input = sys.stdin.readline

count = int(input())

for _ in range(count):
    a, b = map(int, input().split())

    base = a % 10
    exp = 4 if b % 4 == 0 else b % 4

    result = (base ** exp) % 10

    if result == 0:
        result = 10

    print(result)
