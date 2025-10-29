package com.example.kontrolinis;

import com.example.kontrolinis.hibernateControl.GenericHibernate;
import com.example.kontrolinis.model.ArtEducationProgram;
import com.example.kontrolinis.model.ProgramType;
import com.example.kontrolinis.model.Technique;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    public ListView<ArtEducationProgram> listOfProgrmas;
    private EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Kontrolinis");
    private GenericHibernate genericHibernate = new GenericHibernate(entityManagerFactory);


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        listOfProgrmas.getItems().addAll(genericHibernate.getAllRecords(ArtEducationProgram.class));
    }

    public void createNew() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("program-form.fxml"));
        Parent parent = fxmlLoader.load();

        FormController formController = fxmlLoader.getController();
        formController.setData(entityManagerFactory);

        Scene scene = new Scene(parent);
        Stage stage = new Stage();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
