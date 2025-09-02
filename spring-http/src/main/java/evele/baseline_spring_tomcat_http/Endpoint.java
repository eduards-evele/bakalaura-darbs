package evele.baseline_spring_tomcat_http;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.http.MediaType;

@RestController
public class Endpoint {

     @Autowired
    private HttpClient httpClient;



    @GetMapping("/")
    public String endpoint() throws Exception {
    HttpRequest request = HttpRequest.newBuilder() 
                .uri(URI.create("http://localhost:3000/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        return response.body();
        
    }


}
