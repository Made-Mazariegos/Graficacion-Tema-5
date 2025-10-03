package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.SubScene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class CelShadedController {
    @FXML
    private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;
    private Sphere sphere;
    private AnimationTimer timer;
    private Rotate rotateY;

    @FXML
    private void onAplicar() {
        paneVisual.getChildren().clear();

        root3D = new Group();

        sphere = new Sphere(100);

        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.DODGERBLUE);

        sphere.setMaterial(material);
        sphere.setDrawMode(DrawMode.FILL);

        root3D.getChildren().add(sphere);

        // Crear la rotación y agregarla al grupo raíz
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        root3D.getTransforms().add(rotateY);

        camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(1000.0);
        camera.setTranslateZ(-500);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.LIGHTGRAY);

        paneVisual.getChildren().add(subScene);

        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setWidth(newVal.doubleValue());
        });

        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setHeight(newVal.doubleValue());
        });

        // Iniciar animación para rotar
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateY.setAngle((rotateY.getAngle() + 0.5) % 360);
            }
        };
        timer.start();

    }

    @FXML
    private void onQuitar() {
        if (timer != null) {
            timer.stop();
        }
        paneVisual.getChildren().clear();
    }

    @FXML
    private void onVolver() {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}
