import java.awt.*;
import java.awt.event.*;
  
class AWTEventExample extends Frame implements ActionListener {
    Button btn;

    AWTEventExample() {
        // Create button
        btn = new Button("Click Me");
        btn.setBounds(100, 100, 100, 50);

        // Register ActionListener
        btn.addActionListener(this);

        // Add button to frame
        add(btn);
        
        // Frame settings
        setSize(300, 300);
        setLayout(null);
        setVisible(true);
    }

    // Event Handling Method
    public void actionPerformed(ActionEvent e) {
        System.out.println("Button Clicked!");
    }

    public static void main(String[] args) {
        new AWTEventExample();
    }
}

