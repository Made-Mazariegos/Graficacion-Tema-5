package com.madesystems.introduccionalaanimacionporcomputadora.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.stream.Collectors;

public class InterpolatedrotoscopingController {
    @FXML
    private Pane paneVisual;

    private Timeline animation;

    // Definición de los puntos de las dos poses de la figura (contorno simple)
    private final double[] pointsStart = {
            150, 150,
            160, 180,
            190, 180,
            165, 200,
            175, 230,
            150, 210,
            125, 230,
            135, 200,
            110, 180,
            140, 180
    };

    private final double[] pointsEnd = {
            160, 140,
            170, 170,
            200, 170,
            175, 190,
            185, 220,
            160, 200,
            135, 220,
            145, 190,
            120, 170,
            150, 170
    };

    @FXML
    private void onIniciar(ActionEvent event) {
        paneVisual.getChildren().clear();
        paneVisual.setStyle("-fx-background-color: #f0f0f0;"); // fondo tipo papel

        Polyline polyline = new Polyline();
        polyline.setStroke(Color.DARKBLUE);
        polyline.setStrokeWidth(3.5);
        polyline.setSmooth(true); // suaviza las esquinas
        polyline.setFill(Color.color(0, 0, 1, 0.15)); // relleno semitransparente
        paneVisual.getChildren().add(polyline);

        animation = new Timeline();
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.setAutoReverse(true);

        final int frames = 60;
        final double durationSeconds = 4;

        // ---------- AJUSTES DE TAMAÑO Y POSICIÓN ----------
        final double scale = 2.0; // Cambia este valor para agrandar (>1) o reducir (<1)
        final double paneWidth = paneVisual.getWidth();
        final double paneHeight = paneVisual.getHeight();

        // calcular centro de la figura original
        double minX = pointsStart[0];
        double maxX = pointsStart[0];
        double minY = pointsStart[1];
        double maxY = pointsStart[1];

        for (int i = 0; i < pointsStart.length; i += 2) {
            if (pointsStart[i] < minX) minX = pointsStart[i];
            if (pointsStart[i] > maxX) maxX = pointsStart[i];
            if (pointsStart[i + 1] < minY) minY = pointsStart[i + 1];
            if (pointsStart[i + 1] > maxY) maxY = pointsStart[i + 1];
        }

        double centerXFigure = (minX + maxX) / 2;
        double centerYFigure = (minY + maxY) / 2;

        // Cambia offsetX y offsetY para mover la figura
        double offsetX = paneWidth / 2 - centerXFigure * scale; // mover horizontal (izq/der)
        double offsetY = paneHeight / 2 - centerYFigure * scale;// mover vertical (arriba/abajo)
        // ---------------------------------------------------

        for (int frame = 0; frame <= frames; frame++) {
            double fraction = frame / (double) frames;
            double[] interpolatedPoints = new double[pointsStart.length];

            // Interpolación punto a punto con pequeño “ruido” para simular trazo manual
            for (int i = 0; i < pointsStart.length; i += 2) {
                double noiseX = (Math.random() - 0.5) * 2 * 0.8;
                double noiseY = (Math.random() - 0.5) * 2 * 0.8;

                // Interpolar X y aplicar escala y offset
                interpolatedPoints[i] = ((pointsStart[i] + fraction * (pointsEnd[i] - pointsStart[i])) * scale) + offsetX + noiseX;

                // Interpolar Y y aplicar escala y offset
                interpolatedPoints[i + 1] = ((pointsStart[i + 1] + fraction * (pointsEnd[i + 1] - pointsStart[i + 1])) * scale) + offsetY + noiseY;
            }

            final double[] pointsCopy = interpolatedPoints;

            KeyFrame kf = new KeyFrame(Duration.seconds(fraction * durationSeconds), e -> {
                polyline.getPoints().clear();
                for (double p : pointsCopy) {
                    polyline.getPoints().add(p);
                }
            });

            animation.getKeyFrames().add(kf);
        }

        animation.play();

    }

    @FXML
    private void onDetener(ActionEvent event) {
        if (animation != null) {
            animation.stop();
        }
    }

    @FXML
    private void onVolver(ActionEvent event) {
        Stage stage = (Stage) paneVisual.getScene().getWindow();
        stage.close();
    }

}

