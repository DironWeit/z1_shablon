module examole.z1_shablon {
    requires javafx.controls;
    requires javafx.fxml;


    opens examole.z1_shablon to javafx.fxml;
    exports examole.z1_shablon;
}