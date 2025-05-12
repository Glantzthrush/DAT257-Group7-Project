package com.example.quiz;

import java.io.ByteArrayInputStream;

import com.example.MainController;
import com.example.clientnetwork.ClientNetwork;
import com.example.quiz.model.ItemList;
import com.example.quiz.model.QuizModel;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;


public class QuizController implements Observer {

    @FXML private HBox binsPane; 
    @FXML private ImageView itemView;
    @FXML private Text text;
    @FXML private Text currentNumberView;
    @FXML private Text currentScoreView;
    @FXML private Button itemInfoButton;

    private QuizModel model;
    private String itemText;
    private String currentNumberText;
    private String currentScoreText;
    private double startX;
    private double startY;
    private double mouseAnchorX;
    private double mouseAnchorY;
    private Tooltip activeTooltip = null;
    private Tooltip itemTip = new Tooltip();
    private boolean binClickable;
    private MainController mainController;

    
    public void initialize() {
        ClientNetwork.getInstance().getClientRunnable().getObservableMap().addSubscriber("itemlist", this);
        ClientNetwork.getInstance().getItemList(new ItemList());
        
        
        for (BinType type : BinType.values()) {
            TrashBin bin = new TrashBin(type);
            binsPane.getChildren().add(bin);
            Tooltip tip = new Tooltip(bin.getInfo());
            PauseTransition delay = new PauseTransition(Duration.millis(750));

            bin.setOnMouseEntered(e -> {
                for (Node node : binsPane.getChildren()) {
                    if (node != bin) {
                        ScaleTransition shrink = new ScaleTransition(Duration.millis(100), node);
                        shrink.setToX(1.0);
                        shrink.setToY(1.0);
                        shrink.play();
                        node.setCursor(Cursor.DEFAULT);
                    }
                }

                delay.setOnFinished(ev -> {
                    binClickable = true;
                    bin.setCursor(Cursor.HAND);
                    ScaleTransition grow = new ScaleTransition(Duration.millis(150), bin);
                    grow.setToX(1.2);
                    grow.setToY(1.2);
                    grow.play();
                });
                delay.play();
            });

            bin.setOnMouseExited(e -> {
                delay.stop();
                binClickable = false;
                //activeTooltip.hide();
                ScaleTransition shrink = new ScaleTransition(Duration.millis(150), bin);
                shrink.setToX(1.0);
                shrink.setToY(1.0);
                shrink.play();
                if (activeTooltip != null) {
                    activeTooltip.hide();
                }
            });
        
            bin.setOnMouseClicked(e -> {
                if (activeTooltip != null) {
                    activeTooltip.hide();
                }
                if(binClickable) {
                    tip.show(bin, e.getScreenX(), e.getScreenY());
                    activeTooltip = tip;
                }
            });
        }

        startX = itemView.getLayoutX();
        startY = itemView.getLayoutY();


        // Event när muspekaren hoovrar över itemet.
        itemView.setOnMouseEntered(e -> { 
            itemView.setCursor(Cursor.OPEN_HAND);
        });


        // Event när man klickar på itemet.
        itemView.setOnMousePressed((MouseEvent event) -> {
            mouseAnchorX = event.getX();
            mouseAnchorY = event.getY();
            itemView.setCursor(Cursor.CLOSED_HAND);
            itemView.setOpacity(0.75);

            ScaleTransition shrink = new ScaleTransition(Duration.millis(100), itemView);
            shrink.setFromX(1);
            shrink.setToX(0.9);
            shrink.setFromY(1);
            shrink.setToY(0.9);
            shrink.play();
        });


        // Event när man drar itemet.
        itemView.setOnMouseDragged((MouseEvent event) -> {
            double deltaX = event.getX() - mouseAnchorX;
            double deltaY = event.getY() - mouseAnchorY;
        
            double newX = itemView.getLayoutX() + deltaX;
            double newY = itemView.getLayoutY() + deltaY;

            itemView.setLayoutX(newX);
            itemView.setLayoutY(newY);

            hoverBins();
        }); 


        // Event när itemet släpps
        itemView.setOnMouseReleased((MouseEvent event) -> {
            itemView.setCursor(Cursor.DEFAULT);
            itemView.setOpacity(1);
            itemView.setScaleX(1);
            itemView.setScaleY(1);
            boolean dropped = false;
            double inset = 15.0;

            for (Node node : binsPane.getChildren()) {
                TrashBin bin = (TrashBin) node;
                Point2D pt = bin.sceneToLocal(event.getSceneX(), event.getSceneY());
                Bounds b = bin.getBoundsInLocal();
                BoundingBox shrunk = new BoundingBox(
                    b.getMinX() + inset,
                    b.getMinY() + inset,
                    b.getWidth()  - inset*2,
                    b.getHeight() - inset*2
                );
                if (shrunk.contains(pt)) {
                    dropped = true;
                    bin.open();
                    itemView.setVisible(false);
                    PauseTransition openPause = new PauseTransition(Duration.seconds(0.25));
                    openPause.setOnFinished(e -> {
                        bin.close();
                        // Dölj och stega till nästa

                        if(model.submitAnswer(bin.getBinType())) {
                            correctDropAnimation(bin);
                        }


                        if(model.getItemNumber() == model.getTotalItems()){
                            mainController.showQuizStartPage(model.getScore(), model.getTotalItems());
                            return;
                        }
                
                        // Ladda nästa item
                        Image next = new Image(new ByteArrayInputStream(model.getCurrentWasteItem().getImage()));

                        itemView.setImage(next);
                        itemView.setVisible(true);
                        setScoreText();
                        setInstructionText();
                        setQuestionNumberText();
                        // Återställ position
                        itemView.setLayoutX(startX);
                        itemView.setLayoutY(startY);

                        itemAnimation();

                    });
                    openPause.play();
                    break;
                }
            }

            if (!dropped) {
                // Animera tillbaka om inget träffade
                Timeline back = new Timeline(
                    new KeyFrame(Duration.ZERO,
                        new KeyValue(itemView.layoutXProperty(), itemView.getLayoutX()),
                        new KeyValue(itemView.layoutYProperty(), itemView.getLayoutY())
                    ),
                    new KeyFrame(Duration.millis(500),
                        new KeyValue(itemView.layoutXProperty(), startX),
                        new KeyValue(itemView.layoutYProperty(), startY)
                    )
                );
                back.setOnFinished(e2 -> {
                    itemView.setLayoutX(startX);
                    itemView.setLayoutY(startY);
                });
                back.play();
            }
        });

        itemInfoButton.setOnMouseClicked(e -> {
            itemTip.setText(model.getCurrentItemHint());
            itemTip.setMaxWidth(200);
            itemTip.setWrapText(true);
            itemTip.show(itemInfoButton, e.getScreenX(), e.getScreenY());
        });

        itemInfoButton.setOnMouseExited(e -> {
            itemTip.hide();
        });


    }


    public void update(Object object) {
        ItemList itemList = (ItemList)object;
        model = new QuizModel(itemList.getItems());

        setScoreText();
        setQuestionNumberText();
        setInstructionText();
        Image item = new Image(new ByteArrayInputStream(model.getCurrentWasteItem().getImage()));
        itemView.setImage(item);
    }


    // Instruktionstext som kommer upp för varje item
    private void setInstructionText() {
        itemText = "Drag the " + model.getCurrentItemName() + " to the correct sorting bin.";
        text.setText(itemText);
    }


    // Textfältet för item nummet
    private void setQuestionNumberText() {
        currentNumberText = "Question: " + model.getItemNumber() + "/" + model.getTotalItems();
        currentNumberView.setText(currentNumberText);
    }


    // Textfältet för poängen
    private void setScoreText() {
        currentScoreText = "Points: " + model.getScore() + "/" + model.getTotalItems();
        currentScoreView.setText(currentScoreText);
    }


    private TrashBin findNearestBin() {
        // 1) Hämta och krympa objektets område
        Bounds ibFull = itemView.localToScene(itemView.getBoundsInLocal());
        double itemInset = 10.0; // justera för hur liten yta som ska vara
        double ibMinX = ibFull.getMinX() + itemInset;
        double ibMinY = ibFull.getMinY() + itemInset;
        double ibMaxX = ibFull.getMaxX() - itemInset;
        double ibMaxY = ibFull.getMaxY() - itemInset;
    
        double cx = (ibMinX + ibMaxX) / 2;
        double cy = (ibMinY + ibMaxY) / 2;
    
        TrashBin nearest = null;
        double bestDist = Double.MAX_VALUE;
        double binInset = 30.0; 
    
        // 2) Loop genom bins och kolla mot den krympta mittpunkten
        for (Node n : binsPane.getChildren()) {
            TrashBin bin = (TrashBin)n;
            Bounds bb = bin.localToScene(bin.getBoundsInLocal());
    
            // Krymp tunnel-området
            double bMinX = bb.getMinX() + binInset;
            double bMinY = bb.getMinY() + binInset;
            double bMaxX = bb.getMaxX() - binInset;
            double bMaxY = bb.getMaxY() - binInset;
    
            // Kolla om objektets mittpunkt hamnar i den inre rektangeln
            if (cx >= bMinX && cx <= bMaxX && cy >= bMinY && cy <= bMaxY) {
                double bx = bb.getMinX() + bb.getWidth()/2;
                double by = bb.getMinY() + bb.getHeight()/2;
                double dist = Math.hypot(cx - bx, cy - by);
                if (dist < bestDist) {
                    bestDist = dist;
                    nearest = bin;
                }
            }
        }
        return nearest;
    }
    
    
    private void hoverBins() {
        TrashBin nearest = findNearestBin();
        for (Node n : binsPane.getChildren()) {
            TrashBin bin = (TrashBin)n;
            if (bin == nearest) bin.open();
            else bin.close();
        }
    }


    private void itemAnimation() {
        itemView.setScaleX(0.8);
        itemView.setScaleY(0.8);
        itemView.setVisible(true);

        ScaleTransition grow = new ScaleTransition(Duration.millis(300), itemView);
        grow.setFromX(0.8);
        grow.setToX(1.2);
        grow.setFromY(0.8);
        grow.setToY(1.2);

        ScaleTransition shrink = new ScaleTransition(Duration.millis(300), itemView);
        shrink.setFromX(1.2);
        shrink.setToX(1.0);
        shrink.setFromY(1.2);
        shrink.setToY(1.0);

        SequentialTransition scaleSeq = new SequentialTransition(grow, shrink);
        scaleSeq.play();
    }


    private void correctDropAnimation(TrashBin bin) {

        ScaleTransition scale = new ScaleTransition(Duration.millis(200), bin);
        scale.setByX(0.2);
        scale.setByY(0.2);
        scale.setAutoReverse(true);
        scale.setCycleCount(2);
        scale.play();

        DropShadow glow = new DropShadow();
        glow.setColor(Color.LIMEGREEN);
        glow.setRadius(25);
        bin.setEffect(glow);

        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
        pause.setOnFinished(event -> bin.setEffect(null)); // Ta bort glow efteråt
        pause.play(); 
    }
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

}