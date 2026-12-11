# def fibo(n):
#     if n <= 1:
#         return n
#     return fibo(n-1) + fibo(n-2)

# n = int(input("Enter no. "))
# fib = []
# for i in range(n):
#     fib.append(fibo(i))
# print("Fibo Series:",fib)
# even_fib = list(filter(lambda x: x%2 == 0,fib))
# print("Even Fibo:",even_fib)


try:
    a = int(input("Enter first no. "))
    b = int(input("Enter second no. "))
    op = input("Enter operator: ")

    if op == "+":
        print(a+b)
    elif op == "-":
        print(a-b)
    elif op == "*":
        print(a*b)
    elif op == "/":
        print(a/b)
    else: 
        raise TypeError("Invalid operator")
except ValueError:
    print("Enter No only")
except ZeroDivisionError:
    print("Cannot divide by zero")
except TypeError as e:
    print(e)
finally:
    print("Done")