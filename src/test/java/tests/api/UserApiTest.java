package tests.api;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.APIBase;
import io.restassured.response.Response;
import pojo.UsersList;

public class UserApiTest extends APIBase {

	@Test(groups = { "smoke", "regression" })
	public void getUser() {

		Response res = given().spec(requestSpec).when().get("api/users?page=2").then().statusCode(200).extract()
				.response();

		// get all the IDs
		List<Integer> ids = res.jsonPath().getList("data.id");
		for (int id : ids)
			System.out.print(id + " - ");

		// check if all ids are reqres ids

		// print the 3rd email
		System.out.println(res.jsonPath().getString("data[2].email"));

		// verify using POJO classes

		UsersList usersList = res.as(UsersList.class);
		Assert.assertEquals(usersList.getPage(), 2);

	}

	@Test(groups = { "regression" })
	public void checkIfAllEmailsHasSameDomain() {

		Response res = given().spec(requestSpec).when().get("api/users?page=2").then().statusCode(200).extract()
				.response();
		List<String> emails = res.jsonPath().getList("data.email");
		for (String email : emails)
			Assert.assertTrue(email.contains("@reqres.in"));

	}

	@Test(groups = { "regression" })
	public void verifyIfGetAPIReturnMoreThan2Items() {
		Response res = given().spec(requestSpec).when().get("api/users?page=2").then().statusCode(200).extract()
				.response();

		List<Object> details = res.jsonPath().getList("data");

		Assert.assertTrue(details.size() > 5);
	}

}
