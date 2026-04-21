# OOP-Project
Abstract class Student(implements Result Calc)
    #id,name,program,transcript
    __number_of_Student_ //Static
    +Student()
    +setter
    +getter
    +calculateTotal(),calculatePercentage() // double
    +calculateGrade() // String
    +display()
    abstract calculateGPA()//double


student <--transcript <--resultEntry <-- course <-- courseInstructor