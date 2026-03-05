module com.academy.player {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.academy.player to javafx.fxml;
    opens com.academy.player.dao to javafx.base;
    opens com.academy.player.dao.player to javafx.base;

    exports com.academy.player;

}