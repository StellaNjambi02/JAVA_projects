package Calculator_project;
 //operate is an interface
public class Add implements Operate {
    @Override
    public Double getResult(Double... numbers){ //numbers array has arbitrary length
        Double sum=0.0;

        for(Double num : numbers){
            sum += num;
        }
        return sum;
    }
    
}
