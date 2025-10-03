package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class OnionSkinningController {

    @FXML
    private Pane paneVisual;

    private Timeline animation;

    @FXML
    private void onActivar(ActionEvent event) {
        if (animation != null) {
            animation.stop();
        }

        paneVisual.getChildren().clear();

        int skinCount = 5;
        Circle[] circles = new Circle[skinCount];

        for (int i = 0; i < skinCount; i++) {
            Circle circle = new Circle(40, Color.BLUE);
            circle.setOpacity(0.2 * (skinCount - i));
            circle.setTranslateX(-20 * i);
            circle.setTranslateY(-20 * i);
            circles[i] = circle;
            paneVisual.getChildren().add(circle);
        }

        animation = new Timeline();
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.setAutoReverse(true);

        for (int i = 0; i < skinCount; i++) {
            double delay = i * 0.1;
            KeyValue kvX = new KeyValue(circles[i].translateXProperty(), 300 - 20 * i);
            KeyValue kvY = new KeyValue(circles[i].translateYProperty(), 200 - 20 * i);
            KeyFrame kf = new KeyFrame(Duration.seconds(4).add(Duration.seconds(delay)), kvX, kvY);
            animation.getKeyFrames().add(kf);
        }

        animation.play();
    }

    @FXML
    private void onDesactivar(ActionEvent event) {
        if (animation != null) {
            animation.stop();
        }
        paneVisual.getChildren().clear();
    }

    @FXML
    private void onVolver(ActionEvent event) {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}
