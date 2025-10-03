package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.stage.Stage;

public class MotionCaptureController {
    @FXML
    private Pane paneVisual;

    private AnimationTimer walkAnimation;
    private Group figure;

    // Partes que se van a animar
    private Cylinder leftArm, rightArm, leftLeg, rightLeg;
    private Sphere leftFoot, rightFoot;

    // Variables de animación
    private double stepAngle = 0;
    private double posX = 0;

    @FXML
    private void onIniciar(ActionEvent event) {
        paneVisual.getChildren().clear();

        PhongMaterial material = new PhongMaterial(Color.LIGHTBLUE);

        figure = new Group();

        // Cabeza
        Sphere head = new Sphere(20);
        head.setMaterial(material);
        head.setTranslateY(-120);

        // Torso
        Cylinder torso = new Cylinder(5, 100);
        torso.setMaterial(material);
        torso.setTranslateY(-70);

        // Brazos
        leftArm = new Cylinder(3, 60);
        leftArm.setMaterial(material);
        leftArm.setTranslateX(-50);
        leftArm.setTranslateY(-70);
        leftArm.setRotate(90);

        rightArm = new Cylinder(3, 60);
        rightArm.setMaterial(material);
        rightArm.setTranslateX(50);
        rightArm.setTranslateY(-70);
        rightArm.setRotate(90);

        // Manos
        Sphere leftHand = new Sphere(6);
        leftHand.setMaterial(material);
        leftHand.setTranslateX(-80);
        leftHand.setTranslateY(-70);

        Sphere rightHand = new Sphere(6);
        rightHand.setMaterial(material);
        rightHand.setTranslateX(80);
        rightHand.setTranslateY(-70);

        // Piernas
        leftLeg = new Cylinder(4, 80);
        leftLeg.setMaterial(material);
        leftLeg.setTranslateX(-20);
        leftLeg.setTranslateY(0);

        rightLeg = new Cylinder(4, 80);
        rightLeg.setMaterial(material);
        rightLeg.setTranslateX(20);
        rightLeg.setTranslateY(0);

        // Pies
        leftFoot = new Sphere(7);
        leftFoot.setMaterial(material);
        leftFoot.setTranslateX(-20);
        leftFoot.setTranslateY(50);

        rightFoot = new Sphere(7);
        rightFoot.setMaterial(material);
        rightFoot.setTranslateX(20);
        rightFoot.setTranslateY(50);

        // Añadir todo al grupo
        figure.getChildren().addAll(
                head, torso,
                leftArm, rightArm,
                leftHand, rightHand,
                leftLeg, rightLeg,
                leftFoot, rightFoot
        );

        // Centrar figura
        figure.setLayoutX(paneVisual.getWidth() / 2);
        figure.setLayoutY(paneVisual.getHeight() / 2);

        paneVisual.getChildren().add(figure);

        // Animación tipo caminar
        walkAnimation = new AnimationTimer() {
            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (lastUpdate > 0) {
                    double delta = (now - lastUpdate) / 1_000_000_000.0;
                    stepAngle += delta * 3; // velocidad caminar
                    posX += delta * 20; // avance hacia adelante
                }
                lastUpdate = now;

                double swing = Math.sin(stepAngle) * 20;

                // Oscilar brazos
                leftArm.setRotate(90 + swing);
                rightArm.setRotate(90 - swing);

                // Oscilar piernas
                leftLeg.setRotate(swing);
                rightLeg.setRotate(-swing);

                // Mover pies un poquito
                leftFoot.setTranslateY(50 - Math.max(0, Math.sin(stepAngle) * 10));
                rightFoot.setTranslateY(50 - Math.max(0, Math.sin(stepAngle + Math.PI) * 10));

                // Trasladar figura hacia adelante
                figure.setLayoutX(paneVisual.getWidth() / 2 + posX);
            }
        };

        walkAnimation.start();
    }

    @FXML
    private void onDetener(ActionEvent event) {
        if (walkAnimation != null) {
            walkAnimation.stop();
        }
    }

    @FXML
    private void onVolver(ActionEvent event) {
        if (walkAnimation != null) {
            walkAnimation.stop();
        }
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}








