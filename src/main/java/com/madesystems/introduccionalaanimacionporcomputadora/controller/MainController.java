package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainController {
    private void abrirVentana(String fxmlFile, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/madesystems/introduccionalaanimacionporcomputadora/" + fxmlFile));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onMorphing(ActionEvent event) {
        abrirVentana("morphing-view.fxml", "Morphing");
    }

    @FXML
    private void onOnionSkinning(ActionEvent event) {
        abrirVentana("onionskinning-view.fxml", "Onion Skinning");
    }

    @FXML
    private void onInterpolatedrotoscoping(ActionEvent event) {
        abrirVentana("interpolatedrotoscoping-view.fxml", "Interpolatedrotoscoping");
    }
    @FXML
    private void onCelShaded(ActionEvent event) {
        abrirVentana("celshaded-view.fxml", "Cel-Shaded");
    }

    @FXML
    private void onSkeletal(ActionEvent event) {
        abrirVentana("skeletal-view.fxml", "Skeletal");
    }

    @FXML
    private void onMotionCapture(ActionEvent event) {
        abrirVentana("motioncapture-view.fxml", "Motion Capture");
    }

    @FXML
    private void onCrowds(ActionEvent event) {
        abrirVentana("crowds-view.fxml", "Crowds");
    }

    @FXML
    private void onAnimacionControlada(ActionEvent event) {
        abrirVentana("animacioncontrolada-view.fxml", "Animación Controlada");
    }
    @FXML
    private void onTweening(ActionEvent event) {
        abrirVentana("tweening-view.fxml", "Tweening");
    }

    @FXML
    private void onMorph(ActionEvent event) {
        abrirVentana("morph-view.fxml", "Morph");
    }
}
