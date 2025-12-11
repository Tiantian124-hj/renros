def final_message(name, age, total_sum):
    if 13 <= age <= 19:
        status = "teenager"
    else:
        status = "adult"

    print("\nHello", name + "!")
    print("You are an", status + ".")
    print("The sum of your numbers is", total_sum)
    print("Thanks for using this program!")


name = input("Enter your name: ")
age = int(input("Enter your age: "))

numbers = []
for i in range(3):
    num = int(input(f"Enter number {i + 1}: "))
    numbers.append(num)

total_sum = sum(numbers)

final_message(name, age, total_sum)
