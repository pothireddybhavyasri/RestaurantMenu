import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RestaurantMenu extends JFrame implements ActionListener {

    // Quantity inputs
    JTextField qtyPizza, qtyBurger, qtyFries, qtyCoke;

    JButton btnBill;
    JLabel label;

    public RestaurantMenu() {

        setTitle("Restaurant Menu");
        setSize(400, 300);
        setLayout(new GridLayout(6, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        add(new JLabel("Item"));
        add(new JLabel("Quantity"));

        // Pizza
        add(new JLabel("Pizza (₹120):"));
        qtyPizza = new JTextField("0");
        add(qtyPizza);

        // Burger
        add(new JLabel("Burger (₹80):"));
        qtyBurger = new JTextField("0");
        add(qtyBurger);

        // Fries
        add(new JLabel("Fries (₹50):"));
        qtyFries = new JTextField("0");
        add(qtyFries);

        // Coke
        add(new JLabel("Coke (₹40):"));
        qtyCoke = new JTextField("0");
        add(qtyCoke);

        // Button
        btnBill = new JButton("Generate Bill");
        add(btnBill);

        // Result Label
        label = new JLabel("Total Bill: ₹0");
        add(label);

        btnBill.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int pizzaQty = Integer.parseInt(qtyPizza.getText());
        int burgerQty = Integer.parseInt(qtyBurger.getText());
        int friesQty = Integer.parseInt(qtyFries.getText());
        int cokeQty = Integer.parseInt(qtyCoke.getText());

        int total = (pizzaQty * 120) +
                (burgerQty * 80) +
                (friesQty * 50) +
                (cokeQty * 40);

        label.setText("Total Bill: ₹" + total);
    }

    public static void main(String[] args) {
        new RestaurantMenu();
    }
}
