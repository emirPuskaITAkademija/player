package com.academy.player.gui;

import com.academy.player.dao.player.PlayerInfo;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.function.Consumer;

/**
 * Domaća Zadaća: Riješiti formu za editovanje PlayerInfo
 */
public class PlayerInfoEditDialog extends Stage {

    public PlayerInfoEditDialog(PlayerInfo player, Consumer<PlayerInfo> onSave) {
        setTitle("Edit Player: " + player.getFirstName() + " " + player.getLastName());
        initModality(Modality.APPLICATION_MODAL);

        TextField firstNameTextField = new TextField(player.getFirstName());
        TextField lastNameTextField = new TextField(player.getLastName());
        TextField sportTextField = new TextField(player.getSport());

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(15));
        int rowIndex = 0;
        gridPane.addRow(rowIndex++, new Label("First Name:"), firstNameTextField);
        gridPane.addRow(rowIndex++, new Label("Last Name:"), lastNameTextField);
        gridPane.addRow(rowIndex++, new Label("Sport:"), sportTextField);

        Scene scene = new Scene(gridPane, 380, 300);
        setScene(scene);

    }
}