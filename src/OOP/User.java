package OOP;

public class User {

	public static void main(String[] args) {
		
		UserCheck u = new UserCheck("Prasad@1234");
		

	}

}
class UserCheck
{
	String user;

	public UserCheck(String user) {
		super();
		this.user = user;
		
		if(user.length()>8)
		{
		
				if(user.contains("@")|| user.contains("&") || user.contains("#"))
				{
					if(!user.equals(user.toLowerCase())&& !user.equals(user.toUpperCase()))
					{
						System.out.println(user);
					}
					else {
						System.out.println("UserName should carry at least one Upper Case like A");
					}
				}
				else {
					System.out.println("Username Should carry at least one Special character like @");
				}
		}
		else {
			System.out.println("Username Must be Greater than 8 Characters");
		}
	}
	
	
	
	
}