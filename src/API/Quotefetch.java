package API;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;


public class Quotefetch {
    private final String symbol;

    public Quotefetch(String symbol){
        this.symbol = symbol;
    }
    public Map<String, Double> QuoteReturn() throws IOException, InterruptedException {
        String API = "";
        Map<String, Double> QuoteMap = new HashMap<>();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://finnhub.io/api/v1/quote?symbol=" + this.symbol + "&token=" + API))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JSONObject obj = new JSONObject(response.body());

        QuoteMap.put("Current", obj.getDouble("c"));
        QuoteMap.put("High", obj.getDouble("h"));
        QuoteMap.put("Low", obj.getDouble("l"));
        QuoteMap.put("OpenPrice", obj.getDouble("o"));
        QuoteMap.put("PreviousClose", obj.getDouble("pc"));

        return QuoteMap;
    }


}
