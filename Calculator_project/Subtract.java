package Calculator_project;

public class Subtract implements Operate {
    @Override
    public Double getResult(Double... numbers) { //numbers array has arbitrary length
               
        Double result = numbers[0]; // Start with the first number
        
        for (int i = 1; i < numbers.length; i++) {
            result -= numbers[i]; // Subtract subsequent numbers
        }
        
        return result;
    }
    
}
