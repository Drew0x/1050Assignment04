import java.util.Scanner;
public class StudentGrade {
	// Variables to store the weights
    private final double ATTENDANCE_WEIGHT = 0.05;
    private final double PARTICIPATION_WEIGHT = 0.10;
    private final double EXERCISES_WEIGHT = 0.10;
    private final double HOMEWORK_WEIGHT = 0.40;
    private final double MIDTERM_WEIGHT = 0.15;
    private final double FINAL_WEIGHT = 0.20;
    private final double EXTRA_CREDIT_WEIGHT = 0.02;
    
    private double attendanceGrade = -1;
    private double participationGrade= -1; 
    private double exercisesGrade= -1; 
    private double homeworkGrade= -1;
    private double midtermGrade= -1;
    private double finalExamGrade= -1;
    private double extraCredit= -1;
    private double finalGrade= -1;
    private String letterGrade;
    
    public double getAttendanceGrade() {
        return attendanceGrade;
    }

    public double getParticipationGrade() {
        return participationGrade;
    }

    public double getExercisesGrade() {
        return exercisesGrade;
    }

    public double getHomeworkGrade() {
        return homeworkGrade;
    }

    public double getMidtermGrade() {
        return midtermGrade;
    }

    public double getFinalExamGrade() {
        return finalExamGrade;
    }

    public double getExtraCredit() {
        return extraCredit;
    }

    public double getFinalGrade() {
        return finalGrade;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public void setAttendanceGrade(double attendanceGrade) {
        this.attendanceGrade = attendanceGrade;
    }

    public void setParticipationGrade(double participationGrade) {
        this.participationGrade = participationGrade;
    }

    public void setExercisesGrade(double exercisesGrade) {
        this.exercisesGrade = exercisesGrade;
    }

    public void setHomeworkGrade(double homeworkGrade) {
        this.homeworkGrade = homeworkGrade;
    }

    public void setMidtermGrade(double midtermGrade) {
        this.midtermGrade = midtermGrade;
    }

    public void setFinalExamGrade(double finalExamGrade) {
        this.finalExamGrade = finalExamGrade;
    }

    public void setExtraCredit(double extraCredit) {
        this.extraCredit = extraCredit;
    }

    public void setFinalGrade(double finalGrade) {
        this.finalGrade = finalGrade;
    }

    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }

    
    /**
     * This method checks whether a given grade falls within a valid range, typically 
     * between 0 and 100 inclusively. If the grade is outside this range, the method 
     * returns false, indicating that the grade is invalid. Otherwise, it returns true, 
     * indicating that the grade is valid.
     */
    public static boolean gradeValidator(double grade) {
    	//YOUR IMPLEMENTATION GOES HERE.
    	if(grade <= 100 && grade >= 0) {
    		return true;
    	} else {
    		return false; //DON'T FORGET TO UPDATE THIS RETURN STATEMENT.
    	}
    //ensures that the grade value is within the specific values
    	}
  
    /**
	 * This method collects user input for various grade categories, validates those inputs,
	 * and assigns them to the corresponding fields in the object. It ensures that 
	 * only valid grades (between 0 and 100) are recorded, and any invalid grades are 
	 * set to zero, with appropriate feedback provided to the user. This method will read grade 
	 * for attendance, participation, in-class exercises, homework assignments, midterm exams, 
	 * final exams, and extra credit.
     */
    public void readStudentGrades() {
    	//YOUR IMPLEMENTATION GOES HERE
    	//Creating a scanner Object myObj
    	Scanner myObj = new Scanner(System.in);
    	System.out.println("Enter Attendance: ");
    	attendanceGrade = myObj.nextDouble();
    	/*Takes input after calling for input for the specific category 
    	 * and then determines whether the input is valid
    	 */
    	while(attendanceGrade < 0 || attendanceGrade > 100) {
        	System.out.println("Enter The correct Attendance Grade: ");
        	attendanceGrade = myObj.nextDouble();
    	}
    		System.out.println("Enter Participation Grade : ");
    		participationGrade = myObj.nextDouble();
    	while(participationGrade < 0 || participationGrade > 100) {
        	System.out.println("Enter The correct participation Grade:  ");
        	participationGrade = myObj.nextDouble();
    	}
    	System.out.println("Enter In class Exercise: ");
    	exercisesGrade = myObj.nextDouble();
    	while(exercisesGrade < 0 || exercisesGrade > 100) {
        	System.out.println("Enter The correct In class Exercises Grade:  ");
        	exercisesGrade = myObj.nextDouble();
    	}
    	System.out.println("Enter Homework Grade: ");
    	homeworkGrade = myObj.nextDouble();
    	while(homeworkGrade < 0 || homeworkGrade > 100) {
        	System.out.println("Enter The Correct Homework Grade: ");
        	homeworkGrade = myObj.nextDouble();	
    	}
    	System.out.println("Enter Midterm Grade: ");
    	midtermGrade = myObj.nextDouble();
    	while(midtermGrade < 0 || midtermGrade > 100) {
        	System.out.println("Enter The Correct Midterm Grade: ");
        	midtermGrade = myObj.nextDouble();
    	}
    	System.out.println("Enter Final Exam Grade: ");
    	finalExamGrade = myObj.nextDouble();
    	while(finalExamGrade < 0 || finalExamGrade > 100) {
        	System.out.println("Enter The Correct Final Exam Grade: ");
        	finalExamGrade = myObj.nextDouble();
    	}
    	System.out.println("Enter Extra Credit Grade:");
    	extraCredit = myObj.nextDouble();
    	while(extraCredit < 0 || extraCredit > 100) {
        	System.out.println("Enter The Correct Extra Credit Grade:");
        	extraCredit = myObj.nextDouble();
    	}
    
    }
    
    /**
     * This method computes the final grade for a student based on the weighted contributions of 
     * various grading components, including attendance, participation, in-class exercises, homework, 
     * midterm exams, final exams, and extra credit. The weights for each component are predefined, 
     * and the method multiplies each grade by its corresponding weight to calculate the overall final grade.
     * The method must return the calculated finalGrade as a double.
     */
    public double calculateFinalGrade() { 
    	//YOUR IMPLEMENTATION GOES HERE.
    	attendanceGrade = attendanceGrade * ATTENDANCE_WEIGHT;
    	participationGrade = participationGrade * PARTICIPATION_WEIGHT;
    	exercisesGrade = exercisesGrade * EXERCISES_WEIGHT;
    	homeworkGrade = homeworkGrade * HOMEWORK_WEIGHT;
    	midtermGrade = midtermGrade * MIDTERM_WEIGHT;
    	finalExamGrade = finalExamGrade * FINAL_WEIGHT;
    	extraCredit = extraCredit * EXTRA_CREDIT_WEIGHT;
    	finalGrade = attendanceGrade + participationGrade + exercisesGrade + homeworkGrade + midtermGrade + finalExamGrade + extraCredit;
    	// takes each grade value and multiplies it by the weight to ensure the points fall into the final return value finalGrade
        return finalGrade; 
    }

    /**
     * This method determines a student's letter grade based on their average grade. It compares 
     * the provided average score against thresholds for letter grades as predefined in our course's 
     * syllabus and assigns the appropriate letter grade based on these thresholds. The letter 
     * grade is then returned as a string.
     * Hint: use if-esle-if structure to implement your logic. 
     */
    public String getLetterGrade(double average) {
    	/*Takes the argument and compares it against the values to determine which letter grade is 
    	 * in accordance with its grouping.
    	 */
     	if (average >= 97 && average <= 100) {
    		letterGrade = "A+";
    		return letterGrade;
    	}
    	else if(average >= 93 && average < 97) {
    		letterGrade = "A";
    		return letterGrade;
    	}
    	else if(average >= 90 && average < 93) {
    		letterGrade = "A-";
    		return letterGrade;
    	}
    	else if(average >= 87 && average < 90) {
    		letterGrade = "B+";
    		return letterGrade;
    	}
    	else if(average >= 83 && average < 87) {
    		letterGrade = "B";
    		return letterGrade;
    	}
    	else if(average >= 80 && average < 83) {
    		letterGrade = "B-";
    		return letterGrade;
    	}
    	else if(average >= 77 && average < 80) {
    		letterGrade = "C+";
    		return letterGrade;
    	}
    	else if(average >= 73 && average < 77) {
    		letterGrade = "C";
    		return letterGrade;
    	}
    	else if(average >= 70 && average < 73) {
    		letterGrade = "C-";
    		return letterGrade;
    	}
    	else if(average >= 67 && average < 70) {
    		letterGrade = "D+";
    		return letterGrade;
    	}
    	else if(average >= 63 && average < 67) {
    		letterGrade = "D";
    		return letterGrade;
    	}
    	else if(average >= 61 && average < 63) {
    		letterGrade = "D-";
    		return letterGrade;
    	}
    	else if(average >= 0 && average < 61)
    		letterGrade = "F";
    		return letterGrade;
   
    }
   
    	}
    

