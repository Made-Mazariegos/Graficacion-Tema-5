package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.AmbientLight;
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

public class SkeletalController {

    @FXML private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;

    private Group torso, cabeza;
    private Group brazo, antebrazo;
    private Group muslo, pierna;

    private Rotate rotBrazo, rotAntebrazo, rotMuslo, rotPierna;

    private Timeline timeline;

    @FXML
    private void onMostrar() {
        paneVisual.getChildren().clear();

        root3D = new Group();

        // Material óseo translúcido
        PhongMaterial boneMaterial = new PhongMaterial(Color.rgb(245, 245, 245, 0.9));

        // Torso: columna y caja torácica
        Cylinder columna = new Cylinder(10, 120);
        columna.setMaterial(boneMaterial);

        Cylinder cajaTorax = new Cylinder(30, 80);
        cajaTorax.setTranslateY(-20);
        cajaTorax.setMaterial(boneMaterial);

        Cylinder pelvis = new Cylinder(25, 40);
        pelvis.setTranslateY(60);
        pelvis.setMaterial(boneMaterial);

        torso = new Group(columna, cajaTorax, pelvis);

        // Cabeza: esfera para cráneo
        Sphere cabezaS = new Sphere(20);
        cabezaS.setTranslateY(-90);
        cabezaS.setMaterial(boneMaterial);
        cabeza = new Group(cabezaS);

        // Brazo (húmero)
        Cylinder humero = new Cylinder(8, 80);
        humero.setMaterial(boneMaterial);
        brazo = new Group(humero);
        brazo.setTranslateY(-40);

        // Antebrazo (radio)
        Cylinder radio = new Cylinder(6, 60);
        radio.setMaterial(boneMaterial);
        antebrazo = new Group(radio);
        antebrazo.setTranslateY(-40);
        // Anidar antebrazo en brazo
        brazo.getChildren().add(antebrazo);

        // Muslo (fémur)
        Cylinder femur = new Cylinder(9, 90);
        femur.setMaterial(boneMaterial);
        muslo = new Group(femur);
        muslo.setTranslateY(60);

        // Pierna (tibia)
        Cylinder tibia = new Cylinder(7, 70);
        tibia.setMaterial(boneMaterial);
        pierna = new Group(tibia);
        pierna.setTranslateY(60);
        // Anidar pierna en muslo
        muslo.getChildren().add(pierna);

        // Añadir extremidades y cabeza al torso
        torso.getChildren().addAll(brazo, muslo, cabeza);

        // Centrar torso origen 0 para cámara frontal
        torso.setTranslateX(0);
        torso.setTranslateY(0);
        torso.setTranslateZ(0);

        // Crear rotaciones para articulaciones
        rotBrazo = new Rotate(0, 0, -40, 0, Rotate.Z_AXIS);
        rotAntebrazo = new Rotate(0, 0, -30, 0, Rotate.Z_AXIS);
        rotMuslo = new Rotate(0, 0, 30, 0, Rotate.Z_AXIS);
        rotPierna = new Rotate(0, 0, 40, 0, Rotate.Z_AXIS);

        brazo.getTransforms().add(rotBrazo);
        antebrazo.getTransforms().add(rotAntebrazo);
        muslo.getTransforms().add(rotMuslo);
        pierna.getTransforms().add(rotPierna);

        root3D.getChildren().add(torso);

        // Añadir luces para mejor visualización
        AmbientLight ambient = new AmbientLight(Color.rgb(180, 180, 180));
        PointLight pointLight = new PointLight(Color.WHITE);
        pointLight.setTranslateZ(-400);
        pointLight.setTranslateX(0);
        pointLight.setTranslateY(-100);
        root3D.getChildren().addAll(ambient, pointLight);

        // Cámara en vista frontal
        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-600);
        camera.setTranslateX(0);
        camera.setTranslateY(0);
        camera.setNearClip(0.1);
        camera.setFarClip(1000);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.DIMGRAY);

        paneVisual.getChildren().add(subScene);

        // Adaptar tamaño dinámicamente
        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> subScene.setWidth(newVal.doubleValue()));
        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> subScene.setHeight(newVal.doubleValue()));

        // Animación de articulaciones
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(0),
                        new KeyValue(rotBrazo.angleProperty(), 0),
                        new KeyValue(rotAntebrazo.angleProperty(), 0),
                        new KeyValue(rotMuslo.angleProperty(), 0),
                        new KeyValue(rotPierna.angleProperty(), 0)
                ),
                new KeyFrame(Duration.seconds(3),
                        new KeyValue(rotBrazo.angleProperty(), 60),
                        new KeyValue(rotAntebrazo.angleProperty(), 45),
                        new KeyValue(rotMuslo.angleProperty(), -30),
                        new KeyValue(rotPierna.angleProperty(), -40)
                )
        );
        timeline.setAutoReverse(true);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    @FXML
    private void onOcultar() {
        if (timeline != null) timeline.stop();
        paneVisual.getChildren().clear();
    }

    @FXML
    private void onVolver() {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}


