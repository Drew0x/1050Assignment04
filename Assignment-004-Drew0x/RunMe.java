
public class RunMe {

	public static void main(String[] args) {
		int score = 0; // Initialize score

        
		try {
			StudentGrade studentGrades = new StudentGrade();
			
			System.out.println("\nTEST: gradeValidator\n");
			if(StudentGrade.gradeValidator(-1) == false 
					&& StudentGrade.gradeValidator(101) == false 
					&& StudentGrade.gradeValidator(0) == true 
					&& StudentGrade.gradeValidator(100)
					&& StudentGrade.gradeValidator(50)) {
				score += 15;
				System.out.println("gradeValidator successfully validated the grade, earning 15 points.");
				
			}
			else {
            	System.out.println("ERROR: gradeValidator is incorrect.");
            }
			System.out.println("The total score you have earned: " + score);
			
			
			System.out.println("\nTEST: readStudentGrades\n");
			
			studentGrades.readStudentGrades();
			if(studentGrades.getAttendanceGrade() == -1 
					|| studentGrades.getParticipationGrade() == -1 
					|| studentGrades.getExercisesGrade() == -1 
					|| studentGrades.getHomeworkGrade() == -1 
					|| studentGrades.getMidtermGrade() == -1 
					|| studentGrades.getFinalExamGrade() == -1 
					|| studentGrades.getExtraCredit() == -1) 
			{
				System.out.println("ERROR: readStudentGrades is incorrect.");
			}
			else {
				try {
					assert studentGrades.getAttendanceGrade() >= 0 && studentGrades.getAttendanceGrade() <= 100 : "Invalid attendance grade!";
			        assert studentGrades.getParticipationGrade() >= 0 && studentGrades.getParticipationGrade() <= 100 : "Invalid participation grade!";
			        assert studentGrades.getExercisesGrade() >= 0 && studentGrades.getExercisesGrade() <= 100 : "Invalid exercises grade!";
			        assert studentGrades.getHomeworkGrade() >= 0 && studentGrades.getHomeworkGrade() <= 100 : "Invalid homework grade!";
			        assert studentGrades.getMidtermGrade() >= 0 && studentGrades.getMidtermGrade() <= 100 : "Invalid midterm grade!";
			        assert studentGrades.getFinalExamGrade() >= 0 && studentGrades.getFinalExamGrade() <= 100 : "Invalid final exam grade!";
			        assert studentGrades.getExtraCredit() >= 0 && studentGrades.getExtraCredit() <= 100 : "Invalid extra credit grade!";
			        score += 15;
			        System.out.println("readStudentGrades successfully read the grades, earning 15 points.");
				}
				catch(Exception e) {
					System.out.println("ERROR: gradeValidator is incorrect.");
				}
			}
			
			System.out.println("The total score you have earned: " + score);
			
			
			System.out.println("\nTEST: calculateFinalGrade\n");
			studentGrades.setAttendanceGrade(90);     // 90% attendance
	        studentGrades.setParticipationGrade(85);  // 85% participation
	        studentGrades.setExercisesGrade(80);      // 80% exercises
	        studentGrades.setHomeworkGrade(75);       // 75% homework
	        studentGrades.setMidtermGrade(88);        // 88% midterm
	        studentGrades.setFinalExamGrade(92);      // 92% final exam
	        studentGrades.setExtraCredit(5);          // 5 extra credit points

	        // Calculate the final grade
	        double calculatedFinalGrade = studentGrades.calculateFinalGrade();
	        // Expected final grade based on known weights
	        double expectedFinalGrade = 90 * 0.05 + 85 * 0.10 + 80 * 0.10 + 75 * 0.40
	                + 88 * 0.15 + 92 * 0.20 + 5 * 0.02;
	        if(calculatedFinalGrade == expectedFinalGrade) {
	        	score += 15;
		        System.out.println("calculateFinalGrade successfully calculate the finalGrade, earning 15 points.");
	        	
	        }
	        else {
	        	System.out.println("ERROR: calculateFinalGrade is incorrect.");
	        }
	        System.out.println("The total score you have earned: " + score);

			
	        System.out.println("\nTEST: getLetterGrade\n");
	        if(testGetLetterGrade(studentGrades, 98, "A+")
	        		&&testGetLetterGrade(studentGrades, 94, "A")
	        		&&testGetLetterGrade(studentGrades, 91, "A-")
	        		&&testGetLetterGrade(studentGrades, 88, "B+")
	        		&&testGetLetterGrade(studentGrades, 84, "B")
	        		&&testGetLetterGrade(studentGrades, 81, "B-")
	        		&&testGetLetterGrade(studentGrades, 78, "C+")
	        		&&testGetLetterGrade(studentGrades, 74, "C")
	        		&&testGetLetterGrade(studentGrades, 71, "C-")
	        		&&testGetLetterGrade(studentGrades, 68, "D+")
	        		&&testGetLetterGrade(studentGrades, 64, "D")
	        		&&testGetLetterGrade(studentGrades, 62, "D-")
	        		&&testGetLetterGrade(studentGrades, 59, "F")) {
	        	
	        	score += 15;
		        System.out.println("getLetterGrade successfully determined the letterGrade, earning 15 points.");
	        }
	        else {
	        	System.out.println("ERROR: getLetterGrade is incorrect.");
	        }
	        System.out.println("The total score you have earned: " + score);
		
		}
		catch(Exception e){
			System.out.println("Exception during testing StudentGrade");
			
		}
		
		
		try {
			
        	Students aStudent = new Students();
        	aStudent.setFinalGrade(-1);
        	
        	StudentGrade studentGrades = new StudentGrade();
        	
        	System.out.println("\nTesting setKeyboardFinalGrade\n");
        	aStudent.setKeyboardFinalGrade(studentGrades);
        	
        	if (aStudent.getFinalGrade()==(studentGrades.getFinalGrade())) {
        		System.out.println("setKeyboardFinalGrade successfully set finalGrade, earned 20 points");
            	score += 20;
        	}
        	else {
            	System.out.println("ERROR: setKeyboardFinalGrade is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);
            
            System.out.println("\nTesting setKeyboardLetterGrade\n");
            aStudent.setKeyboardLetterGrade(studentGrades);
        	if (aStudent.getLetterGrade().equals(studentGrades.getLetterGrade())) {
        		System.out.println("setKeyboardLetterGrade successfully set letterGrade, earning 20 points");
            	score += 20;
        	}
        	else {
            	System.out.println("ERROR: setKeyboardLetterGrade is incorrect.");
            }
            System.out.println("The total score you have earned: " + score);	
            
        	
        }catch (Exception e){
        	System.out.println("Exception during testing in Students");
        }

        
        // Print the final score
        System.out.println("\nFinal Score: " + score + " out of " + 100); // Total possible points
    }
	private static boolean testGetLetterGrade(StudentGrade studentGrades, double average, String expectedLetterGrade) {
        boolean testResult;
		String result = studentGrades.getLetterGrade(average);
        if( result.equals(expectedLetterGrade)) {
        	testResult = true;
        }
        else {
        	testResult = false;
        }
        return testResult;
    }
}
