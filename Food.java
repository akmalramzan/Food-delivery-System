// Parent of all foods. Nobody can make a plain Food, only a Burger, Pizza or Drink
abstract class Food
{
	private int foodID ;
	private String foodName ;
	private double price ;

	public Food(int id, String name, double price)
	{
		if(name == null)
		{
			throw new IllegalArgumentException("name can not be null!!");
		}
		if(name.isEmpty())
		{
			throw new IllegalArgumentException("name can not be empty!!");
		}
		if(price < 0)
		{
			throw new IllegalArgumentException("price can not be negative!!");
		}
		this.foodID = id ;
		this.foodName = name ;
		this.price = price ;
	}

	public int getID()
	{
		return this.foodID ;
	}
	public String getName()
	{
		return this.foodName ;
	}
	public double getPrice()
	{
		return this.price ;
	}

	// every child must write its own version of these two
	public abstract void prepare();
	public abstract String getDetails();
}