package Calculator_project;

public class Multiply implements Operate {
    @Override
    public Double getResult(Double... numbers) { //numbers array has arbitrary length
        Double result = 1.0; // Start with 1 for multiplication
        
        for (Double num : numbers) {
            result *= num; // Multiply subsequent numbers
        }
        
        return result;
    }
    
}
