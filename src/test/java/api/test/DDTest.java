package api.test;



import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoint.Userendpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTest 

{
	
	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	public void testPostUser(String userid,String username,String fname,String lname,String email,String pwd,String ph)
	{
		User userpayload = new User();
		userpayload.setId(Integer.parseInt(userid));
		userpayload.setUsername(username);
		userpayload.setFirstName(fname);
		userpayload.setLastName(lname);
		userpayload.setEmail(email);
		userpayload.setPassword(pwd);
		userpayload.setPhone(ph);
		
		
		Response response =Userendpoints.createUser(userpayload);
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}

	
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void testdeleteuserbyname(String username)
	{
		Response response =Userendpoints.deleteuser(username);
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
}
