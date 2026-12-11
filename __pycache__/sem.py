# sem_net = {
#     "dog" : {"is_a" : "animal", "has" : "tail", "can":"back"},
#     "cat" : {"is_a":"animal","has":"tail","can":"meow"}
# }
# print("Display my semantic network")
# for object, rel in sem_net.items():
#     for rel, value in rel.items():
#         print(object, "----",rel,"----",value)


# age = int(input("Enter your age:"))
# if age>= 18:
#     print("Eligible to Vote")
# if age >= 18:
#     print("Eligible for Driving")
# if age >= 18:
#     print("Eligible for Employment")

print("===CAR FAULT DIAGNOSE EXPERT SYSTEM===")
bat = input("is battery working properly(yes/no)")
fuel = input("is fuel available(yes/no)")
eng = input("is engine overheating(yes/no)")
sound = input("is there an unsual noise(yes/no)")
start = input("is the car start(yes/no)")

print(===DIAGNOSE RESULT===)
#rule 1 
if bat=="no":
    print("problem:battery is weak or dead")
    print("solution: change or charge")

#rule 2 
elif fuel=="no":
    print("problem: fuel is empty")
    print("solution: Refill the fuel")

#rule 3
elif eng=="no":
    print("problem: engine overheat")
    print("solution: check coolent and radiation")

elif sound=="no":
    print("Problem: engine noise")
    print("Solution: Check the engine")

elif 