//VASILIKI MARIA BALASKA 4883

public class Pentagon extends Shape{
    
    public Pentagon(String shapeType, int boundingRetangle){
        super("Pentagon",boundingRetangle);
    }

    public double computeArea(){
        return 0.75 * getBoundingRetangle();
    }
}