
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RPN 
{
	private static StackInterface<String> stack;
	private static Scanner in;
	private static FileReader file;	
	private static Set<String> operators ;

		
	public static void main(String[] args) {
		
		try 
		{
			//update path to file on your system
			file = new FileReader("postfix.txt");			
		}
		catch (FileNotFoundException fnfe) 
		{ 
			fnfe.printStackTrace();
			System.out.println("File has not been found");
			System.exit(0);
		} 
		
		in = new Scanner(file);
		
		//a set with all operators: +, ^, ...
		Set <String> sOperators = new HashSet <> ();
		sOperators.add("+");
		sOperators.add("^");
		sOperators.add("-");
		sOperators.add("*");
		sOperators.add("/");

	
		while (in.hasNextLine()) {
			//get the next line & save it as a String

			//display the current line
		 
			//split the line.  note the result is a string array
		 
			//create a StackInterface<String>  instance of a StackRef
		 
			//(loop) FOR every element in the result array just obtained on the last line:
			
 			
				// IF the sOperators set does not .contain() the current element from the result array
				// we know it's an operand ( a number ) 

					//==> the current element is not an operand, PUSH it to the stack 
	
				//ELSE we know it is an operator - perform a calculation according to your RPN processing algorithm:
					
						//POP & capture right & left elements from the stack
						//convert to int
						//switch on the operator
						//perform your calculation ( so if your operation is '+', perform addtion... )
						//PUSH result onto stack
					
		}

	}

}
