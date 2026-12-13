import java.sql.*;

class DBConnection
{
	private static final String URL  = "jdbc:mysql://localhost:3306/foodapp";
	private static final String USER = "root";
	private static final String PASS = "PUT_YOUR_MYSQL_PASSWORD_HERE";

	public static Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(URL, USER, PASS);
	}
}-import java.sql.*;

class DBConnection
{
	private static final String URL  = "jdbc:mysql://localhost:3306/foodapp";
	private static final String USER = "root";
	private static final String PASS = "PUT_YOUR_MYSQL_PASSWORD_HERE";

	public static Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(URL, USER, PASS);
	}
}
