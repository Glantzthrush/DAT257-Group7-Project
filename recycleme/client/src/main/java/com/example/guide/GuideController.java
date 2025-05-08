package com.example.guide;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class GuideController {
    @FXML private VBox VBoxGuideCardsContainer;
    @FXML private Label GuideCardTitle;
    @FXML private Label GuideCardDescription;
    @FXML private ImageView GuideCardImage;

    public void setCardData(String title, String description, String imagePath) {
        GuideCardTitle.setText(title);
        GuideCardDescription.setText(description);
        GuideCardImage.setImage(new Image(getClass().getResourceAsStream(imagePath)));
    }

    public void initialize() {
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Earth Overshoot Day",
                "Earth Overshoot Day marks the date when humanity’s demand for ecological resources and services in a given year exceeds what Earth can regenerate in that year. We maintain this deficit by liquidating stocks of ecological resources and accumulating waste, primarily carbon dioxide in the atmosphere.\n" +
                        "\n" +
                        "Every year, the date for Earth Overshoot Day is announced on June 5 (World Environment Day). This timing, just a couple of months before the event, ensures it reflects the most up-to-date data.\n" +
                        "\n" +
                        "To determine the date of Earth Overshoot Day for each year, Global Footprint Network calculates the number of days of that year that Earth’s biocapacity suffices to provide for humanity’s Ecological Footprint. The remainder of the year corresponds to global overshoot. Earth Overshoot Day is computed by dividing the planet’s biocapacity (the amount of ecological resources Earth is able to generate that year), by humanity’s Ecological Footprint (humanity’s demand for that year), and multiplying by the number of days in a year.\n" +
                        "\n" +
                        "Recycling and refurbishment are circular approaches that reduce our demand for virgin materials. This is achieved by processing goods at the end of their life into re-useable components or extending their useful lifetime.\n" +
                        "\n" +
                        "~overshoot.footprintnetwork.org",
                "/images/GuideImages/earth.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Pant",
                "In this category, you recycle plastic bottles and aluminium cans that have a pant text displayed. These bottles are either recycled back to a new bottle/can, or made into items like zip ties or plastic pallets. You can find Pant deposit machines in most grocery stores, but also at many of the country's recycling centers.",
                "/images/GuideImages/pant.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Food Waste",
                "Recycle all types of food, like spoiled food and food scraps. The energy converted from recycling food is used to create heat or car fuel. It can also be used to create nourishment for growing more food. Make sure that no plastic packaging or other foreign materials are included in the food waste.\n" +
                        "\n" +
                        "Examples of food waste are pasta, eggshells, tea bags, coffee grounds, coffee filters and remains of a meal. \n" +
                        "\n" +
                        "Things that should not be recycled in this category are for example snus (nicotine pouches), soil, potted plants, flower bouquets and food oil/frying oil. ",
                "/images/GuideImages/food_waste.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Garden Waste",
                "More or less, anything regarding biomaterial originating from your garden can be recycled in this category. This includes sticks, twigs, branches, dirt, etc. \n" +
                        "\n" +
                        "One important note is to not recycle invasive species as this puts a risk of spreading the species even further in the environment. For the invasive species, these can be recycled as combustible waste, i.e waste that is safe to burn. \n" +
                        "\n" +
                        "Branches, twigs and other plant parts that come from your garden or balcony can be composted at home.",
                "/images/GuideImages/garden_waste.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Fabrics",
                "From January 1, 2025, you may no longer throw away, for example, clothes or curtains and other interior textiles in the regular trash. \n" +
                        "                        \n" +
                        "Textile waste should instead be left in special places intended for this purpose. You can recycle any and all fabrics as long as they do not contain any harmful materials. \n" +
                        "\n" +
                        "The fabrics themselves need to be dry and clean before recycling. In some areas the fabrics are supposed to be contained in plastic bags when recycled. If the fabrics are contaminated, they are to be recycled as hazardous waste instead. The recycled fabrics are either reused, i.e perfectly good clothing can be reused, the fabrics are recycled to fractions (extracting the color or material), used as e.g isolations, or incinerated for energy.",
                "/images/GuideImages/fabrics.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Salvage",
                "This category is all about reuse. The rule for this category is mostly to ask yourself; “Can this still be used by somebody else”.  If the answer is a resounding yes, then it should go in the salvage category. Second-hand shops and charities accept used items if they are still usable. In many places, there are collection points at recycling stations or recycling centers.",
                "/images/GuideImages/salvage.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Bulky waste",
                "Examples of bulky waste could be; broken furniture, bathtubs, tools without battery or cables, items such as frying pans or other cumbersome items.\n" +
                        "\n" +
                        "Things you should not recycle as bulky waste are for example textiles, stoves or power tools.\n" +
                        "\n" +
                        "Before recycling an item as bulky waste, think carefully if it can be recycled as any of the other categories first. Every year a lot of money is spent clearing up bulky waste left by recycling stations so make sure to bring them to the right recycling center. The waste in this category is later recycled by workers as best as possible, and the leftovers are stationed at a landfill. ",
                "/images/GuideImages/solid_waste.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Paper packaging",
                "Examples of paper packaging include pasta and cereal packages, milk and juice packaging, sugar and flour bags, paper carrier bags, cardboard packaging from TV, stereos and furniture, wrapping paper and more. Leave your paper packaging at a recycling station so that new paper packaging can be made. \n" +
                        "\n" +
                        "Before recycling, make sure to empty the packaging. By doing so you help in making sure that the automatic sorting process is not affected when sorting waste by its weight. \n" +
                        "\n" +
                        "Plastic caps from beverage packaging are one of the most common causes of littering. From July 2024, new EU legislation will be introduced that requires all caps to be attached to beverage packaging up to three liters. This means that as a consumer, you can leave the plastic cap, if it is difficult to remove, on the paper packaging when it is sent for recycling. However, if the cap is easy to remove, it should be sorted separately.",
                "/images/GuideImages/paper_packaging.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Corrugated cardboard",
                "This category refers to all packaging/cardboard with a wavy middle layer, it should not be confused with cardboard that does not have the wavy middle layer. The material is recycled into new paper packaging. \n" +
                        "\n" +
                        "Examples of such cardboard are moving boxes and packaging boxes. Make sure not to include regular paper packaging in this category. ",
                "/images/GuideImages/corrugated_cardboard.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Glass packaging",
                "Coloured and clear glass packaging is sorted separately from each other. \n" +
                        "In order for glass packaging to be recycled, it must not be mixed with other items so make sure to remove screw caps before recycling. \n" +
                        "\n" +
                        "Ceramics, porcelain, drinking glasses, mirrors, crystal glass, light bulbs, window glass, etc. are not packaging and should not be left in the glass packaging recycling container. Instead bring these glass items to a recycling center.",
                "/images/GuideImages/glass_packaging.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Metal packaging",
                "Leave all metal packaging to recycling. Even small ones, such as caps, lids, the foil on crème fraiche jar and screw caps. They are all important. Examples of metal packaging include tin cans, spray cans, tubes, caps, lids, paint cans (dry and scraped).\n" +
                        "\n" +
                        "Before recycling, make sure to empty the packaging. By doing so you help in making sure that the automatic sorting process is not affected when sorting waste by its weight. \n" +
                        "\n" +
                        "When recycling metal tubes, make sure  they are empty and leave the plastic cap on! This prevents from the bad smell and the cap later provides energy when burning as the metal is melted down. \n" +
                        "\n" +
                        "Some metal packaging must be recycled at a recycling center instead of a recycling station. Such items include paint jars, frying pans and pots and plumbing details. \n" +
                        "\n" +
                        "Keep in mind that metal cans from drinks can be recycled in the pant category instead! ",
                "/images/GuideImages/metal_packaging.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Plastic packaging",
                "All plastic packaging, both hard and soft, must be sent for recycling. Examples of plastic packaging include plastic carrier bags, plastic bags, plastic tubes, refill packaging, plastic foil and film, inner bags in cereal packaging, bottles, jars, small cans and buckets (jam, yoghurt), chip bags and styrofoam.\n" +
                        "\n" +
                        "Before recycling, make sure to empty the packaging. By doing so you help in making sure that the automatic sorting process is not affected when sorting waste by its weight. \n" +
                        "\n" +
                        "Things that should not be recycled in this category include things such as video cassettes and plastic furniture. \n",
                "/images/GuideImages/plastic_packaging.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Newspapers and other printed matter",
                "Newspapers, magazines, catalogues, brochures, office paper, writing and drawing paper, paperbacks, flyers and other printed matter can be recycled. \n" +
                        "\n" +
                        "Remove plastic wrapping around newspapers and advertisements and leave these as plastic packaging. The wrapping paper around printer paper is left as paper packaging. You don’t need to remove staples, spirals, etc. from newspapers or notebooks. They are separated with magnets and sent to metal recycling.\n" +
                        "\n" +
                        "Make sure NOT to recycle post-it notes, envelopes and gift wrap paper in this category. ",
                "/images/GuideImages/newspapers.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Batteries",
                "Batteries can contain mercury, cadmium and lead. Substances that cause great harm if released into the environment. Loose small batteries are left in a battery case or similar container. Products with built-in batteries are disposed of together with other electrical waste, usually at the municipality’s recycling center. Car batteries are left at the municipality’s recycling center or similar or to those who sell car batteries.",
                "/images/GuideImages/batteries.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Electronic waste",
                "Everything that is powered by a cord or battery is considered electrical waste. Light bulbs and low-energy lamps are also considered as electrical waste. OBS! Batteries are recycled separately form their devices-\n" +
                        "\n" +
                        "It is important that you return your electrical waste for recycling, as it contains materials that can be turned into new products. For example, metals can be recycled as many times as you want without losing quality. \n" +
                        "\n" +
                        "Electronic waste can also contain environmentally hazardous substances. Mercury, lead, cadmium and freons are dangerous for both humans and nature. By returning electronic waste for recycling, we save natural resources and contribute to a cleaner environment",
                "/images/GuideImages/electronic_waste.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Hazardous waste",
                "Hazardous waste includes anything that may be toxic, carcinogenic, corrosive, mutagenic, environmentally hazardous, infectious or flammable. In a typical household, this could include chemicals, paints, solvents, pharmaceuticals and pesticides. Hazardous waste can harm people or the environment if left in the wrong place. It must not end up with other waste or be flushed down the drain. It must be left for special collection. The municipality’s recycling center accepts most types of hazardous waste.",
                "/images/GuideImages/hazardous.png"
        ));
        VBoxGuideCardsContainer.getChildren().add(createCard(
                "Residual waste",
                "After hazardous waste and recyclables have been sorted out, what’s left can still be used. Items like diapers, broken plastic toys without batteries, envelopes, bandages, and cotton swabs become fuel in special waste incineration plants, producing both heat and electricity.",
                "/images/GuideImages/residual_waste.png"
        ));



    }

    private VBox createCard(String title, String description, String imagePath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/GuideCardBluePrint.fxml"));
            VBox card = loader.load();

            GuideCardController controller = loader.getController();
            controller.setCardData(title, description, imagePath);

            return card;
        } catch (IOException e) {
            e.printStackTrace();
            return new VBox();
        }
    }


}
