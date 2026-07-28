import io.restassured.RestAssured;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanTest {

    @BeforeAll
    static void init() throws Exception {
        Properties props = new Properties();
        props.load(PostmanTest.class.getResourceAsStream("/datahelper"));
        RestAssured.baseURI = props.getProperty("base.uri");
    }

    @Test
    public void getRequestsSuccessfulCodeTest() {
        given().queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .header("Cookie", "__cf_bm=Q6rdDuWHYDZ91r4HnEGnQpdWLmyVIhrmqHaq8.XvVIg-1785196702.3823755-1.0.1.1-LDKOzV7ZwhsFElTNOW3urnqCWDtABcnvuQrNfii3CnoK8NqGwtKju_75m1_GT0Tyx.h0zyEAjzM4SOMorPGQOEMM28vkwL9rqf7LdHgAnqEWh9KmoWlSDaQudlZTJ6Bz; _cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3ADTAFs7W6qAgsLQOP4iiVSA4YAj_RS4nC.wVfUu7XtRachfs0bFJq7SFRisnedhCTcdUHhCPPz9d4")
                .when().get("/get")
                .then()
                .log().body().statusCode(HttpStatus.SC_OK)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

}
