import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private JTextField display;
    private String firstOperand = "";
    private String operator = "";

    public Main() {
        setTitle("Binary Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display area
        display = new JTextField("0");
        display.setPreferredSize(new Dimension(400, 70));
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        JButton btn0 = new JButton("0");
        JButton btn1 = new JButton("1");
        JButton Addbtn = new JButton("+");
        JButton btnSub = new JButton("-");
        JButton btnMult = new JButton("*");
        JButton btnDiv = new JButton("/");
        JButton equalButton = new JButton("=");
        JButton clearButton = new JButton("C");

        btn0.setFocusable(false);
        btn1.setFocusable(false);
        Addbtn.setFocusable(false);
        btnSub.setFocusable(false);
        btnMult.setFocusable(false);
        btnDiv.setFocusable(false);
        equalButton.setFocusable(false);
        clearButton.setFocusable(false);



        buttonPanel.add(btn0);
        buttonPanel.add(btn1);
        buttonPanel.add(Addbtn);
        buttonPanel.add(btnSub);
        buttonPanel.add(btnMult);
        buttonPanel.add(btnDiv);
        buttonPanel.add(equalButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.CENTER);


        btn0.addActionListener(e -> appendDigit("0"));
        btn1.addActionListener(e -> appendDigit("1"));

        Addbtn.addActionListener(e -> setOperator("+"));
        btnSub.addActionListener(e -> setOperator("-"));
        btnMult.addActionListener(e -> setOperator("*"));
        btnDiv.addActionListener(e -> setOperator("/"));

        equalButton.addActionListener(e -> calculate());
        clearButton.addActionListener(e -> clear());
    }

    private void appendDigit(String digit) {
        if (display.getText().equals("0")) {
            display.setText(digit);
        } else {
            display.setText(display.getText() + digit);
        }
    }

    private void setOperator(String op) {
        firstOperand = display.getText();
        operator = op;
        display.setText("0");
    }

    private void calculate() {
        String secondOperand = display.getText();
        Operation operation;

        switch (operator) {
            case "+": operation = new Addition(); break;
            case "-": operation = new Subtraction(); break;
            case "*": operation = new Multiplication(); break;
            case "/": operation = new Division(); break;
            default: display.setText("Error"); return;
        }

        try {
            String result = operation.execute(firstOperand, secondOperand);
            display.setText(result);
        } catch (Exception e) {
            display.setText("Error");
        }
    }

    private void clear() {
        display.setText("0");
        firstOperand = "";
        operator = "";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
