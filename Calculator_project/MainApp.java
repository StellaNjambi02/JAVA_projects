package Calculator_project;

import java.util.Queue;
import java.util.Arrays;
import java.util.LinkedList;
public class MainApp {
    public static void main(String[] args){
        final String inputExp =ReadInput.read();
        //4*6+8
        Queue<String> operations;
        Queue<String> numbers;

        String numbersArr[] =inputExp.split("[-+*/]");
        String operArr[] =inputExp.split("[0-9]+");

        numbers =new LinkedList<String> (Arrays.asList(numbersArr));
        operations =new LinkedList<String> (Arrays.asList(operArr));

        Double res=Double.parseDouble(numbers.poll()); //4 is fetched

        while(!numbers.isEmpty()){
            String opr =operations.poll(); //* is picked up */

            Operate operate;
            switch (opr) {
                case "+":
                    operate = new Add();
                    break;
                case "-":
                    operate = new Subtract();
                    break;
                case "*":
                    operate = new Multiply();
                    break;
                case "/":
                    operate = new Divide();
                    break;
                default:
                    continue; // Skip if no valid operator
            }

            Double num = Double.parseDouble(numbers.poll()); //5- Fetch next number
            res = operate.getResult(res, num); // Perform operation with the current result and next
        }
        System.out.println("Result: " + res); // Output the final result
    }
    
}
