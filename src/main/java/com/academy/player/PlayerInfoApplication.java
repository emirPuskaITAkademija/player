package com.academy.player;

import com.academy.player.dao.player.PlayerInfo;
import com.academy.player.dao.player.PlayerInfoDao;
import com.academy.player.gui.ActionButtonTableCell;
import com.academy.player.gui.BooleanTableCell;
import com.academy.player.gui.ColorTableCell;
import com.academy.player.gui.PlayerInfoEditDialog;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
// TableView <-> podatke odnosno listu PlayerInfo objekata

/**
 * Java 9 je uvela tzv. JPMS
 * <p>
 * Nekad davno prije JPMS nego što su uvedeni kad vas upitaju gdje je :
 * 1. java.util.ArrayList -> rt.jar
 * 2. java.swing.JButton -> rt.jar
 * 3. java.sql.Connection -> rt.jar  .....
 * <p>
 * Java 9 je uvela tzv. JPMS
 * 1. java.util.ArrayList -> java.base
 * 2. ...........JButton -> java.desktop
 * 3...... -> sql ..
 */

/**
 * GUI JavaFx
 * TableView<PlayerInfo>
 */
public class PlayerInfoApplication extends Application {

    private TableView<PlayerInfo> playerTableView = new TableView<>();

    @Override
    public void start(Stage stage) throws IOException {

        Button addPlayerButton = new Button("Add Player");
        addPlayerButton.setOnAction(this::onAddPlayerInfo);

        //KOLONE
        TableColumn<PlayerInfo, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<PlayerInfo, Integer>("id"));
        idColumn.setCellFactory(idCol -> new ActionButtonTableCell(playerTableView, this::onEditPlayerInfo, this::onDeletePlayerInfo));

        TableColumn<PlayerInfo, String> firstNameColumn = new TableColumn<>("First Name");
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<PlayerInfo, String>("firstName"));

        TableColumn<PlayerInfo, String> lastNameColumn = new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<PlayerInfo, String> sportColumn = new TableColumn<>("Sport");
        sportColumn.setCellValueFactory(new PropertyValueFactory<>("sport"));

        TableColumn<PlayerInfo, Integer> yearsColumn = new TableColumn<>("Years");
        yearsColumn.setCellValueFactory(new PropertyValueFactory<>("years"));

        TableColumn<PlayerInfo, Boolean> vegetarianColumn = new TableColumn<>("Vegetarian");
        vegetarianColumn.setCellValueFactory(new PropertyValueFactory<>("vegetarian"));
        vegetarianColumn.setCellFactory(vegColumn -> new BooleanTableCell());

        TableColumn<PlayerInfo, Color> colorColumn = new TableColumn<>("Color");
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("color"));
        colorColumn.setCellFactory(colColumn -> new ColorTableCell());

        //Kako želimo prikazivati podatke ?
        playerTableView
                .getColumns()
                .addAll(idColumn, firstNameColumn, lastNameColumn, sportColumn, yearsColumn, vegetarianColumn, colorColumn);

        // Ovo je veza sa podacima ?
        ObservableList<PlayerInfo> playerInfoObservableList = loadPlayers();
        playerTableView.setItems(playerInfoObservableList);

        VBox root = new VBox();
        root.setPadding(new Insets(15));
        root.setSpacing(10);
        root.getChildren().addAll(addPlayerButton, playerTableView);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Player Info");
        stage.show();
    }

    private ObservableList<PlayerInfo> loadPlayers() {
        PlayerInfoDao playerInfoDao = new PlayerInfoDao();
        List<PlayerInfo> allPlayers = playerInfoDao.findAll();
        return FXCollections.observableArrayList(allPlayers);
    }

    private void onAddPlayerInfo(ActionEvent actionEvent) {
        PlayerInfoEditDialog playerInfoEditDialog = new PlayerInfoEditDialog(this::consumeNewPlayer);
        playerInfoEditDialog.show();
    }

    private void consumeNewPlayer(PlayerInfo playerInfo) {
        PlayerInfoDao playerInfoDao = new PlayerInfoDao();
        playerInfoDao.save(playerInfo);

        playerTableView.getItems().add(playerInfo);
        playerTableView.refresh();
    }

    private void onEditPlayerInfo(PlayerInfo playerInfo) {
        PlayerInfoEditDialog playerInfoEditDialog = new PlayerInfoEditDialog(playerInfo, this::consumeEditedPlayer);
        playerInfoEditDialog.show();
    }

    private void consumeEditedPlayer(PlayerInfo editedPlayerInfo) {
        PlayerInfoDao playerInfoDao = new PlayerInfoDao();
        playerInfoDao.update(editedPlayerInfo);
        playerTableView.refresh();
    }

    private void onDeletePlayerInfo(PlayerInfo playerInfo) {
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        String title = "Delete '%s %s'".formatted(playerInfo.getFirstName(), playerInfo.getLastName());
        confirmationAlert.setTitle(title);
        String text = "Are you sure that you want to delete player '%s %s'".formatted(playerInfo.getFirstName(), playerInfo.getLastName());
        confirmationAlert.setHeaderText(text);

        ButtonType yesButton = new ButtonType("Yes", ButtonBar.ButtonData.YES);
        ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
        confirmationAlert.getButtonTypes().setAll(yesButton, noButton);

        Optional<ButtonType> buttonTypeOptional = confirmationAlert.showAndWait();
        if (buttonTypeOptional.isPresent()) {//yes or no
            ButtonType selectedButtonType = buttonTypeOptional.get();//yes or no
            if (selectedButtonType == yesButton) {
                onDeleteConfirmationExecute(playerInfo);
            }
        }
    }

    private void onDeleteConfirmationExecute(PlayerInfo playerInfo) {
        PlayerInfoDao playerInfoDao = new PlayerInfoDao();
        playerInfoDao.delete(playerInfo);

        playerTableView.getItems().remove(playerInfo);
        playerTableView.refresh();
    }

}
