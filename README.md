# mvp
oop mvp
This is a simple Java console application that demonstrates Object-Oriented Programming concepts.
OOP Concepts Used

### 1. Classes and Objects
Classes:
- Person
- Student
- Teacher
- School

Objects:
- Student student = new Student(...)
- Teacher teacher = new Teacher(...)

### 2. Encapsulation
Implemented in Person.java:
- private variables
- getters and setters

### 3. Inheritance
- Student extends Person
- Teacher extends Person

### 4. Polymorphism

#### Method Overriding
- displayRole() in Student and Teacher

#### Method Overloading
- addPerson(Student student)
- addPerson(Teacher teacher)

#### Superclass References
- ArrayList<Person>
- for(Person person : people)