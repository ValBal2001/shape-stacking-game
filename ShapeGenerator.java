//VASILIKI MARIA BALASKA 4883
import java.util.Random;
class ShapeGenerator{
    private Shape[] shapes;
    private int numberOfShapes;
    private int index = 0;
    private int[] possibleSize = {1,2,3,4,8,12,16};
    private  Random rand = new Random();

    public ShapeGenerator(int numberOfShapes){
        this.numberOfShapes = numberOfShapes;

        shapes = new Shape[numberOfShapes*5];
        this.index = index;
        initializeShapes();
    
    }

    private void initializeShapes(){
        
        int indexShape = 0;
    for (int i = 0; i < numberOfShapes; i++) {
        for (int j = 0; j < possibleSize.length; j++) {
            if (indexShape >= shapes.length) {
                break; 
            }
            int size = possibleSize[rand.nextInt(possibleSize.length)];
            shapes[indexShape++] = new Square("Square", size);
            shapes[indexShape++] = new Triangle("Triangle", size);
            shapes[indexShape++] = new Pentagon("Pentagon", size);
            shapes[indexShape++] = new Circle("Circle", size);
            shapes[indexShape++] = new BonusCircle("BonusCircle", size, rand.nextInt(10) + 1);
        }
    }

        for(int i = shapes.length - 1 ; i>0; i--){
            int randShape = rand.nextInt(i+1);
            Shape temp = shapes[randShape];
            shapes[randShape] = shapes[i];
            shapes[i] = temp;
        }



    }

    public Shape nextShape(){
       Shape currentShape = shapes[index];
       index++;
       return currentShape;
    }
    public boolean hasShape(){
        return index < shapes.length;
    }
    public String toString(){
        String shapeStr =" ";
        for(Shape shape :shapes){
            shapeStr += shape + "\n";
        }
        return shapeStr ;
    }

    public static void main(String[] args){
        ShapeGenerator shapeGenerator = new ShapeGenerator(2);
        while(shapeGenerator.hasShape()){
            Shape shape = shapeGenerator.nextShape();
            System.out.println("Next shape: " +shape);
            System.out.println("Remaining shapes: "+shapeGenerator);
        }
    }


}