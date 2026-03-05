package com.academy.player.gui;

import com.academy.player.dao.player.PlayerInfo;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;

import java.util.function.Consumer;

/**
 * Ova klasa će reći kako će se prikazivati ćelija u koloni ID.
 * S tim u vezi sam kreirao jedan hBox kontejner u koji sam ubacio 2 dugmića.
 */
public class ActionButtonTableCell extends TableCell<PlayerInfo, Integer> {

    private final HBox hBox = new HBox();
    private final TableView<PlayerInfo> tableView;


    public ActionButtonTableCell(TableView<PlayerInfo> tableView,
                                 Consumer<PlayerInfo> onEdit,
                                 Consumer<PlayerInfo> onDelete) {
        this.tableView = tableView;
        Button editButton = new Button("Edit");
        Button deleteButton = new Button("Delete");
        hBox.getChildren().addAll(editButton, deleteButton);

        editButton.setOnAction(e -> {
            PlayerInfo playerInfo = getCurrentPlayer();
            if (playerInfo != null) onEdit.accept(playerInfo);
        });

        deleteButton.setOnAction(e -> {
            PlayerInfo playerInfo = getCurrentPlayer();
            if (playerInfo != null) onDelete.accept(playerInfo);
        });
    }

    private PlayerInfo getCurrentPlayer() {
        int index = getIndex();
        if (index < 0 || index >= tableView.getItems().size())
            return null;
        return tableView.getItems().get(index);
    }

    @Override
    protected void updateItem(Integer item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
            setGraphic(null);
        } else {
            setGraphic(hBox);
        }
    }
}
