//VASILIKI MARIA BALASKA 4883
public class Circle extends Shape{

    public Circle(String shapeType,int boundingRetangle){
        super("Circle",boundingRetangle);
    }

    public double computeArea(){
        return (3.14 / 4) * getBoundingRetangle();
    }
}