//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.net.URI;
import java.net.URL;
import java.util.List;
import org.testng.annotations.Test;

public class restAssured {


    @Test
    public void getPostComments() {
        try {
            URL url = (new URI("https://jsonplaceholder.typicode.com/posts/1/comments")).toURL();
            Response response = (Response)RestAssured.given().get(url);
            System.out.println("Status: " + response.getStatusLine());
            System.out.println("Comments for Post ID 1:");
            System.out.println(response.getBody().asPrettyString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void verifyAlbumTitleLength() {
        try {
            URL url = (new URI("https://jsonplaceholder.typicode.com/albums?userId=1")).toURL();
            Response response = (Response)RestAssured.given().get(url);
            System.out.println("Status: " + response.getStatusLine());

            for(Object title : response.jsonPath().getList("title")) {
                String titlee = title.toString();
                if (titlee.length() > 300) {
                    System.out.println("Title exceeds 300 characters: " + titlee);
                } else {
                    System.out.println("Valid title: " + titlee);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void createNewPost() {
        try {
            URL url = (new URI("https://jsonplaceholder.typicode.com/posts")).toURL();
            String requestBody = "{ \"userId\": 1, \"title\": \"Automation Test Post by ibrahem \", \"body\": \"This is a new post automated by Ibrahem.\" }";
            Response response = (Response)RestAssured.given().header("Content-Type", "application/json", new Object[0]).body(requestBody).post(url);
            System.out.println("Status: " + response.getStatusLine());
            System.out.println("Response Body:");
            System.out.println(response.getBody().asPrettyString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void printIncompleteTodos() {
        try {
            URL url = (new URI("https://jsonplaceholder.typicode.com/todos?userId=1")).toURL();
            Response response = (Response)RestAssured.given().get(url);
            System.out.println("Status: " + response.getStatusLine());
            List<Object> todos = response.jsonPath().getList("findAll { it.completed == false }.title");
            System.out.println("Incomplete TODOs for User 1:");

            for(Object todo : todos) {
                System.out.println("\ud83d\udfe1 " + String.valueOf(todo));
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
