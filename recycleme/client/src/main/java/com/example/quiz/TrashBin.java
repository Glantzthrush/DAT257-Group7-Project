package com.example.quiz;

import javafx.scene.image.ImageView;
import javafx.scene.image.Image;


public class TrashBin extends ImageView{
    
    private final BinType binType;
    private final Image closedBinImage;
    private final Image openBinImage;
    private final String info;  


    public TrashBin(BinType binType) {
        this.binType = binType;

        String location = "/images/quiz/";
        closedBinImage = new Image(getClass().getResource(location + binType.name() + "BinClosed.png").toExternalForm());
        openBinImage = new Image(getClass().getResource(location + binType.name() + "BinOpen.png").toExternalForm());
        this.info = setBinInfo();
        setImage(closedBinImage);
        setFitWidth(135);
        setFitHeight(110);
        setPreserveRatio(true);
    }


    public BinType getBinType() {
        return binType;
    }


    public String getInfo() {
        return info;
    }


    public void open() {
        setImage(openBinImage);
    }


    public void close() {
        setImage(closedBinImage);
    }


    private String setBinInfo() {
        String binInfo;
        switch (binType) {
            case ORGANIC:
                binInfo =   "Food, scraps, fruits and peels, coffee grounds,\n" + 
                            "and garden waste go in the organic bin.\n" + 
                            "These are turned into compost or biogas \n" +
                            "through natural processes like composting \n" +
                            "or anaerobic digestion.";
                return binInfo;
            
            case PAPER:
                binInfo =   "Newspapers, magazines, cardboard, and office \n" + 
                            "paper are placed in the paper bin.\n" + 
                            "They are pulped with water and reformed into \n" + 
                            "new paper products.";
                return binInfo;

            case GLASS:
                binInfo =   "Empty bottles and glass jars are thrown in \n" + 
                            "the glass bin.\n" + 
                            "They are sorted by color, melted down, and \n" + 
                            "turned into new glass containers.";
                return binInfo;

            case PLASTIC:
                binInfo =   "Clean plastic bottles, containers, and \n" + 
                            "packaging go into the plastic bin.\n" + 
                            "The plastic is sorted by type, melted \n" + 
                            "into pellets, and reused to make new products.";
                return binInfo;

            case ELECTRONIC:
                binInfo =   "Old phones, cables, and other electronics \n" + 
                            "are placed in the electronic waste bin.\n" + 
                            "These items are taken apart to recover \n" + 
                            "metals and other reusable materials safely.";
                return binInfo;

            case METAL:
                binInfo =   "Aluminum cans, food tins, and metal lids \n" + 
                            "go in the metal bin.\n" + 
                            "They are melted at high temperatures and \n" + 
                            "shaped into new metal products.";
                return binInfo;

            case UNSORTED:
                binInfo =   "Dirty packaging, mixed materials, or items \n" + 
                            "that don’t fit other categories go in the \n" + 
                            "unsorted bin.\n" + 
                            "Most of this waste ends up in landfills or \n" + 
                            "incinerators, but some parts may be sorted \n" + 
                            "and recycled later.";
                return binInfo;

                default:
                return "Unknown bin type.";
        }


    }

}