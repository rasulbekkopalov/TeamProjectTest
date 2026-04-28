package org.example.cs_oopproject_java_hotelmanagment_test;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Launcher extends Application{
    public void start(Stage stage) throws Exception{
        GridPane gridPane=new GridPane(12,12);
        Scene scene=new Scene(gridPane, 333,333);
        stage.setScene(scene);
        stage.show();
    }
}
