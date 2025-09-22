module com.example.testejfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
   //requires com.example.testejfx;

    opens com.arvoreBi.testejfx to javafx.fxml;
    exports com.arvoreBi.testejfx;
    exports com.arvoreBi.testejfx.Views;
    opens com.arvoreBi.testejfx.Views to javafx.fxml;
    exports com.arvoreBi.testejfx.Controllers;
    opens com.arvoreBi.testejfx.Controllers to javafx.fxml;
}