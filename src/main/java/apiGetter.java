import java.net.URL;
import java.net.HttpURLConnection;
import java.io.IOException;
import java.util.Scanner;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class apiGetter {




    private JSONObject getLocationData(String urlString){

       try {
           HttpURLConnection apiConnection = fetchAPI(urlString);

           if (apiConnection.getResponseCode() != 200) {
               System.out.println("Error: Could not connect to API");
               return null;
           }

           String jsonResponse = readAPI(apiConnection);

           JSONParser parser = new JSONParser();
           JSONObject resultJson = (JSONObject) parser.parse(jsonResponse);


           return resultJson;

       } catch (Exception e){
           e.printStackTrace();
       }
       return null;
    }








    private String readAPI(HttpURLConnection apiConnection){
        StringBuilder response = new StringBuilder();

        try {
            Scanner scanner = new Scanner(apiConnection.getInputStream());

            while(scanner.hasNext()){
                response.append(scanner.nextLine());
            }

            scanner.close();

            return response.toString();

        }catch (IOException e){
            e.printStackTrace();
            return null;
        }
    }












    private HttpURLConnection fetchAPI(String urlString){

        try{
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            return conn;

        }catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }







}
