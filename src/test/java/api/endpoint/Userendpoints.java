package api.endpoint;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import api.payload.User;
//userendpoints.java
//Created for perform of create read update delete request(CRUD)
public class Userendpoints
{
	
	//Aditional method created for the getting URL's from properties file
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes"); //load properties file
		return routes;
		
	}
	
	
	
	
	
	
	

	public static Response createUser(User payload)
	{
		String post_url= getURL().getString("post_url"); // added for properties files
		
		Response response = given()       //Response type variable response
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(post_url);
		return response;
		
	}
	
	
	
	public static Response readuser(String username)
	{
		String get_url= getURL().getString("get_url");
		
		Response response = given()
        .pathParam("username", username) //Here pathparam is being created with the name of username

		
		.when()
		.get(get_url);
		return response;
		
	}
	
	public static Response updateuser(String username,User paylaod)
	{
		
		String update_url= getURL().getString("update_url");
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", username)
		.body(paylaod)
		
		.when()
		.put(update_url);
		return response;
		
	}
	
	public static Response deleteuser(String username)
	{
		
		String delete_url= getURL().getString("delete_url");
		
		Response response = given()
		                       .pathParam("username", username)
		
		
		.when()
		.delete(delete_url);
		return response;
		
	}
	
}
