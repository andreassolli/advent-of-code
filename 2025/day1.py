import math

def main():
    # Standard
    with open("2025/inputs/Day.txt") as file:
        lines = file.read().splitlines()

    position = 50
    timesAtZero = 0
    timesPastZero = 0
    oldPosition = position

    for line in lines:
        oldPosition = position
        distance = int(line[1:])

        if line[0] == 'L':
            position -= distance
            if position <= 0:
                timesPastZero += -position // 100
                if oldPosition > 0:
                    timesPastZero += 1
        else:
            position += int(line[1:])
            timesPastZero += position // 100

        position %= 100

        if position == 0:
            timesAtZero += 1


    part1 = timesAtZero
    part2 = timesPastZero

    print(part1)
    print(part2)


if __name__ == "__main__":
    main()
