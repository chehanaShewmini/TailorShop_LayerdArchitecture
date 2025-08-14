module lk.ijse.tailorshop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;




    opens lk.ijse.tailorshop.controller to javafx.fxml;
    exports lk.ijse.tailorshop;
    opens lk.ijse.tailorshop.dto.tm to javafx.base;

}