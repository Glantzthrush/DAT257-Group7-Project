package com.example;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.*;

public class HomeController {

    private static HomeController instance;
    private static final PinListItemController pinlistitemcontroller = new PinListItemController();
    private final CitiesListItemController citiesListItemController = new CitiesListItemController();
    private static final BridgeAPI bridgeAPI = BridgeAPI.getInstance();
    @FXML
    private AnchorPane mapPane ;
    @FXML
    private  VBox vBoxNearestPinList;
    @FXML
    private Button searchBarButton;
    @FXML
    private TextField searchBarField;
    @FXML
    private VBox vBoxCitiesList;

    private static WebView webView = new WebView();
    private static final HashMap<String,String> map = new HashMap<>(){{
        put("göteborg", "1480");
        put("stockholm", "0180");
        put("malmö", "1280");
        put("uppsala", "0380");
        put("örebro", "1880");
        put("linköping", "0580");
        put("helsingborg", "1283");
        put("norrköping", "0581");
        put("jönköping", "0680");
        put("sundsvall", "2281");
        put("lund", "1281");
        put("gävle", "2180");
        put("alingsås", "1489");
        put("borås", "1490");
        put("danderyd","0162");
        put("herrljunga","1466");
        put("kungsbacka", "1384");
        put("kungälv","1482");
        put("mölndal","1481");
        put("partille","1402");
        put("skövde","1496");
        put("vårgårda","1442");
        put("trollhättan","1488");
        put("umeå", "2480");
        put("ullricehamn", "1491");
        put("västerås", "1980");
        put("huddinge", "0126");
        put("eskilstuna", "0484");
        put("nacka", "182");
        put("halmstad","1380");
        put("södertälje", "0181");
        put("karlstad", "1780");
        put("växjö", "780");
        put("tumba", "127");
        put("kristianstad", "1290");
        put("handen", "0136");
        put("luleå", "2580");
        put("solna", "0184");
        put("skellefteå", "2482");
        put("järfälla", "0123");
        put("sollentuna", "0162");
        put("täby","0160");
        put("karlskrona", "1080");
        put("kalmar", "0880");
        put("varberg","1383");
        put("östersund", "2380");
        put("visby", "0980");
        put("norrtälje", "0188");
        put("falun", "2080");
        put("örnsköldsvik", "2284");
        put("uddevalla", "1485");
        put("nyköping", "0480");
        put("hässleholm", "1293");
        put("borlänge", "2081");
        put("lidingö", "0186");
        put("tyresö", "0138");
        put("märsta", "0191");
        put("landskrona", "1282");
        put("trelleborg", "1287");
        put("hallonbergen", "0183");
        put("motala", "0583");
        put("falkenberg", "1382");
        put("piteå", "2581");
        put("enköping", "0381");
        put("åkersberga", "0117");
        put("ängelholm", "1292");
        put("gustavsberg", "0120");
        put("lerum", "1441");
        put("lidköping", "1494");
        put("vänersborg", "1487");
        put("sandviken", "2181");
        put("hudiksvall", "2184");
        put("västervik", "0883");
        put("mölnlycke", "1401");
        put("vellinge", "1233");
        put("kinna", "1463");
        put("strängnäs", "0486");
        put("värnamo", "0683");
        put("katrineholm", "0483");
        put("falköping", "1499");

    }};

    public static HomeController getInstance() {return instance;}

    public void initialize() {
        instance = this;
        loadMap();
        loadCities();
        searchBarButton.setOnAction(e -> searchList());
       searchBarField.setOnKeyPressed(e ->{
           if(e.getCode() == KeyCode.ENTER) {
                searchList();
           }
       });
    }
    public static HashMap<String,String> getMap() {return map;}

    private void loadCities(){
        Set<String> keys = map.keySet();

        List<String> sortedKeys = new ArrayList<>(keys);
        Collections.sort(sortedKeys);

        for (String key : sortedKeys ) {
                vBoxCitiesList.getChildren().add(citiesListItemController.createCitiesListItem(key));
        }
    }

 private void loadMap() {
        //webView = new WebView();
        WebEngine webEngine = webView.getEngine();
     Platform.runLater(() -> {
         URL mapURL = getClass().getResource("/HTMLfile.html");
         if (mapURL != null) {
             webEngine.load(mapURL.toExternalForm());
         } else {
             webEngine.loadContent("<h1>Map not found</h1>");
         }
         webEngine.documentProperty().addListener((obs, oldDoc, newDoc) -> {
             if (newDoc != null) {
                 JSObject window = (JSObject) webEngine.executeScript("window");
                 window.setMember("java",bridgeAPI);
             }
            });

         AnchorPane.setTopAnchor(webView, 0.0);
         AnchorPane.setBottomAnchor(webView, 0.0);
         AnchorPane.setLeftAnchor(webView, 0.0);
         AnchorPane.setRightAnchor(webView, 0.0);

// Add the WebView to your contentArea
         mapPane.getChildren().add(webView);
     });
    }

    public WebEngine getWebEngine() {
        return webView.getEngine();
    }


    public  void updateNearestPins() {
        vBoxNearestPinList.getChildren().clear();
        //System.out.println("update nearest pins");
        List<AVS> pins = bridgeAPI.getAVSList();
        //System.out.println("pins: " + pins);
        for (AVS i : pins){
            vBoxNearestPinList.getChildren().add(pinlistitemcontroller.createPinListItem(i.getName(), i.getAddress()));
        }
    }

    @FXML
    private void searchCity(){
        //System.out.println("search pressed");
        String search =  searchBarField.getText().toLowerCase();
        if(map.containsKey(search)) {
            vBoxNearestPinList.getChildren().clear();
            vBoxCitiesList.getChildren().add(citiesListItemController.createCitiesListItem("search"));
            updateNearestPins();
        } else {
            System.out.println("No such city");
        }
    }


    @FXML
    private void searchList(){
        String search =  searchBarField.getText().toLowerCase();
        vBoxNearestPinList.getChildren().clear();
        vBoxCitiesList.getChildren().clear();
        Set<String> keys = map.keySet();
        for (String key : keys){
            if (key.contains(search)) {
                vBoxCitiesList.getChildren().add(citiesListItemController.createCitiesListItem(key));
            }
        }
        if (vBoxCitiesList.getChildren().isEmpty() && vBoxNearestPinList.getChildren().isEmpty()) {
            vBoxCitiesList.getChildren().add(citiesListItemController.createCitiesListItem("No such municipality"));
        }
    }




    public void selectCity(String municipality) {
            bridgeAPI.sendData(municipality, webView.getEngine());

            updateNearestPins();
    }



 }

