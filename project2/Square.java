//VASILIKI MARIA BALASKA 4883

public class Square extends Shape {
    
    public Square(String shapeType,int boundingRetangle){
        
        super("Square",boundingRetangle);
    }

    public double computeArea(){
        return getBoundingRetangle();
    }



}