[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/3rYzreyW)
# Assignment-004
The objective of this assignment is to enhance your understanding and application of conditional statements. Through this task, you will gain hands-on experience with conditional logic and effectively work with classes and objects in programming.

**Requirements:**

**1. Analyzing Assignment**

Before you begin your implementation, please carefully review the structure of the classes provided in the starter code.

•	Start by analyzing the functionality of the ReadUserInfo.java file to understand its role.

•	Next, review the StudentGrade.java file, focusing on the methods that require implementation.

•	Then, examine the Students.java file, noting that it is similar to the Students.java from Assignment-003, with a few minor changes. Be sure to review these differences closely and focus on the structure of the two methods you need to implement in this class.

**2. Implement the Following Methods in StudentGrade.java:**
   
**gradeValidator:** 
> This method accepts a double value as a parameter and checks whether the grade falls within the valid range of 0 to 100 (inclusive). If the grade is outside this range, the method returns false, indicating an invalid grade. Otherwise, it returns true, signifying a valid grade.

**readStudentGrades:** 
> This method collects user input for various grading categories without taking any parameters. It validates the input and assigns valid grades to the corresponding fields in the object. For any invalid grades (outside the 0-100 range), it sets the grade to zero and provides appropriate feedback to the user. The grades include attendance, participation, in-class exercises, homework assignments, midterm exams, final exams, and extra credit.

**calculateFinalGrade:** 
> This method calculates the final grade of a student based on predefined weights for each grading component, such as attendance, participation, in-class exercises, homework, midterm exams, final exams, and extra credit. The final grade is calculated by multiplying each grade by its respective weight, and the method returns the result as a double.

**getLetterGradae:** 
> This method accepts a double value representing a student's overall average grade and assigns a letter grade based on the predefined thresholds outlined in the course syllabus. It returns the appropriate letter grade as a String.

Hint: use the if-esle-if structure to implement your logic. 

**3. Implement the Following Methods in Students.java**
**setKeyboardFinalGrade:** 
> The setKeyboardFinalGrade() method is responsible for setting the final grade of  a Students object by using a StudentGrade object. Specifically, it takes a StudentGrade object as a parameter. It then calls the readStudentGrades() method from the StudentGrade class, which prompts the user to input various grade components (attendance, participation, homework, exams, etc.). After the grades are entered, the method calls the calculateFinalGrade() method from the StudentGrade class to computes the final grade based on the individual grades and their respective weights (such as attendance, participation, etc.). Once the final grade is calculated, it assigns this value to the finalGrade field in the current class, effectively updating the final grade for the Students object based on the grades collected from the StudentGrade object.

**setKeyboardLetterGrade:** 
> The setKeyboardLetterGrade() method assigns a letter grade to the Students object based on the calculated final grade. It takes a StudentGrade object as a parameter and uses this object to determine the letter grade. Specifically, it uses the finalGrade of the current Students object, which has already been calculated, and passes it to the getLetterGrade(double finalGrade) method of the StudentGrade object, which takes the finalGrade as an argument and returns the corresponding letter grade (e.g., "A," "B+," etc.). The returned letter grade is then assigned to the letterGrade field of the current Students object.

**4. Testing:**

You may execute the RunMe.java class at any point during the implementation of this assignment to evaluate your progress.

**5. Deliverables:**

Please ensure that you push your work to submit it for this assignment.

**6. Additional Notes:**

• Follow standard Java naming conventions and maintain good coding practices such as commenting your code where appropriate.

• This assignment is focused on practicing encapsulation principles in object-oriented programming (OOP).
