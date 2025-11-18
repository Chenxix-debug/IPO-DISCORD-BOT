package API;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import ipo.IPO;

public class IPOfetch {
    private Map<String, IPO> IPOmap = new HashMap<>();

    public IPOfetch() throws IOException, InterruptedException {
        String API = "" ;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://finnhub.io/api/v1/calendar/ipo?token="+API))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JSONObject obj = new JSONObject(response.body());

        JSONArray Arr = obj.getJSONArray("ipoCalendar");

        for(int i = 0; i < Arr.length(); i++){
            JSONObject IPO = Arr.getJSONObject(i);
            IPO ipo = new IPO(
                    IPO.optString("exchange"),
                    IPO.optString("symbol"),
                    IPO.optString("name"),
                    IPO.optString("date"),
                    IPO.optString("price"),
                    IPO.optInt("numberOfShares"),
                    IPO.optString("status"),
                    IPO.optInt("totalSharesValue")
            );
            this.IPOmap.put(IPO.optString("symbol"), ipo);
        }
    }
    public Map<String, IPO> getIPOmap(){
        return this.IPOmap;

    }


}
