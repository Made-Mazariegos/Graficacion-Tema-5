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


public class MorphingController {

    @FXML
    private Pane paneVisual;

    private Timeline morphTimeline;

    @FXML
    private void onIniciar(ActionEvent event) {
        paneVisual.getChildren().clear();

        Rectangle rect = new Rectangle(100, 100, Color.CORNFLOWERBLUE);
        rect.setX(paneVisual.getPrefWidth() / 2 - 50); // Centrar horizontal
        rect.setY(paneVisual.getPrefHeight() / 2 - 50); // Centrar vertical

        paneVisual.getChildren().add(rect);

        morphTimeline = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(rect.arcWidthProperty(), 0),
                        new KeyValue(rect.arcHeightProperty(), 0)
                ),
                new KeyFrame(Duration.seconds(2),
                        new KeyValue(rect.arcWidthProperty(), 100),
                        new KeyValue(rect.arcHeightProperty(), 100)
                ),
                new KeyFrame(Duration.seconds(4),
                        new KeyValue(rect.arcWidthProperty(), 0),
                        new KeyValue(rect.arcHeightProperty(), 0)
                )
        );

        morphTimeline.setCycleCount(Timeline.INDEFINITE);
        morphTimeline.setAutoReverse(true);
        morphTimeline.play();
    }

    @FXML
    private void onDetener(ActionEvent event) {
        if (morphTimeline != null) {
            morphTimeline.stop();
        }
    }

    @FXML
    private void onVolver(ActionEvent event) {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }
}
