// Holds the stored username and password and checks a login
class User1
{
	private String username ;
	private String password ;

	public User1(String username, String password)
	{
		if(username == null || username.isEmpty())
		{
			throw new IllegalArgumentException("username can not be empty!!");
		}
		if(password == null || password.isEmpty())
		{
			throw new IllegalArgumentException("password can not be empty!!");
		}
		this.username = username ;
		this.password = password ;
	}

	// true only when both typed values match the stored ones
	public boolean checkLogin(String typedName, String typedPass)
	{
		if(typedName == null || typedPass == null)
		{
			return false ;
		}
		return username.equals(typedName) && password.equals(typedPass);
	}
}
