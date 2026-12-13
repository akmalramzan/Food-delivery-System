import javax.swing.*;
import java.awt.*;

// The login screen. A correct login opens the menu page
class LoginPage extends JFrame
{
	// Sunset Spice colours
	private static final Color BACKGROUND_COLOR = new Color(255, 244, 230);
	private static final Color HEADER_COLOR = new Color(194, 65, 12);
	private static final Color MAIN_COLOR = new Color(31, 41, 55);
	private static final Color MAIN_HOVER = new Color(55, 65, 81);

	private User1 user = new User1("admin", "1234");
	private JTextField usernameField = new JTextField(15);
	private JPasswordField passwordField = new JPasswordField(15);

	public LoginPage()
	{
		setTitle("Login");
		setSize(400, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		// top title
		JLabel title = new JLabel("Food Delivery Login", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 22));
		title.setOpaque(true);
		title.setBackground(HEADER_COLOR);
		title.setForeground(Color.WHITE);
		title.setPreferredSize(new Dimension(100, 56));
		add(title, BorderLayout.NORTH);

		// centre: labels and text boxes
		JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
		form.setBackground(BACKGROUND_COLOR);
		form.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
		form.add(new JLabel("Username:"));
		form.add(usernameField);
		form.add(new JLabel("Password:"));
		form.add(passwordField);
		add(form, BorderLayout.CENTER);

		// bottom: login button (the one main action)
		JButton loginButton = new JButton("Login");
		loginButton.setBackground(MAIN_COLOR);
		loginButton.setForeground(Color.WHITE);
		loginButton.setFont(new Font("Arial", Font.BOLD, 14));
		loginButton.setOpaque(true);
		loginButton.setBorderPainted(false);
		loginButton.setFocusPainted(false);
		loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		loginButton.addMouseListener(new java.awt.event.MouseAdapter()
		{
			public void mouseEntered(java.awt.event.MouseEvent e)
			{
				loginButton.setBackground(MAIN_HOVER);
			}
			public void mouseExited(java.awt.event.MouseEvent e)
			{
				loginButton.setBackground(MAIN_COLOR);
			}
		});

		JPanel bottom = new JPanel();
		bottom.setBackground(BACKGROUND_COLOR);
		bottom.add(loginButton);
		add(bottom, BorderLayout.SOUTH);

		loginButton.addActionListener(e -> doLogin());
	}

	// runs when Login is clicked
	private void doLogin()
	{
		String name = usernameField.getText().trim();
		String pass = new String(passwordField.getPassword());

		if(name.isEmpty() || pass.isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Enter username and password");
			return;
		}
		if(user.checkLogin(name, pass))
		{
			dispose();
			new MenuPage().setVisible(true);
		}
		else
		{
			JOptionPane.showMessageDialog(this, "Wrong username or password");
			passwordField.setText("");
		}
	}
}
