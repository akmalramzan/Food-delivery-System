// A pizza is a Food with a crust
class Pizza extends Food
{
	private String crust ;

	public Pizza(int id, String name, double price, String crust)
	{
		super(id, name, price);
		if(crust == null)
		{
			throw new IllegalArgumentException("crust can not be null!!");
		}
		if(crust.isEmpty())
		{
			throw new IllegalArgumentException("crust can not be empty!!");
		}
		this.crust = crust ;
	}

	public String getCrust()
	{
		return this.crust ;
	}

	public void prepare()
	{
		System.out.println("Baking pizza in the oven");
	}

	public String getDetails()
	{
		return "Crust: " + crust ;
	}
}