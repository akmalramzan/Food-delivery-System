import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

// The menu screen: shows foods, their details, the cart and places the order
class MenuPage extends JFrame
{
	// Sunset Spice colours
	private static final Color BACKGROUND_COLOR = new Color(255, 244, 230);
	private static final Color HEADER_COLOR = new Color(194, 65, 12);
	private static final Color BUTTON_COLOR = new Color(55, 65, 81);
	private static final Color BUTTON_HOVER = new Color(75, 85, 99);
	private static final Color MAIN_COLOR = new Color(31, 41, 55);
	private static final Color MAIN_HOVER = new Color(55, 65, 81);

	private ArrayList<Food> foods = new ArrayList<Food>();
	private Order order = new Order();
	private double deliveryFee = 50;

	private DefaultListModel<String> listModel = new DefaultListModel<String>();
	private JList<String> foodList = new JList<String>(listModel);
	// starts at 0 so the customer must choose a quantity
	private JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(0, 0, 50, 1));
	private JLabel detailsLabel = new JLabel("Select a food to see details");
	private DefaultListModel<String> cartModel = new DefaultListModel<String>();
	private JList<String> cartList = new JList<String>(cartModel);
	private JLabel totalLabel = new JLabel("Total: 0.0");

	public MenuPage()
	{
		setTitle("Food Menu");
		setSize(1000, 520);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10, 10));
		getContentPane().setBackground(BACKGROUND_COLOR);

		// sample foods (the database will replace these later)
		foods.add(new Burger(1, "Chicken Burger", 650, "large"));
		foods.add(new Burger(2, "Cheese Burger", 750, "medium"));
		foods.add(new Burger(3, "Beef Burger", 850, "large"));
		foods.add(new Pizza(4, "Chicken Pizza", 1800, "thin"));
		foods.add(new Pizza(5, "Veggie Pizza", 1500, "thick"));
		foods.add(new Drink(6, "Cola", 200, "500ml"));
		foods.add(new Drink(7, "Fresh Lime Juice", 300, "350ml"));

		for(Food f : foods)
		{
			listModel.addElement(f.getName() + "  -  " + f.getPrice());
		}

		// top title
		JLabel title = new JLabel("Our Menu", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));
		title.setOpaque(true);
		title.setBackground(HEADER_COLOR);
		title.setForeground(Color.WHITE);
		title.setPreferredSize(new Dimension(100, 56));
		add(title, BorderLayout.NORTH);

		// left: food list
		foodList.setFont(new Font("Arial", Font.PLAIN, 16));
		foodList.setSelectionBackground(HEADER_COLOR);
		foodList.setSelectionForeground(Color.WHITE);
		foodList.addListSelectionListener(e ->
		{
			if(!e.getValueIsAdjusting())
			{
				// a new food needs a new quantity choice
				quantitySpinner.setValue(0);
				showDetails();
			}
		});
		JScrollPane listScroll = new JScrollPane(foodList);
		listScroll.setPreferredSize(new Dimension(300, 100));
		add(listScroll, BorderLayout.WEST);

		// centre: details on top, cart below
		detailsLabel.setFont(new Font("Arial", Font.PLAIN, 16));
		detailsLabel.setOpaque(true);
		detailsLabel.setBackground(Color.WHITE);
		detailsLabel.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(4, 0, 0, 0, HEADER_COLOR),
				BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		detailsLabel.setPreferredSize(new Dimension(100, 100));

		cartList.setFont(new Font("Arial", Font.PLAIN, 16));
		cartList.setSelectionBackground(HEADER_COLOR);
		cartList.setSelectionForeground(Color.WHITE);

		JPanel centre = new JPanel(new BorderLayout(0, 10));
		centre.setBackground(BACKGROUND_COLOR);
		centre.add(detailsLabel, BorderLayout.NORTH);
		centre.add(new JScrollPane(cartList), BorderLayout.CENTER);
		add(centre, BorderLayout.CENTER);
		
		// bottom: quantity, buttons, total
		JPanel bottom = new JPanel();
		bottom.setBackground(BACKGROUND_COLOR);
		JButton addButton = new JButton("Add to Order");
		JButton removeButton = new JButton("Remove One");
		JButton clearButton = new JButton("Clear Cart");
		JButton placeButton = new JButton("Place Order");
		styleButton(addButton, BUTTON_COLOR, BUTTON_HOVER);
		styleButton(removeButton, BUTTON_COLOR, BUTTON_HOVER);
		styleButton(clearButton, BUTTON_COLOR, BUTTON_HOVER);
		styleButton(placeButton, MAIN_COLOR, MAIN_HOVER);
		bottom.add(new JLabel("Quantity:"));
		bottom.add(quantitySpinner);
		bottom.add(addButton);
		bottom.add(removeButton);
		bottom.add(clearButton);
		bottom.add(placeButton);
		bottom.add(totalLabel);
		add(bottom, BorderLayout.SOUTH);

		addButton.addActionListener(e -> addToOrder());
		removeButton.addActionListener(e -> removeOne());
		clearButton.addActionListener(e -> clearCart());
		placeButton.addActionListener(e -> placeOrder());
	}

	// gives a button its colour and changes the colour when the mouse is over it
	private void styleButton(JButton button, Color normal, Color hover)
	{
		button.setBackground(normal);
		button.setForeground(Color.WHITE);
		button.setFont(new Font("Arial", Font.BOLD, 14));
		button.setOpaque(true);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
		button.setCursor(new Cursor(Cursor.HAND_CURSOR));
		button.addMouseListener(new MouseAdapter()
		{
			public void mouseEntered(MouseEvent e)
			{
				button.setBackground(hover);
			}
			public void mouseExited(MouseEvent e)
			{
				button.setBackground(normal);
			}
		});
	}

	// shows the details of the selected food (each food gives its own details)
	private void showDetails()
	{
		int index = foodList.getSelectedIndex();
		if(index == -1)
		{
			detailsLabel.setText("Select a food to see details");
			return;
		}
		Food f = foods.get(index);
		detailsLabel.setText("<html><b>" + f.getName() + "</b><br>Price: "
				+ f.getPrice() + "<br>" + f.getDetails() + "</html>");
	}

	// runs when Add to Order is clicked
	private void addToOrder()
	{
		int index = foodList.getSelectedIndex();
		if(index == -1)
		{
			JOptionPane.showMessageDialog(this, "Please select a food first");
			return;
		}
		try
		{
			int qty = (Integer) quantitySpinner.getValue();
			if(qty == 0)
			{
				JOptionPane.showMessageDialog(this, "Please choose a quantity first");
				return;
			}
			order.addItem(foods.get(index), qty);
			refreshCart();
			quantitySpinner.setValue(0);
		}
		catch(IllegalArgumentException ex)
		{
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	// runs when Remove One is clicked
	private void removeOne()
	{
		int index = cartList.getSelectedIndex();
		if(index == -1)
		{
			JOptionPane.showMessageDialog(this, "Select an item in the cart first");
			return;
		}
		order.removeOne(order.getItems().get(index).getFood());
		refreshCart();
	}

	// runs when Clear Cart is clicked
	private void clearCart()
	{
		order = new Order();
		refreshCart();
	}

	// runs when Place Order is clicked
	private void placeOrder()
	{
		if(order.getItems().isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Your cart is empty");
			return;
		}
		JOptionPane.showMessageDialog(this, "Order placed! Total: " + order.getTotal(deliveryFee));
		order = new Order();
		refreshCart();
	}

	// redraws the cart text and the total
	private void refreshCart()
	{
		cartModel.clear();
		for(OrderItem item : order.getItems())
		{
			cartModel.addElement(item.getFood().getName()
				+ "  x " + item.getQuantity()
				+ "  =  " + item.getSubtotal());
		}

		if(order.getItems().isEmpty())
		{
			totalLabel.setText("Total: 0.0");
		}
		else
		{
			totalLabel.setText("Total (with delivery " + deliveryFee + "): " + order.getTotal(deliveryFee));
		}
	}
}
