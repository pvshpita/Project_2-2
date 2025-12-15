import java.awt.*;
import javax.swing.*;

public class CoffeeCornerUI extends JFrame {

    private JComboBox<MenuItem> drinkBox;
    private JRadioButton icedYes, icedNo;
    private JRadioButton sugarYes, sugarNo;
    private JRadioButton here, takeaway;

    private JCheckBox caramel, chocolate, milk, foam, ice;
    private JTextField specialRequestField;
    private JTextArea outputArea;

    public CoffeeCornerUI() {
        setTitle("Java Coffee Corner");
        setSize(550, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        MenuItem[] drinks = {
                new MenuItem("Espresso", 150),
                new MenuItem("Americano", 180),
                new MenuItem("Cappuccino", 220),
                new MenuItem("Latte", 250),
                new MenuItem("Affogato", 290),
                new MenuItem("Macchiato", 250)
        };

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

        JPanel drinkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        drinkPanel.setBorder(BorderFactory.createTitledBorder("Drink"));
        drinkBox = new JComboBox<>(drinks);
        drinkPanel.add(drinkBox);

        JPanel optionPanel = new JPanel(new GridLayout(3, 2));
        optionPanel.setBorder(BorderFactory.createTitledBorder("Options"));

        icedYes = new JRadioButton("Iced (+30)");
        icedNo = new JRadioButton("Hot");
        ButtonGroup icedGroup = new ButtonGroup();
        icedGroup.add(icedYes);
        icedGroup.add(icedNo);
        icedNo.setSelected(true);

        sugarYes = new JRadioButton("Sugar");
        sugarNo = new JRadioButton("No Sugar");
        ButtonGroup sugarGroup = new ButtonGroup();
        sugarGroup.add(sugarYes);
        sugarGroup.add(sugarNo);
        sugarYes.setSelected(true);

        here = new JRadioButton("For Here");
        takeaway = new JRadioButton("Takeaway (+20)");
        ButtonGroup placeGroup = new ButtonGroup();
        placeGroup.add(here);
        placeGroup.add(takeaway);
        here.setSelected(true);

        optionPanel.add(icedYes);
        optionPanel.add(icedNo);
        optionPanel.add(sugarYes);
        optionPanel.add(sugarNo);
        optionPanel.add(here);
        optionPanel.add(takeaway);

        JPanel addonPanel = new JPanel(new GridLayout(5, 1));
        addonPanel.setBorder(BorderFactory.createTitledBorder("Add-ons"));

        caramel = new JCheckBox("Caramel Drizzle (+30)");
        chocolate = new JCheckBox("Crushed Chocolate (+30)");
        milk = new JCheckBox("Extra Milk (+20)");
        foam = new JCheckBox("Extra Foam (+20)");
        ice = new JCheckBox("Extra Ice (+10)");

        addonPanel.add(caramel);
        addonPanel.add(chocolate);
        addonPanel.add(milk);
        addonPanel.add(foam);
        addonPanel.add(ice);

        JPanel requestPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        requestPanel.setBorder(BorderFactory.createTitledBorder("Special Request (+20)"));
        specialRequestField = new JTextField(20);
        requestPanel.add(specialRequestField);

        JButton orderBtn = new JButton("Place Order");
        orderBtn.addActionListener(e -> placeOrder());

        outputArea = new JTextArea(6, 30);
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Order Summary"));

        main.add(drinkPanel);
        main.add(optionPanel);
        main.add(addonPanel);
        main.add(requestPanel);
        main.add(orderBtn);

        add(main, BorderLayout.CENTER);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);
    }

    private void placeOrder() {
        MenuItem item = (MenuItem) drinkBox.getSelectedItem();
        Coffee coffee = new Coffee(item.name, item.price);

        coffee.setIced(icedYes.isSelected());
        coffee.setSugar(sugarYes.isSelected());
        coffee.setTakeaway(takeaway.isSelected());

        if (caramel.isSelected()) coffee.addAddOn("Caramel Drizzle", 30);
        if (chocolate.isSelected()) coffee.addAddOn("Crushed Chocolate", 30);
        if (milk.isSelected()) coffee.addAddOn("Extra Milk", 20);
        if (foam.isSelected()) coffee.addAddOn("Extra Foam", 20);
        if (ice.isSelected()) coffee.addAddOn("Extra Ice", 10);

        coffee.setSpecialRequest(specialRequestField.getText());
        outputArea.setText(coffee.getSummary());
    }
}
