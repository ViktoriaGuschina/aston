import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostmanTest {

    @BeforeAll
    static void init() throws Exception {
        Properties props = new Properties();
        props.load(PostmanTest.class.getResourceAsStream("/datahelper"));
        RestAssured.baseURI = props.getProperty("base.uri");
    }

    @Test
    public void getRequestSuccessfulCodeTest() {
        given().queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .header("Cookie", "__cf_bm=Q6rdDuWHYDZ91r4HnEGnQpdWLmyVIhrmqHaq8.XvVIg-1785196702.3823755-1.0.1.1-LDKOzV7ZwhsFElTNOW3urnqCWDtABcnvuQrNfii3CnoK8NqGwtKju_75m1_GT0Tyx.h0zyEAjzM4SOMorPGQOEMM28vkwL9rqf7LdHgAnqEWh9KmoWlSDaQudlZTJ6Bz; _cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3ADTAFs7W6qAgsLQOP4iiVSA4YAj_RS4nC.wVfUu7XtRachfs0bFJq7SFRisnedhCTcdUHhCPPz9d4")
                .when().get("/get")
                .then()
                .log().body().statusCode(HttpStatus.SC_OK)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("args.size()", equalTo(2))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    public void postRawTextlCode200Test() {
        String requestBody = "This is expected to be sent back as part of response body.";

        given()
                .contentType("text/plain")
                .body(requestBody)
                .header("Cookie", "__cf_bm=fk5GM_AsYHFb711gb4P11kJq9Oe8EjnhiAj0zIc_f7s-1785245589.9162211-1.0.1.1-IPAouT7zvAwxstyXOQG9pjr1g4qDLb4y6CCT9PE5SdtCwV6nynSD4Ev4.2Du4tPLubYT2DvxIEKqYMuYGlLbniY9OpaQLbNgcDxh2JF0u5gi_tKTYURJyAXcOWLB77Kh; _cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3Ag9iusY5XIzmONvf_DrVzdwkP-w1F0POb.skdwOzxgfU5W7iMudMLD4s9xU1fbhbKQIHXSBfmixN8")
                .when()
                .post("/post")
                .then().log().body()
                .statusCode(HttpStatus.SC_OK)
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("data", equalTo(requestBody))
                .body("headers.content-type", equalTo("text/plain; charset=ISO-8859-1"))
                .body("headers.content-length", equalTo(String.valueOf(requestBody.length())));
    }

    @Test
    public void postFormDataCodeTest() {
        Map<String, String> formData = new HashMap<>();
        formData.put("foo1", "bar1");
        formData.put("foo2", "bar2");

        given()
                .contentType("application/x-www-form-urlencoded")
                .formParams(formData)
                .when()
                .post("/post")
                .then()
                .log().ifValidationFails()
                .statusCode(HttpStatus.SC_OK)
                .contentType(ContentType.JSON)
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("data", equalTo(""))
                .body("args", equalTo(new HashMap<String, String>()))
                .body("files", equalTo(new HashMap<String, String>()))
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("form.size()", equalTo(2))
                .body("json.foo1", equalTo("bar1"))
                .body("json.foo2", equalTo("bar2"))
                .body("json.size()", equalTo(2))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.content-type", equalTo("application/x-www-form-urlencoded"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.content-length", equalTo("19"))
                .body("headers.cookie", notNullValue())
                .body("headers", hasKey("postman-token"))
                .body("headers", hasKey("accept-encoding"))
                .body("keySet().size()", equalTo(7))
                .body("keySet()", hasItems("args", "data", "files", "form", "headers", "json", "url"));
    }

    @Test
    public void putRequestCode200Test() {
        String requestBody = "This is expected to be sent back as part of response body.";
        given()
                .contentType("text/plain; charset=ISO-8859-1")
                .body(requestBody)
                .header("Cookie", "_cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3A1MysKz-lNZTfo06ebAVBGpPg6khTvpzS.qDubkRkrpHcjYWqDbrBRdh5rC%2BxvjawQokGGjVPAvwQ")
                .when().put("/put")
                .then().log().body()
                .statusCode(HttpStatus.SC_OK)
                .body("url", equalTo("https://postman-echo.com/put"))
                .body("headers.content-type", equalTo("text/plain; charset=ISO-8859-1"))
                .body("data", equalTo(requestBody))
                .body("json", nullValue()).body("headers.host", equalTo("postman-echo.com"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.accept-encoding", anyOf(
                        equalTo("gzip, br"),
                        equalTo("gzip, deflate, br"),
                        equalTo("gzip, deflate")
                ))
                .body("headers.content-type", equalTo("text/plain; charset=ISO-8859-1"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("headers.content-length", equalTo(String.valueOf(requestBody.length())))
                .body("headers.cookie", notNullValue());
    }

    @Test
    public void patchRequestCode200Test() {
        String requestBody = "This is expected to be sent back as part of response body.";
        given()
                .contentType("text/plain; charset=ISO-8859-1")
                .body(requestBody)
                .header("Cookie", "_cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3A1MysKz-lNZTfo06ebAVBGpPg6khTvpzS.qDubkRkrpHcjYWqDbrBRdh5rC%2BxvjawQokGGjVPAvwQ")
                .when()
                .patch("/patch")
                .then().log().body()
                .statusCode(HttpStatus.SC_OK)
                .contentType(ContentType.JSON)
                .body("url", equalTo("https://postman-echo.com/patch"))
                .body("headers.content-type", equalTo("text/plain; charset=ISO-8859-1"))
                .body("data", equalTo(requestBody))
                .body("headers.content-length", equalTo(String.valueOf(requestBody.length())))
                .body("json", nullValue())
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.accept-encoding", anyOf(
                        equalTo("gzip, br"),
                        equalTo("gzip, deflate, br"),
                        equalTo("gzip, deflate")
                ))
                .body("headers.cookie", notNullValue());
    }

    @Test
    public void deleteRequestCode200Test() {
        String requestBody = "This is expected to be sent back as part of response body.";
        given()
                .contentType("text/plain; charset=ISO-8859-1")
                .body(requestBody)
                .header("Cookie", "__cf_bm=BVjPGm1Jui2fEr01QJOPercp_gF6RKFhwGSrslLRZZ4-1785262666.2553232-1.0.1.1-cg2PRjRta6jL_S6zisdAkytDTlay5rim.WQZgogENU2hFNpInvmBi3o2DOBtctBAZTKIsxrSXVbgv7mqfnPXFdMvIFgra9_dVJ_gQ5ozh6Y6Dp5bGA8vAXrieR5UPMve; _cfuvid=bxB5mLiKOW6F.A7bS0Uq2_nN6gRabVtZXGFxzi.4JgQ-1785196702.3823755-1.0.1.1-VI1eWAeVQSTiblKgCnxlS9W5mxAbvdOYY7ZqmP2.XI4; sails.sid=s%3ApGts7Dw7JkNPSvOGFhM9mp0XNBqqMQfq.m28cVYIjEyMwGsWH3r0L%2FWQ8Acr%2Bq1siyq7Smg6PtiY")
                .when()
                .delete("/delete")
                .then().log().body()
                .statusCode(HttpStatus.SC_OK)
                .body("url", equalTo("https://postman-echo.com/delete"))
                .body("headers.content-type", equalTo("text/plain; charset=ISO-8859-1"))
                .body("data", equalTo(requestBody));
    }
}
