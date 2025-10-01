package soup_api_testing_;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

// testing SOUP API with xml response :::
/*
 * 1 create class 
 * 2 create function and add @Test 
 * 3 add base URI
 * 4 provide header and body 
 * 5 request POST
 * 
 * 
 * 
 * 
 * 
 */

public class testing1 {
	@Test
	public void getsoup() throws IOException {
	    File file = new File("add.xml");
	    FileInputStream fileinput = new FileInputStream(file);
	    String reqbody = IOUtils.toString(fileinput, "UTF-8");

	    RestAssured.baseURI = "http://www.dneonline.com/";

	    given()
	        .contentType("text/xml; charset=utf-8")
	        .accept(ContentType.XML)
	        // .header("SOAPAction", "http://tempuri.org/Add")
	        .body(reqbody)
	    .when()
	        .post("/calculator.asmx")
	    .then()
	        .statusCode(200)
	        .log().all()
	     .and().
	        body("//*:AddResult.text()",equalTo("15"));
	    
	}

}
