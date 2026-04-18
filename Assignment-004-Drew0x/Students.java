
public class Students {
	// Attributes
    private String firstName;
    private String lastName;
    private char middleInitial;
    private int studentId;
    private int studentAge;
    private double finalGrade;
    private String letterGrade;
    

 // Constructors
    public Students() {
    	firstName = "";
        lastName = "";
        middleInitial =' ';
        studentId = 0;
        studentAge = 0;
        finalGrade = 0;
        letterGrade = "";
    }
    
    public Students(String first, String last, char initial, int id, int age, double grade, String letterGrade) {
        firstName = first;
        lastName = last;
        middleInitial = initial;
        studentId = id;
        studentAge = age;
        finalGrade = grade;
        this.letterGrade = letterGrade;
    }

    //accessor methods
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public char getMiddleInitial() {
        return middleInitial;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public double getFinalGrade() {
        return finalGrade;
    }

    public String getLetterGrade() {
        return letterGrade;
    }
    
    //mutator methods
    public void setFirstName(String first) {
        firstName = first;
    }
    
    public void setLastName(String last) {
        lastName = last;
    }
    
    public void setMiddleInitial(char midInit) {
        middleInitial = midInit;
    }
    
    public void setStudentId(int id) {
        studentId = id;
    }
    
    public void setStudentAge(int age) {
        studentAge = age;
    }
    
    public void setFinalGrade(double grade) {
        this.finalGrade = grade;
    }

    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }
    
    //set user's information from keyboard methods
    public void setKeyboardFirst(ReadUserInfo readInfo) {
    	firstName = readInfo.readFirstName();
    	
    }
    
    public void setKeyboardMiddleInitial(ReadUserInfo readInfo) {
    	middleInitial = readInfo.readMiddleInitial();
    	
    }
    
    public void setKeyboardLast(ReadUserInfo readInfo) {
    	lastName = readInfo.readLastName();
    	
    }
    
    /**
     * The setKeyboardFinalGrade() method is responsible for setting the final grade of 
     * a Students object by using a StudentGrade object. Specifically, it calls the 
     * readStudentGrades() method from the StudentGrade class, which prompts the user 
     * to input various grade components (attendance, participation, homework, exams, etc.).
     * After the grades are entered, the method calls the calculateFinalGrade() method from 
     * the StudentGrade class to computes the final grade based on the individual grades and
     *  their respective weights (such as attendance, participation, etc.). Once the final grade 
     *  is calculated, it assigns this value to the finalGrade field in the current class, 
     *  effectively updating the final grade for the Students object based on the grades collected
     *   from the StudentGrade object.
     */
    public void setKeyboardFinalGrade(StudentGrade studentGrade) {
    studentGrade.readStudentGrades();
    finalGrade = studentGrade.calculateFinalGrade();
    //calls ReadStudentGrades before calculating the final grade by calling calculate Final Grade
    }
    
    /**
     * The setKeyboardLetterGrade() method is responsible for assigning a letter grade to the 
     * Students object based on the calculated final grade. It uses the StudentGrade object to 
     * determine the letter grade. Specifically, it uses the finalGrade of the current Students object,
     * which has already been calculated, and passes it to the getLetterGrade(double finalGrade) method 
     * of the StudentGrade object, which takes the finalGrade as an argument and returns the corresponding
     * letter grade (e.g., "A", "B+", etc.). The returned letter grade is then assigned to the letterGrade 
     * field of the current Students object.
     */
    public void setKeyboardLetterGrade(StudentGrade studentGrade) {
    	//YOUR IMPLEMENTATION GOES HERE.
    	letterGrade = studentGrade.getLetterGrade(finalGrade);
    	System.out.println(letterGrade);
    	/*calls getLetterGrade with the argument of final Grade to compares the values against the 
    	letter grade categories.
    */
    }
    
    public String toString() {
        return "Student [" + "First Name: " + firstName 
        		+ ", Last Name: " + lastName  
        		+ ", Middle Initial: " + middleInitial  
        		+ ", Student ID: " + studentId 
        		+ ", Age: " + studentAge 
        		+ ", Final Grade: " + finalGrade 
        		+ ", Letter Grade: " + letterGrade+"]";
    }
    
    /*
     * This method getArrayInfo() is for instructor use only. DO NOT make any modifications.
     */
    public String[] getArrayInfo() {
        String[] studentInfo = new String[7];
        studentInfo[0] = firstName;
        studentInfo[1] = lastName;
        studentInfo[2] = Character.toString(middleInitial);
        studentInfo[3] = Integer.toString(studentId);
        studentInfo[4] = Integer.toString(studentAge);
        studentInfo[5] = Double.toString(finalGrade);
        studentInfo[6] = letterGrade;
        
    	return studentInfo;
    }
    
}
