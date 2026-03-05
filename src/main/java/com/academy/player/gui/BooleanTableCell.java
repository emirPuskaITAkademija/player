package com.academy.player.gui;

import com.academy.player.dao.player.PlayerInfo;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;

public class BooleanTableCell extends TableCell<PlayerInfo, Boolean> {

    private final CheckBox checkBox = new CheckBox();

    public BooleanTableCell() {
        checkBox.setDisable(false);
    }

    @Override
    protected void updateItem(Boolean value, boolean empty) {
        super.updateItem(value, empty);
        if (empty || value == null) {
            setGraphic(null);
        } else {
            checkBox.setSelected(value);
            setGraphic(checkBox);
        }
    }
}
