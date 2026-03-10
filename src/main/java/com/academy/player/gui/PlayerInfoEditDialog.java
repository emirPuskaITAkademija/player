package com.academy.player.gui;

import com.academy.player.dao.player.PlayerInfo;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.function.Consumer;

/**
 * Domaća Zadaća: Riješiti formu za editovanje PlayerInfo
 */
public class PlayerInfoEditDialog extends Stage {

    private final PlayerInfo editingPlayer;
    private final Consumer<PlayerInfo> playerInfoConsumer;

    private final TextField firstNameTextField;
    private final TextField lastNameTextField;
    private final TextField sportTextField;
    private final TextField yearsTextField;
    private final CheckBox vegetarianCheckBox;
    private final ColorPicker colorPicker;

    public PlayerInfoEditDialog(Consumer<PlayerInfo> playerInfoConsumer) {
        this(new PlayerInfo(), playerInfoConsumer);
    }


    public PlayerInfoEditDialog(PlayerInfo editingPlayer, Consumer<PlayerInfo> playerInfoConsumer) {
        this.editingPlayer = editingPlayer;
        this.playerInfoConsumer = playerInfoConsumer;
        String title = editingPlayer.getId() != null ?
                "Edit Player: '%s %s'".formatted(editingPlayer.getFirstName(), editingPlayer.getLastName()) :
                "Add New Player";
        setTitle(title);
        initModality(Modality.APPLICATION_MODAL);

        this.firstNameTextField = new TextField(editingPlayer.getFirstName());
        this.lastNameTextField = new TextField(editingPlayer.getLastName());
        this.sportTextField = new TextField(editingPlayer.getSport());
        this.yearsTextField = new TextField(editingPlayer.getYears() != null ? editingPlayer.getYears() + "" : "0");
        this.vegetarianCheckBox = new CheckBox("Vegetarian");
        this.vegetarianCheckBox.setSelected(editingPlayer.isVegetarian());
        this.colorPicker = new ColorPicker(editingPlayer.getColor());

        Button saveButton = new Button("Save");
        saveButton.setOnAction(this::handleSaveButtonClick);
        Button cancelButton = new Button("Cancel");
        cancelButton.setOnAction(this::handleCancelButtonClick);
        saveButton.setDefaultButton(true);
        cancelButton.setCancelButton(true);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(30));

        int rowIndex = 0;
        gridPane.addRow(rowIndex++, new Label("First Name:"), firstNameTextField);
        gridPane.addRow(rowIndex++, new Label("Last Name:"), lastNameTextField);
        gridPane.addRow(rowIndex++, new Label("Sport:"), sportTextField);
        gridPane.addRow(rowIndex++, new Label("Years:"), yearsTextField);
        gridPane.addRow(rowIndex++, new Label("Vegetarian:"), vegetarianCheckBox);
        gridPane.addRow(rowIndex++, new Label("Color:"), colorPicker);

        rowIndex++;
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(saveButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        gridPane.add(buttonBox, 0, rowIndex, 2, 1);

        Scene scene = new Scene(gridPane, 380, 300);
        setScene(scene);

    }

    private void handleCancelButtonClick(ActionEvent event) {
        close();
    }

    private void handleSaveButtonClick(ActionEvent event) {
        editingPlayer.setFirstName(firstNameTextField.getText());
        editingPlayer.setLastName(lastNameTextField.getText());
        editingPlayer.setSport(sportTextField.getText());
        editingPlayer.setYears(Integer.parseInt(yearsTextField.getText()));
        editingPlayer.setColor(colorPicker.getValue());
        editingPlayer.setVegetarian(vegetarianCheckBox.isSelected());

        playerInfoConsumer.accept(editingPlayer);
        close();
    }


//    private class CancelButtonEventHandler implements EventHandler<ActionEvent> {
//
//        @Override
//        public void handle(ActionEvent actionEvent) {
//            PlayerInfoEditDialog.this.close();
//        }
//    }

}