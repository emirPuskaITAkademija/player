package com.academy.player.gui;

import com.academy.player.dao.player.PlayerInfo;
import javafx.scene.control.TableCell;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ColorTableCell extends TableCell<PlayerInfo, Color> {

    private final Rectangle rectangle = new Rectangle(20, 20);

    public ColorTableCell() {
        rectangle.setStroke(Color.BLACK);
    }

    @Override
    protected void updateItem(Color value, boolean empty) {
        super.updateItem(value, empty);
        if(empty || value == null){
            setGraphic(null);
        }else {
            rectangle.setFill(value);
            setGraphic(rectangle);
        }
    }
}
