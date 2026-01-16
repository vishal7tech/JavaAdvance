import java.awt.*; // Importing the AWT package

public class SimpleAWTExample {
    public static void main(String[] args) {
        // 1. Create a Frame
        Frame frame = new Frame("My First AWT Frame");

        // 2. Set Frame properties
        frame.setSize(400, 300); // Width = 400, Height = 300
        frame.setLayout(new FlowLayout()); // Sets layout manager to arrange components
        frame.setVisible(true); // Makes the frame visible

        // 3. Add components to the Frame
        Label label = new Label("Hello, welcome to AWT!");
        Button button = new Button("Click Me");
        frame.add(label); // Add label to the frame
        frame.add(button); // Add button to the frame
    }
}
