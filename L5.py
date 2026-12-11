# name = {
#     "Name" : "rooshal",
#     "age" : 20,
#     "course" : "btech"
# }
# for i,j in name.items(): 
#     print(i,j)

# def add(a,b):
#     return(a+b)
# c = add(2,3)
# print(c)


# def factorial(n):
#     return(n*n-1)
# c = factorial(5)
# print(c)

# def SI(p,r,t) :
#     return(p*r*t/100)
# c = SI(5,10,15)
# print(c)

# def Area(a,b):
#     return(1/2*a*b)
# c = Area(2,3)
# print(c)

# def Celsius(celsius):
#     fahrenheit = (celsius*9/5)+32
#     return fahrenheit


sq = lambda n: n*n
print(sq(3))

numbers = [1,2,3,4,5]
result = list(map(lambda x: x*2, numbers))
print(result)

numbers = [1,2,3,4,5,6]
result = list(filter(lambda x: x%2==0,numbers))
print(result)

# students = [
#     ("Aman",85)
#     ("Riya",92)
#     ("Rahul", 78)
# ]
# result = sorted(students, key=lambda x: x[1])
# print(result)

# try: 
#     a = 10/0
# except ZeroDivisionError:
#     print("Cannot divide by zero")

# def reverse(n, rev=0):
#     if n == 0:
#         return rev
#     return reverse(n//10, rev*10+n%10)
# n = int(input("Enter: "))
# if n == reverse(n):
#     print("Palindrome")
# else:
#     print("Not Palindrome")


#LECTURE 6 
# try:
#     a = int(input("Enter number: "))
#     b = int(input("Enter another number: "))
#     print(a/b)

# except ValueError:
#     print("Please enter valid numbers.")

# except ZeroDivisionError:
#     print("Cannot divide by zero.")

# except TypeError:
#     print("Invalid data type.")


# try: 
#     num = int(input("Enter number:"))
# except ValueError:
#     print("Invalid input")
# else:
#     print("You entered:",num)
# finally:
#     print("Program execution completed.")


age = -7

if age<0:
    raise ValueError("Age cannot be neg")  #RAISE KA MTLB KHUDSE MANUALLY EXCEPTION CREATE KRNA 


