# import numpy as np
# arr = np.array([
#     [10, 20, 30],
#     [40, 50, 60]
# ])
# np.savetxt("data.csv",arr,delimiter=",",header="a,b,c")
# a = np.loadtxt("data.csv",delimiter=",",skiprows=1)
# print(a)
# import math
# radius == float(input("Enter the radius of the circle: "))
# area = math.p1*(radius**2)
# print(f"Area of circle with radius {radius} is : {area:.2f}")


import math

# Accept the radius from the user
radius = float(input("Enter the radius of the circle: "))

# Calculate the area (π * r²)
area = math.pi * (radius ** 2)

# Print the result
print(f"The area of the circle is: {area:.2f}")
