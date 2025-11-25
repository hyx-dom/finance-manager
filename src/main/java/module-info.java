module com.finance.financemanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.finance.financemanager to javafx.fxml;
    exports com.finance.financemanager;
}