package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SubScene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MorphController {

    @FXML
    private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;
    private Sphere sphere;
    private Rotate rotateY;
    private Timeline morphTimeline;
    private AnimationTimer rotateTimer;

    @FXML
    private void onIniciar() {
        paneVisual.getChildren().clear();

        root3D = new Group();

        sphere = new Sphere(50);

        // Material naranja para la esfera
        PhongMaterial material = new PhongMaterial(Color.ORANGE);
        sphere.setMaterial(material);

        root3D.getChildren().add(sphere);

        // Iluminación ambiental para que la esfera se vea
        AmbientLight ambientLight = new AmbientLight(Color.WHITE);
        root3D.getChildren().add(ambientLight);

        // Luz puntual para efectos de sombra y resaltados
        PointLight pointLight = new PointLight(Color.WHITE);
        root3D.getChildren().add(pointLight);

        rotateY = new Rotate(0, Rotate.Y_AXIS);
        root3D.getTransforms().add(rotateY);

        camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(1000.0);
        camera.setTranslateZ(-400);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.LIGHTGRAY);

        paneVisual.getChildren().add(subScene);

        // Ajustar tamaño del SubScene y posición de objetos cada vez que el panel cambie de tamaño
        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setWidth(newVal.doubleValue());
            sphere.setTranslateX(newVal.doubleValue() / 2);
            pointLight.setTranslateX(newVal.doubleValue() / 2);
        });

        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setHeight(newVal.doubleValue());
            sphere.setTranslateY(newVal.doubleValue() / 2);
            pointLight.setTranslateY(newVal.doubleValue() / 2);
        });

        // Posicionar inicialmente al centro
        sphere.setTranslateX(paneVisual.getWidth() / 10);
        sphere.setTranslateY(paneVisual.getHeight() / 10);
        pointLight.setTranslateX(paneVisual.getWidth() / 10);
        pointLight.setTranslateY(paneVisual.getHeight() / 10);
        pointLight.setTranslateZ(-300);

        // Animación de rotación continua
        rotateTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateY.setAngle((rotateY.getAngle() + 0.5) % 360);
            }
        };
        rotateTimer.start();

        // Animación morph: cambiar radio de esfera
        KeyValue kvGrow = new KeyValue(sphere.radiusProperty(), 120, Interpolator.EASE_BOTH);
        KeyFrame kfGrow = new KeyFrame(Duration.seconds(2), kvGrow);
        KeyValue kvShrink = new KeyValue(sphere.radiusProperty(), 50, Interpolator.EASE_BOTH);
        KeyFrame kfShrink = new KeyFrame(Duration.seconds(4), kvShrink);

        morphTimeline = new Timeline(kfGrow, kfShrink);
        morphTimeline.setCycleCount(Animation.INDEFINITE);
        morphTimeline.setAutoReverse(true);
        morphTimeline.play();
    }

    @FXML
    private void onDetener() {
        if (morphTimeline != null) {
            morphTimeline.stop();
        }
        if (rotateTimer != null) {
            rotateTimer.stop();
        }
        paneVisual.getChildren().clear();
    }

    @FXML
    private void onVolver() {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }
}
