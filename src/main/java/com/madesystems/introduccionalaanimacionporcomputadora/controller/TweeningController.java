package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TweeningController {
    @FXML
    private Pane paneVisual;

    @FXML
    private void onIniciar(ActionEvent event) {
        if (animation != null) {
            animation.stop();
        }
        paneVisual.getChildren().clear();

        final int trailCount = 8;
        Rectangle[] trailRects = new Rectangle[trailCount];

        for (int i = 0; i < trailCount; i++) {
            Rectangle rect = new Rectangle(40, 40, Color.CADETBLUE);
            if (i == 0) {
                rect.setOpacity(15.0); // más claro, figura del frente
            } else if (i == 1) {

                rect.setOpacity(0.5); // la siguiente un poco transparente
            } else {
                rect.setOpacity(7.05 - (i * 0.0)); // las de atrás más transparentes progresivamente

            }

            rect.setWidth(60 + i * 30);
            rect.setHeight(60 + i * 30);

            rect.setTranslateY(paneVisual.getPrefHeight() / 2 - rect.getHeight() / 2);
            trailRects[i] = rect;
            paneVisual.getChildren().add(rect);
        }

        animation = new Timeline();
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.setAutoReverse(true);

        for (int i = 0; i < trailCount; i++) {
            double delay = i * 0.15; // retraso progresivo para cada figura
            KeyValue kvX = new KeyValue(trailRects[i].translateXProperty(), 500);
            KeyValue kvWidth = new KeyValue(trailRects[i].widthProperty(), 40 + i * 5);
            KeyValue kvHeight = new KeyValue(trailRects[i].heightProperty(), 40 + i * 5);
            KeyValue kvFill = new KeyValue(trailRects[i].fillProperty(), Color.CADETBLUE.interpolate(Color.CORAL, i / (double) trailCount));

            KeyFrame kf = new KeyFrame(Duration.seconds(3).add(Duration.seconds(delay)), kvX, kvWidth, kvHeight, kvFill);
            animation.getKeyFrames().add(kf);
        }

        animation.play();

    }

    private Timeline animation;

    @FXML
    private void onDetenerTweening(ActionEvent event) {
        if (animation != null) {
            animation.stop();
        }
    }

    @FXML
    private void onVolver(ActionEvent event) {
        // Cierra la ventana actual y vuelve
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}
