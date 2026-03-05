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
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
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
public class PlayerInfoApplication extends Application {

    private TableView<PlayerInfo> tableView = new TableView<>();

    @Override
    public void start(Stage stage) throws IOException {

        //KOLONE
        TableColumn<PlayerInfo, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<PlayerInfo, Integer>("id"));
        idColumn.setCellFactory(idCol -> new ActionButtonTableCell(tableView, this::onEditPlayerInfo, this::onDeletePlayerInfo));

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

        tableView
                .getColumns()
                .addAll(idColumn, firstNameColumn, lastNameColumn, sportColumn, yearsColumn, vegetarianColumn, colorColumn);

        tableView.setItems(loadPlayers());

        VBox root = new VBox();
        root.setPadding(new Insets(15));
        root.setSpacing(10);
        root.getChildren().addAll(tableView);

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

    private void onEditPlayerInfo(PlayerInfo playerInfo) {
        PlayerInfoEditDialog playerInfoEditDialog = new PlayerInfoEditDialog(playerInfo, this::onUpdateButtonClick);
        playerInfoEditDialog.show();
    }

    private void onUpdateButtonClick(PlayerInfo playerInfo) {
        PlayerInfoDao playerInfoDao = new PlayerInfoDao();
        playerInfoDao.update(playerInfo);
        tableView.refresh();
    }

    private void onDeletePlayerInfo(PlayerInfo playerInfo) {
        //DOmaća Zadaća:
        // Ponudimo prozor: Are you sure that you want to delete player playerInfo.getFirstName()
        // yes -> playerDao.delete
        //no -> nothing
    }
}
