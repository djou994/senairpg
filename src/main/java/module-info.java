module com.senai {
    requires javafx.controls;

    opens com.senai to javafx.fxml;
    exports com.senai;
}
