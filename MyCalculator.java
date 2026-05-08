import java.awt.*;
import java.awt.event.*;

public class MyCalculator extends Frame implements ActionListener
 {
    TextField display;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnDot, btnClear;
    Button btnAdd, btnSub, btnMul, btnDiv, btnMod, btnEq;
    double firstOperand = 0;
    String operator = "";
    String currentNumber = "";
    boolean afterEquals = false;

    MyCalculator() {
        Font fieldFont = new Font("Arial", Font.BOLD, 28);
        Font buttonFont = new Font("Arial", Font.BOLD, 22);

        display = new TextField("0");
        display.setBounds(30, 30, 360, 70);
        display.setBackground(new Color(25, 28, 35));
        display.setForeground(new Color(255, 255, 255));
        display.setFont(fieldFont);
        display.setEditable(false);

        btnClear = new Button("C");
        btnClear.setBounds(30, 120, 80, 70);
        btnClear.setBackground(new Color(255, 138, 101));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(buttonFont);

        btnMod = new Button("%");
        btnMod.setBounds(120, 120, 80, 70);
        btnMod.setBackground(new Color(255, 165, 0));
        btnMod.setForeground(Color.WHITE);
        btnMod.setFont(buttonFont);

        btnDiv = new Button("/");
        btnDiv.setBounds(210, 120, 80, 70);
        btnDiv.setBackground(new Color(255, 165, 0));
        btnDiv.setForeground(Color.WHITE);
        btnDiv.setFont(buttonFont);

        btnMul = new Button("*");
        btnMul.setBounds(300, 120, 90, 70);
        btnMul.setBackground(new Color(255, 165, 0));
        btnMul.setForeground(Color.WHITE);
        btnMul.setFont(buttonFont);

        btn7 = new Button("7");
        btn7.setBounds(30, 200, 80, 70);
        btn7.setBackground(Color.WHITE);
        btn7.setFont(buttonFont);

        btn8 = new Button("8");
        btn8.setBounds(120, 200, 80, 70);
        btn8.setBackground(Color.WHITE);
        btn8.setFont(buttonFont);

        btn9 = new Button("9");
        btn9.setBounds(210, 200, 80, 70);
        btn9.setBackground(Color.WHITE);
        btn9.setFont(buttonFont);

        btnAdd = new Button("+");
        btnAdd.setBounds(300, 200, 90, 70);
        btnAdd.setBackground(new Color(255, 165, 0));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(buttonFont);

        btn4 = new Button("4");
        btn4.setBounds(30, 280, 80, 70);
        btn4.setBackground(Color.WHITE);
        btn4.setFont(buttonFont);

        btn5 = new Button("5");
        btn5.setBounds(120, 280, 80, 70);
        btn5.setBackground(Color.WHITE);
        btn5.setFont(buttonFont);

        btn6 = new Button("6");
        btn6.setBounds(210, 280, 80, 70);
        btn6.setBackground(Color.WHITE);
        btn6.setFont(buttonFont);

        btnSub = new Button("-");
        btnSub.setBounds(300, 280, 90, 70);
        btnSub.setBackground(new Color(255, 165, 0));
        btnSub.setForeground(Color.WHITE);
        btnSub.setFont(buttonFont);

        btn1 = new Button("1");
        btn1.setBounds(30, 360, 80, 70);
        btn1.setBackground(Color.WHITE);
        btn1.setFont(buttonFont);

        btn2 = new Button("2");
        btn2.setBounds(120, 360, 80, 70);
        btn2.setBackground(Color.WHITE);
        btn2.setFont(buttonFont);

        btn3 = new Button("3");
        btn3.setBounds(210, 360, 80, 70);
        btn3.setBackground(Color.WHITE);
        btn3.setFont(buttonFont);

        btnEq = new Button("=");
        btnEq.setBounds(300, 360, 90, 150);
        btnEq.setBackground(new Color(255, 138, 101));
        btnEq.setForeground(Color.WHITE);
        btnEq.setFont(buttonFont);

        btn0 = new Button("0");
        btn0.setBounds(30, 520, 170, 70);
        btn0.setBackground(Color.WHITE);
        btn0.setFont(buttonFont);

        btnDot = new Button(".");
        btnDot.setBounds(210, 520, 80, 70);
        btnDot.setBackground(Color.WHITE);
        btnDot.setFont(buttonFont);

        btn0.addActionListener(this);
        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);
        btn5.addActionListener(this);
        btn6.addActionListener(this);
        btn7.addActionListener(this);
        btn8.addActionListener(this);
        btn9.addActionListener(this);
        btnDot.addActionListener(this);
        btnClear.addActionListener(this);
        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnDiv.addActionListener(this);
        btnMod.addActionListener(this);
        btnEq.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        add(display);
        add(btnClear);
        add(btnMod);
        add(btnDiv);
        add(btnMul);
        add(btn7);
        add(btn8);
        add(btn9);
        add(btn4);
        add(btn5);
        add(btn6);
        add(btn1);
        add(btn2);
        add(btn3);
        add(btn0);
        add(btnDot);
        add(btnAdd);
        add(btnSub);
        add(btnEq);

        setSize(420, 640);
        setLayout(null);
        setResizable(false);
        setTitle("Calculator");
        setBackground(new Color(35, 39, 52));
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        Button source = (Button) ae.getSource();
        String label = source.getLabel();

        if (source == btnClear) {
            firstOperand = 0;
            operator = "";
            currentNumber = "";
            afterEquals = false;
            display.setText("0");
            return;
        }

        if (source == btnEq) {
            if (operator.isEmpty() || currentNumber.isEmpty()) {
                return;
            }
            double secondOperand = Double.parseDouble(currentNumber);
            double result = calculate(firstOperand, secondOperand, operator);
            String resultText = formatNumber(result);
            display.setText(formatNumber(firstOperand) + operator + currentNumber + "=" + resultText);
            currentNumber = resultText;
            operator = "";
            afterEquals = true;
            return;
        }

        if (source == btnAdd || source == btnSub || source == btnMul || source == btnDiv || source == btnMod) {
            if (currentNumber.isEmpty() && !operator.isEmpty()) {
                operator = label;
                display.setText(formatNumber(firstOperand) + operator);
                return;
            }

            if (!currentNumber.isEmpty()) {
                if (!operator.isEmpty()) {
                    double secondOperand = Double.parseDouble(currentNumber);
                    firstOperand = calculate(firstOperand, secondOperand, operator);
                } else {
                    firstOperand = Double.parseDouble(currentNumber);
                }
            }
            operator = label;
            currentNumber = "";
            display.setText(formatNumber(firstOperand) + operator);
            afterEquals = false;
            return;
        }

        if (afterEquals) {
            currentNumber = "";
            operator = "";
            afterEquals = false;
        }

        if (label.equals(".")) {
            if (currentNumber.contains(".")) {
                return;
            }
            currentNumber = currentNumber.isEmpty() ? "0." : currentNumber + ".";
        } else {
            currentNumber = currentNumber.equals("0") ? label : currentNumber + label;
        }

        display.setText(operator.isEmpty() ? currentNumber : formatNumber(firstOperand) + operator + currentNumber);
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            case "%": return b != 0 ? a % b : 0;
            default: return b;
        }
    }

    private String formatNumber(double value) {
        return value % 1 == 0 ? String.valueOf((long) value) : String.valueOf(value);
    }

    public static void main(String[] args)
 {
       MyCalculator calc= new MyCalculator();
    
}
}
