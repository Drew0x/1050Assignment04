
import java.util.Scanner;

public class ReadUserInfo {
    // Attributes
    private String first;
    private String last;
    private char middleInit;

    Scanner scanner = new Scanner(System.in);
    
    // Accessor methods
    public String getFirst() {
        return first;
    }

    public String getLast() {
        return last;
    }
    
    public char getMiddleInit() {
        return middleInit;
    }

    // Mutator methods
    public void setFirstName(String firstName) {
        first = firstName;
    }
    
    public void setLastName(String lastName) {
        last = lastName;
    }

    public void setMiddleInitial(char middleInitial) {
        middleInit = middleInitial;
    }

    
    // read firstName from keyboard
    public String readFirstName() {
    	System.out.print("Enter first name: ");
        first = scanner.nextLine();
        return first;
    }

    // read firstName from keyboard
    public String readLastName() {
    	System.out.print("Enter last name: ");
        last = scanner.nextLine();
        return last;
    }

    // read firstName from keyboard	
    public char readMiddleInitial() {
    	System.out.print("Enter middle initial: ");
        String middleInput = scanner.nextLine();
        if (!middleInput.isEmpty()) {
            middleInit = middleInput.charAt(0);
        }else {
        	middleInit = ' ';
        }
        return middleInit;
    } 
    
    public String[] getArrayInfo() {
        String[] nameInfo = new String[3];
        nameInfo[0] = first;
        nameInfo[1] = last;
        nameInfo[2] = Character.toString(middleInit);
        
    	return nameInfo;
    }

}