package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SubScene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;

public class CrowdsController {

    @FXML private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;

    private static final int NUM_CROWDS = 50;

    private Group[] crowdEntities;  // Ahora cada entidad es un Group (esfera + palo)
    private Timeline[] timelines;

    private Random rand = new Random();

    @FXML
    private void onSimular() {
        paneVisual.getChildren().clear();

        root3D = new Group();
        crowdEntities = new Group[NUM_CROWDS];
        timelines = new Timeline[NUM_CROWDS];

        PhongMaterial headMaterial = new PhongMaterial(Color.LIGHTBLUE);
        PhongMaterial bodyMaterial = new PhongMaterial(Color.DARKBLUE);

        for (int i = 0; i < NUM_CROWDS; i++) {
            // Cabeza como esfera
            Sphere head = new Sphere(5);
            head.setMaterial(headMaterial);
            head.setTranslateY(-10);

            // Cuerpo como cilindro (palito)
            Cylinder body = new Cylinder(2, 20);
            body.setMaterial(bodyMaterial);

            // Grupo que contiene cabeza y cuerpo
            Group person = new Group(body, head);

            // Posición inicial aleatoria
            double x = rand.nextDouble() * 600 - 300;
            double y = 0;
            double z = rand.nextDouble() * 400 - 200;

            person.setTranslateX(x);
            person.setTranslateY(y);
            person.setTranslateZ(z);

            crowdEntities[i] = person;
            root3D.getChildren().add(person);

            // Animación aleatoria simple de caminar
            Timeline timeline = new Timeline(
                    new KeyFrame(Duration.seconds(0),
                            new KeyValue(person.translateXProperty(), x),
                            new KeyValue(person.translateZProperty(), z),
                            new KeyValue(person.rotateProperty(), 0)),
                    new KeyFrame(Duration.seconds(2 + rand.nextDouble()*2),
                            new KeyValue(person.translateXProperty(), x + rand.nextDouble()*40 - 20),
                            new KeyValue(person.translateZProperty(), z + rand.nextDouble()*40 - 20),
                            new KeyValue(person.rotateProperty(), rand.nextDouble()*360))
            );
            timeline.setAutoReverse(true);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();

            timelines[i] = timeline;
        }

        // Cámara en vista inclinada para mejor perspectiva
        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-800);
        camera.setTranslateY(-200);
        camera.setNearClip(0.1);
        camera.setFarClip(2000);
        camera.setRotationAxis(Rotate.X_AXIS);
        camera.setRotate(-20);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.DARKSLATEGRAY);

        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateZ(-600);
        light.setTranslateY(-300);
        root3D.getChildren().add(light);

        paneVisual.getChildren().add(subScene);

        // Ajuste responsable al redimensionar
        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> subScene.setWidth(newVal.doubleValue()));
        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> subScene.setHeight(newVal.doubleValue()));
    }

    @FXML
    private void onDetener() {
        for (Timeline t: timelines) {
            if(t!=null) t.stop();
        }
        paneVisual.getChildren().clear();
    }

    @FXML
    private void onVolver() {
        for (Timeline t : timelines) {
            if (t != null) t.stop();
        }
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }
}
