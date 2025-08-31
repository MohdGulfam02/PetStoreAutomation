package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPointsUsingProperties;
import api.payload.User;
import io.restassured.response.Response;

public class UserTestsProperties {
	
	Faker faker;
	User userPayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority = 1)
	public void testPostUser() throws InterruptedException{
		
		logger.info("*************** Creating user ********************");
		Response response  = UserEndPointsUsingProperties.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		Thread.sleep(3000);
		logger.info("************** User is Created ********************");
	}
	
	
	@Test(priority = 2)
	public void testGetUserByName() throws InterruptedException {
		
		logger.info("*************** Reading user info ********************");
		
		System.out.println("Fetching user with username: " + userPayload.getUsername());
		Thread.sleep(3000);
		
		Response response =	UserEndPointsUsingProperties.readUser(userPayload.getUsername());
		response.then().log().all();
		
		System.out.println("Whether name is same or not : "+userPayload.getUsername().equals(response.jsonPath().getString("username")));
		
		System.out.println("code is :"+response.getStatusCode());
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*************** User info is displayed ********************");
	
	}
	
	
	@Test(priority = 3)
	public void testUpdateUserByName() throws InterruptedException {
		
		logger.info("*************** Updating user ********************");
		
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		System.out.println("Updated user with new email address: " + userPayload.getEmail());
		
		Response response = UserEndPointsUsingProperties.updateUser(userPayload.getUsername(), userPayload);
		response.then().log().body();
		Thread.sleep(2000);
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*************** User is updated ********************");
		
	}
	
	@Test(priority = 4, dependsOnMethods = "testGetUserByName")
	public void testDeleteUserByName() throws InterruptedException {
		
		logger.info("*************** Deleting user ********************");
		System.out.println("Deleting user with username: " + userPayload.getUsername());
		
		Response response = UserEndPointsUsingProperties.deleteUser(userPayload.getUsername());
		response.then().log().all();
		Thread.sleep(2000);
		System.out.println("code is :"+response.getStatusCode());
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("*************** User is deleted ********************");
		
	}

}
