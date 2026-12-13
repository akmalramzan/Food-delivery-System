// One food and how many of it
class OrderItem
{
	private Food food ;
	private int quantity ;

	public OrderItem(Food food, int quantity)
	{
		if(food == null)
		{
			throw new IllegalArgumentException("food can not be null!!");
		}
		if(quantity <= 0)
		{
			throw new IllegalArgumentException("quantity must be greater than zero!!");
		}
		this.food = food ;
		this.quantity = quantity ;
	}

	public Food getFood()
	{
		return this.food ;
	}

	public int getQuantity()
	{
		return this.quantity ;
	}

	public void addQuantity(int more)
	{
		if(more <= 0)
		{
			throw new IllegalArgumentException("quantity must be greater than zero!!");
		}
		this.quantity = this.quantity + more ;
	}

	// reduces the quantity by one (the order removes the line when only one is left)
	public void removeOne()
	{
		if(quantity <= 1)
		{
			throw new IllegalStateException("only one left, remove the item instead");
		}
		this.quantity = this.quantity - 1 ;
	}

	public double getSubtotal()
	{
		return food.getPrice() * quantity ;
	}
}