//VASILIKI MARIA BALASKA 4883
import java.util.Scanner;
class ShapeGame{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Give me the number of shapes per type");
        int numberOfShapes = input.nextInt();

        System.out.println("Give the size of the stack for the player");
        int stackSize = input.nextInt();

        ShapeGenerator shapeGenerator = new ShapeGenerator(numberOfShapes);
        Player player = new Player(stackSize);

        while(shapeGenerator.hasShape() && !player.isStackFull()){
            player.playShape(shapeGenerator.nextShape());
            player.printStack();
            


        }
        System.out.println("Player points: "+player.getPlayerPoints());

        



    }

}