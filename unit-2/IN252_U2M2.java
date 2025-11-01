import java.util.Scanner;
import java.util.InputMismatchException;

public class IN252_U2M2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.println("\n=== Section 4: Neural Network Layer Types ===");
                System.out.print("Enter a number (1–7) to select a neural network layer type: ");
                int layerType = input.nextInt();

                validInput = true;

                switch (layerType) {
                    case 1:
                        System.out.println("Layer Type: Input Layer");
                        System.out.println("Used for: Receiving raw input data such as pixels or features.");
                        break;

                    case 2:
                        System.out.println("Layer Type: Convolutional Layer");
                        System.out.println("Used for: Feature extraction in image processing and computer vision.");
                        break;

                    case 3:
                        System.out.println("Layer Type: Pooling Layer");
                        System.out.println("Used for: Reducing spatial dimensions and controlling overfitting.");
                        break;

                    case 4:
                        System.out.println("Layer Type: Dense (Fully Connected) Layer");
                        System.out.println("Used for: Learning high-level relationships and combining extracted features.");
                        break;

                    case 5:
                        System.out.println("Layer Type: Dropout Layer");
                        System.out.println("Used for: Preventing overfitting by randomly disabling neurons during training.");
                        break;

                    case 6:
                        System.out.println("Layer Type: Activation Layer");
                        System.out.println("Used for: Introducing non-linearity, enabling complex decision boundaries.");
                        break;

                    case 7:
                        System.out.println("Layer Type: Output Layer");
                        System.out.println("Used for: Producing the final prediction or classification.");
                        break;

                    default:
                        System.out.println("Error: Invalid input. Please enter a number between 1 and 7.");
                        validInput = false;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                input.nextLine(); // Clear the invalid input
            }
        }

        input.close();
    }
}
