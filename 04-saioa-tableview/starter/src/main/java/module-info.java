module eus.liburutegia {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports eus.liburutegia;

    opens eus.liburutegia.controller to javafx.fxml;
    opens eus.liburutegia.model to javafx.base;
}