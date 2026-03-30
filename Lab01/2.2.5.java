import javax.swing.JOptionPane;
public class CalculateTwoNumbers {
    public static void main(String[] args) {
        String strNum1, strNum2;
        String strNotification = "Results:\n";
        strNum1 = JOptionPane.showInputDialog(null, 
            "Please input the first number: ", "Input the first number",
            JOptionPane.INFORMATION_MESSAGE);
        strNum2 = JOptionPane.showInputDialog(null, 
            "Please input the second number: ", "Input the second number",
            JOptionPane.INFORMATION_MESSAGE);
        double num1 = Double.parseDouble(strNum1);
        double num2 = Double.parseDouble(strNum2);
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        strNotification += num1 + " + " + num2 + " = " + sum + "\n";
        strNotification += num1 + " - " + num2 + " = " + difference + "\n";
        strNotification += num1 + " * " + num2 + " = " + product + "\n";
        if (num2 != 0) {
            double quotient = num1 / num2;
            strNotification += num1 + " / " + num2 + " = " + quotient;
        } else {
            strNotification += "Cannot perform division because the divisor is zero!";
        }
        JOptionPane.showMessageDialog(null, strNotification,
            "Show two numbers", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}
