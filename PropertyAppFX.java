import javafx.application.Application;
import javafx.stage.Stage;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class PropertyAppFX extends Application {

	@Override
	public void start(Stage stage) {

	    TextField nameField = new TextField();
	    TextField cityField = new TextField();
	    TextField rentField = new TextField();
	    TextField ownerField = new TextField();

	    Label nameLabel = new Label("Property Name:");
	    Label cityLabel = new Label("City:");
	    Label rentLabel = new Label("Rent:");
	    Label ownerLabel = new Label("Owner:");

	    Button addButton = new Button("Add Property");
	    Button showAllButton = new Button("Show All Properties");
	    Button totalButton = new Button("Show Total Rent");

	    TextArea outputArea = new TextArea();
	    outputArea.setPrefHeight(200);

	    ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");

	    addButton.setOnAction(e -> {
	        try {
	            String name = nameField.getText();
	            String city = cityField.getText();
	            double rent = Double.parseDouble(rentField.getText());
	            String owner = ownerField.getText();

	            Property p = new Property(name, city, rent, owner);
	            int index = mc.addProperty(p);

	            if (index == -1) {
	                outputArea.appendText("Cannot add property: array is full\n");
	            } else {
	                outputArea.appendText("Property added at index " + index + ".\n");
	            }

	        } catch (Exception ex) {
	            outputArea.appendText("Invalid input.\n");
	        }
	    });

	    showAllButton.setOnAction(e -> {
	        outputArea.appendText(mc.toString() + "\n");
	    });

	    totalButton.setOnAction(e -> {
	        outputArea.appendText("\nTotal rent: $" 
	                + String.format("%.2f", mc.totalRent()) + "\n");
	    });

	    VBox root = new VBox(10);
	    root.setPadding(new Insets(10));

	    root.getChildren().addAll(
	            nameLabel, nameField,
	            cityLabel, cityField,
	            rentLabel, rentField,
	            ownerLabel, ownerField,
	            addButton, showAllButton, totalButton,
	            outputArea
	    );

	    Scene scene = new Scene(root, 400, 400);
	    stage.setTitle("Property Management");
	    stage.setScene(scene);
	    stage.show();
	}

    public static void main(String[] args) {
        launch(args);
    }
}