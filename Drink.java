// A drink is a Food with a volume
class Drink extends Food
{
	private String volume ;

	public Drink(int id, String name, double price, String volume)
	{
		super(id, name, price);
		if(volume == null)
		{
			throw new IllegalArgumentException("volume can not be null!!");
		}
		if(volume.isEmpty())
		{
			throw new IllegalArgumentException("volume can not be empty!!");
		}
		this.volume = volume ;
	}

	public String getVolume()
	{
		return this.volume ;
	}

	public void prepare()
	{
		System.out.println("Pouring a cold drink");
	}

	public String getDetails()
	{
		return "Volume: " + volume ;
	}
}