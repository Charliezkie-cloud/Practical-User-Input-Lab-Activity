import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Basic Miles conversion interactive using JFrame with MVC Structure!!! ;D
 * Name: Charles Henry M. Tinoy Jr.
 */
public class MileConversionInteractive {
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
        private JTextField milesTextField;
        private JLabel inchesResultLabel;
        private JLabel feetResultLabel;
        private JLabel yardsResultLabel;

        /**
         * Mao ni ang constructor sa imohang controller and ari nimo e bind ang parent nimo
         * @param parent
         */
        public MainController(JFrame parent) {
            this.parent = parent;
        }

        // Mao ni ang mga setters sa imohang components
        public void setMilesTextField(JTextField milesTextField) { this.milesTextField = milesTextField; }
        public void setInchesResultLabel(JLabel inchesResultLabel) { this.inchesResultLabel = inchesResultLabel; }
        public void setFeetResultLabel(JLabel feetResultLabel) { this.feetResultLabel = feetResultLabel; }
        public void setYardsResultLabel(JLabel yardsResultLabel) { this.yardsResultLabel = yardsResultLabel; }

        // Mga private methods para sa formula
        private double milesToInches(double miles) { return miles * 63360; }
        private double milesToFeet(double feet) { return feet * 5280; }
        private double milesToYards(double yards) { return yards * 1760; }

        /**
         * This one is important
         * Kani sya nga inner class kay naka implement ug ActionListener, but why?
         * Kay mao ni ang logic sa imohang conversion button and ang parameter is "ActionListener" nga object
         * Thats why naka implement sya ug "ActionListener"
         */
        public class ConvertButtonOnAction implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                String milesInput = milesTextField.getText();

                if (milesInput.isEmpty()) {
                    JOptionPane.showMessageDialog(parent, "Miles is required.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    double miles = Double.parseDouble(milesTextField.getText());

                    double inches = milesToInches(miles);
                    double feet = milesToFeet(miles);
                    double yards = milesToYards(miles);

                    inchesResultLabel.setText(String.format("%.2f", inches));
                    feetResultLabel.setText(String.format("%.2f", feet));
                    yardsResultLabel.setText(String.format("%.2f", yards));
                } catch (NumberFormatException | NullPointerException ex) {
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

            JTextField milesTextField = new JTextField();
            mainController.setMilesTextField(milesTextField);
            milesTextField.setPreferredSize(new Dimension(200, 25));
            JPanel milesPanel = new JPanel();
            milesPanel.add(new JLabel("Miles:"));
            milesPanel.add(milesTextField);

            JButton convertButton = new JButton("Convert");
            convertButton.addActionListener(mainController.new ConvertButtonOnAction());
            JPanel convertButtonPanel = new JPanel();
            convertButtonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
            convertButtonPanel.add(convertButton);

            JLabel inchesResultLabel = new JLabel("0.00");
            mainController.setInchesResultLabel(inchesResultLabel);
            JPanel inchesPanel = new JPanel();
            inchesPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            inchesPanel.add(new JLabel("Inches: "));
            inchesPanel.add(inchesResultLabel);

            JLabel feetResultLabel = new JLabel("0.00");
            mainController.setFeetResultLabel(feetResultLabel);
            JPanel feetPanel = new JPanel();
            feetPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            feetPanel.add(new JLabel("Feet: "));
            feetPanel.add(feetResultLabel);

            JLabel yardsResultLabel = new JLabel("0.00");
            mainController.setYardsResultLabel(yardsResultLabel);
            JPanel yardsPanel = new JPanel();
            yardsPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            yardsPanel.add(new JLabel("Yards: "));
            yardsPanel.add(yardsResultLabel);

            // ========== END OF MAIN COMPONENTS ==========

            mainPanel.add(milesPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 2)));
            mainPanel.add(convertButtonPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            mainPanel.add(inchesPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 2)));
            mainPanel.add(feetPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 2)));
            mainPanel.add(yardsPanel);

            add(mainPanel);
            setTitle("Mile Conversion Interactive by Charles Henry M. Tinoy Jr.");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            pack();
            setVisible(true);
        }
    }

    public static void main(String[] args) {
        new MainView();
    }
}
