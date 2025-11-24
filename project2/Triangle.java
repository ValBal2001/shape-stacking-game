//VASILIKI MARIA BALASKA 4883

public class Triangle extends Shape{
    
    public Triangle(String shapeType,int boundingRetangle){
        super("Triangle",boundingRetangle);
    } 

    public double computeArea(){
        return 0.5 * getBoundingRetangle();
    }

}