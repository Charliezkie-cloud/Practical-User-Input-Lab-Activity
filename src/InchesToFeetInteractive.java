import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Basic Inches to Feet interactive using JFrame with MVC Structure!!! ;D
 * Name: Charles Henry M. Tinoy Jr.
 */
public class InchesToFeetInteractive {
    /**
     * Pag create ug another class named MainController
     * Ari nimo ipang butang ang mga logic sa imong main application (MainView)
     */
    public static class MainController {
        /**
         * (Encapsulation)
         * Pag declare ang e private ang imohang mga components
         */
        private JFrame parent;
        private JTextField inchesTextField;
        private JLabel resultLabel;

        /**
         * Mao ni ang constructor sa imohang controller and ari nimo e bind ang parent nimo
         * @param parent
         */
        public MainController(JFrame parent) {
            this.parent = parent;
        }

        // Setters sa imohang mga components
        public void setInchesTextField(JTextField inchesTextField) { this.inchesTextField = inchesTextField; }
        public void setResultLabel(JLabel resultLabel) { this.resultLabel = resultLabel; }

        /**
         * This one is important
         * Kani sya nga inner class kay naka implement ug ActionListener, but why?
         * Kay mao ni ang logic sa imohang conversion button and ang parameter is "ActionListener" nga object
         * Thats why naka implement sya ug "ActionListener"
         */
        public class ConvertButtonOnAction implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inchesInput = inchesTextField.getText();

                if (inchesInput.isEmpty()) {
                    JOptionPane.showMessageDialog(parent, "Inches is required.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    int inches = Integer.parseInt(inchesInput);
                    int feet = inches / 12;
                    int remainder = inches % 12;

                    resultLabel.setText(String.format("%d feet and %d inches", feet, remainder));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(parent, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * Pag create ug inner static class named MainView for the view
     * E inherit ang JFrame nga class para sa imohang view
     * (Pwede ra kaay e lahus nimo ug convert to object ang JFrame class pero mas prefer nako mag inherit)
     */
    public static class MainView extends JFrame {
        public MainView() {
            JPanel mainPanel = new JPanel();
            BoxLayout mainLayout = new BoxLayout(mainPanel, BoxLayout.Y_AXIS);
            Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
            mainPanel.setLayout(mainLayout);
            mainPanel.setBorder(padding);

            MainController mainController = new MainController(this);

            // ========== START OF MAIN COMPONENTS ==========

            JTextField inchesTextField = new JTextField();
            mainController.setInchesTextField(inchesTextField);
            inchesTextField.setPreferredSize(new Dimension(200, 25));
            JPanel inchesPanel = new JPanel();
            inchesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            inchesPanel.add(new JLabel("Inches:"));
            inchesPanel.add(inchesTextField);

            JButton convertButton = new JButton("Convert to Inches");
            convertButton.addActionListener(mainController.new ConvertButtonOnAction());
            JPanel convertButtonPanel = new JPanel();
            convertButtonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
            convertButtonPanel.add(convertButton);

            JPanel resultPanel = new JPanel();
            resultPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            JLabel resultLabel = new JLabel("0 feet and 0 inches");
            mainController.setResultLabel(resultLabel);
            resultPanel.add(new JLabel("Result:"));
            resultPanel.add(resultLabel);

            // ========== END OF MAIN COMPONENTS ==========

            mainPanel.add(inchesPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 2)));
            mainPanel.add(convertButtonPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            mainPanel.add(resultPanel);

            add(mainPanel);
            setTitle("Inches to Feet by Charles Henry M. Tinoy Jr.");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            pack();
            setVisible(true);
        }
    }

    public static void main(String[] args) {
        new MainView();
    }
}
