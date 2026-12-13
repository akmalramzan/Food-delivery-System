import java.sql.*;
import java.util.ArrayList;

class FoodDAO
{
	public ArrayList<Food> getAllFoods() throws SQLException
	{
		ArrayList<Food> foods = new ArrayList<Food>();
		String sql = "SELECT id, name, price, type, extra FROM foods";

		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery())
		{
			while(rs.next())
			{
				int id = rs.getInt("id");
				String name = rs.getString("name");
				double price = rs.getDouble("price");
				String type = rs.getString("type");
				String extra = rs.getString("extra");

				if(type.equals("Burger"))      foods.add(new Burger(id, name, price, extra));
				else if(type.equals("Pizza"))  foods.add(new Pizza(id, name, price, extra));
				else if(type.equals("Drink"))  foods.add(new Drink(id, name, price, extra));
			}
		}
		return foods;
	}
}
