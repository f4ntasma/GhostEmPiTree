package logic;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class Service {
    private static final String key="AQUI_TU_API_WE";
    private static final String baseUrl="https://www.googleapis.com/youtube/v3/search";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public Service() {
        this.httpClient = HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(10)).build();
        this.objectMapper = new ObjectMapper();
    }

    public String getVideo(String query) throws Exception{
        String encodQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String url = String.format("%s?part=snippet&maxResults=1&type=video&q=%s&key=%s", baseUrl, encodQuery, key);
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200){
            throw new RuntimeException("Api Error x_x , " + response.statusCode() + ": " + response.body());
        }
        return extract(response.body());
    }

    private String extract(String jBody) throws Exception{
        JsonNode suNode = objectMapper.readTree(jBody);
        JsonNode items = suNode.path("items");

        if (items.isArray() && !items.isEmpty()){
            return items.get(0).path("id").path("videoId").asText();
        }else{
            throw new RuntimeException("404 - Not found");
        }
    }
}
