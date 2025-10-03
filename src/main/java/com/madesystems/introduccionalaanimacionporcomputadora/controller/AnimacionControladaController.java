package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.SubScene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;


public class AnimacionControladaController {

    @FXML private Pane paneVisual;
    @FXML private Button btnIniciar;
    @FXML private Button btnDetener;
    @FXML private Button btnVolver;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;

    private Box box;

    private AnimationTimer animationTimer;
    private double rotationSpeed = 1.0;

    private double currentAngleY = 0;
    private double currentAngleX = 0;

    @FXML
    private void initialize() {
        root3D = new Group();

        box = new Box(30, 30, 30);
        PhongMaterial material = new PhongMaterial(Color.CORNFLOWERBLUE);
        box.setMaterial(material);
        root3D.getChildren().add(box);

        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-100); // alejar cámara
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);

        subScene = new SubScene(root3D, 600, 400, true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.LIGHTGRAY);

        // Aquí lo metes al pane
        paneVisual.getChildren().add(subScene);

        //  Ajustar dinámicamente al tamaño del Pane
        subScene.widthProperty().bind(paneVisual.widthProperty());
        subScene.heightProperty().bind(paneVisual.heightProperty());

        animationTimer = new AnimationTimer() {
            private long lastUpdate = 0;
            @Override
            public void handle(long now) {
                if (lastUpdate > 0) {
                    double elapsedSeconds = (now - lastUpdate) / 1_000_000_000.0;
                    currentAngleY += rotationSpeed * 50 * elapsedSeconds;
                    currentAngleX += rotationSpeed * 30 * elapsedSeconds;
                    box.getTransforms().clear();
                    box.getTransforms().addAll(
                            new Rotate(currentAngleX, Rotate.X_AXIS),
                            new Rotate(currentAngleY, Rotate.Y_AXIS));
                }
                lastUpdate = now;
            }
        };
}

    @FXML
    private void onIniciar() {
        animationTimer.start();
    }

    @FXML
    private void onDetener() {
        animationTimer.stop();
    }

    @FXML
    private void onVolver() {
        animationTimer.stop();
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void onRotateLeft() {
        currentAngleY -= 15;
        updateRotation();
    }

    @FXML
    private void onRotateRight() {
        currentAngleY += 15;
        updateRotation();
    }

    @FXML
    private void onRotateUp() {
        currentAngleX -= 15;
        updateRotation();
    }

    @FXML
    private void onRotateDown() {
        currentAngleX += 15;
        updateRotation();
    }

    @FXML
    private void onSpeedChanged(Slider slider) {
        rotationSpeed = slider.getValue();
    }

    private void updateRotation() {
        box.getTransforms().clear();
        box.getTransforms().addAll(
                new Rotate(currentAngleX, Rotate.X_AXIS),
                new Rotate(currentAngleY, Rotate.Y_AXIS)
        );
    }
}
