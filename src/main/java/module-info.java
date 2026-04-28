module org.example.cs_oopproject_java_hotelmanagment_test {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.cs_oopproject_java_hotelmanagment_test to javafx.fxml;
    exports org.example.cs_oopproject_java_hotelmanagment_test;
}