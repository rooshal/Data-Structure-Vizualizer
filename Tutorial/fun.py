# #koi bhi object jb bnta h toh voh anonymous hota h 
# #every object created is anonymous at first 

# class Student:
#     def show():
#         print("Show called")
# s1 = Student()
# Student.show()
# s2 = Student()
# Student.show()


class Students:
    def ini__(self):
        self.rollno = 123
        self.name = "Anil"
        
   ____________________________________
  |  def show(self):                   |
  |      print(self.rollno,self.name)  | 
  | ___________________________________|


s1 = Student()
s1.show()
s2 = Student()
s2.show()