import java.util.ArrayList;

// The cart: a list of order items
class Order
{
	private ArrayList<OrderItem> items = new ArrayList<OrderItem>();

	public void addItem(Food food, int quantity)
	{
		if(food == null)
		{
			throw new IllegalArgumentException("food can not be null!!");
		}
		for(OrderItem item : items)
		{
			if(item.getFood().getID() == food.getID())
			{
				item.addQuantity(quantity);
				return ;
			}
		}
		items.add(new OrderItem(food, quantity));
	}

	// removes one of this food. If only one is left, the whole line goes
	public void removeOne(Food food)
	{
		if(food == null)
		{
			throw new IllegalArgumentException("food can not be null!!");
		}
		for(int i = 0; i < items.size(); i++)
		{
			OrderItem item = items.get(i);
			if(item.getFood().getID() == food.getID())
			{
				if(item.getQuantity() > 1)
				{
					item.removeOne();
				}
				else
				{
					items.remove(i);
				}
				return ;
			}
		}
	}

	public ArrayList<OrderItem> getItems()
	{
		return items ;
	}

	public double getTotal()
	{
		double total = 0 ;
		for(OrderItem item : items)
		{
			total = total + item.getSubtotal();
		}
		return total ;
	}

	public double getTotal(double deliveryFee)
	{
		if(deliveryFee < 0)
		{
			throw new IllegalArgumentException("delivery fee can not be negative!!");
		}
		return getTotal() + deliveryFee ;
	}
}