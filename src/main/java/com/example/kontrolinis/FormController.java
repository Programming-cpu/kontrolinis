package com.example.kontrolinis;

import com.example.kontrolinis.hibernateControl.GenericHibernate;
import com.example.kontrolinis.model.ArtEducationProgram;
import com.example.kontrolinis.model.ProgramType;
import com.example.kontrolinis.model.Technique;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormController implements Initializable {

    public TextField nameField;
    public ComboBox<ProgramType> typeField;
    public TextField participantField;
    public DatePicker startDateField;
    public DatePicker endDateField;
    public TextArea instructorField;
    public TextField priceField;
    public ComboBox<Technique> techField;
    private EntityManagerFactory entityManagerFactory;
    private GenericHibernate genericHibernate;

    public void setData(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
        this.genericHibernate = new GenericHibernate(entityManagerFactory);
    }

    public void createNewProgram(ActionEvent actionEvent) {
        ArtEducationProgram aep = new ArtEducationProgram(nameField.getText(), typeField.getValue(), Integer.parseInt(participantField.getText()), startDateField.getValue(), endDateField.getValue(), instructorField.getText(), Double.parseDouble(priceField.getText()), techField.getValue());
        genericHibernate.create(aep);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        typeField.getItems().addAll(ProgramType.values());
        techField.getItems().addAll(Technique.values());
    }
}
