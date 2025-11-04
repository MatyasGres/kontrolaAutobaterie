module gres.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens gres.kontrolaautobaterie to javafx.fxml;
    exports gres.kontrolaautobaterie;
}