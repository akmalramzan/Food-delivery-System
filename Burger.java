// A burger is a Food with a size
class Burger extends Food
{
	private String size ;

	public Burger(int id, String name, double price, String size)
	{
		super(id, name, price);
		if(size == null)
		{
			throw new IllegalArgumentException("size can not be null!!");
		}
		if(size.isEmpty())
		{
			throw new IllegalArgumentException("size can not be empty!!");
		}
		this.size = size ;
	}

	public String getSize()
	{
		return this.size ;
	}

	public void prepare()
	{
		System.out.println("Grilling burger");
	}

	public String getDetails()
	{
		return "Size: " + size ;
	}
}