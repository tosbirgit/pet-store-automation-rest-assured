package api.endpoint;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import api.payload.User;
//userendpoints.java
//Created for perform of create read update delete request(CRUD)
public class Userendpoints2 
{

	public static Response createUser(User payload)
	{
		
		Response response = given()       //Response type variable response
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(Routes.post_url);
		return response;
		
	}
	
	
	
	public static Response readuser(String username)
	{
		
		Response response = given()
        .pathParam("username", username) //Here pathparam is being created with the name of username

		
		.when()
		.get(Routes.get_url);
		return response;
		
	}
	
	public static Response updateuser(String username,User paylaod)
	{
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", username)
		.body(paylaod)
		
		.when()
		.put(Routes.update_url);
		return response;
		
	}
	
	public static Response deleteuser(String username)
	{
		
		Response response = given()
		                       .pathParam("username", username)
		
		
		.when()
		.delete(Routes.delete_url);
		return response;
		
	}
	
}
