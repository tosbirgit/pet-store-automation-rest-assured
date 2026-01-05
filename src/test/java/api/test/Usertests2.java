package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.endpoint.Userendpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class Usertests2 
{
	
	Faker faker;
	User userpayload;
	@BeforeClass
public void setupdata()            //This set up method creates data 
{
	
		faker = new Faker();
		userpayload = new User();
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().firstName());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());		
}
	
	@Test (priority=1)
	public void testpostuser()
	{
		Response response =Userendpoints2.createUser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test (priority=2)
	public void testGetUserByName()
	{
		Response response = Userendpoints2.readuser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	
	@Test(priority=3)
	public void testUpdateUserByName()
	{
		//Updating user using Payload as this post request
		
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response =Userendpoints2.updateuser(this.userpayload.getUsername(),userpayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		//Checking the data after update
		Response responseAfterUpdate = Userendpoints2.readuser(this.userpayload.getUsername());
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
		
		
	}
	@Test(priority=4)
	public void testDeleteUserByname()
	{
		Response response=Userendpoints2.deleteuser(this.userpayload.getUsername());
		Assert.assertEquals(response.getStatusCode(),200);
		
		
	}
	
}
