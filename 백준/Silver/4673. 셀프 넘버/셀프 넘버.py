def digit_sum(num):
    num_str = str(num)
    res = 0
    for digit in range(len(num_str)):
        res += int(num_str[digit])
    return num + res


not_self_num = []
for i in range(1, 10001):
    not_self_num.append(digit_sum(i))

for i in range(1, 10001):
    if i not in not_self_num:
        print(i)
