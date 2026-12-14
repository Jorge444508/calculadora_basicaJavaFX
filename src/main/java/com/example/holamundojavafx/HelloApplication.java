package com.example.holamundojavafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;


public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Label etiqueta = new Label("Mini calculadora");
        Label resultado = new Label("");
        Label saltodelinea1 = new Label("");
        Label saltodelinea2 = new Label("");
        Label saltodelinea3 = new Label("");
        Label saltodelinea4 = new Label("");
        Label mostrarDatos=new Label("");
        Button btnLimpiar = new Button("Limpiar campo");
        Button btnCalcularmulti = new Button("Multiplicacion");
        Button btnCalcularSuma = new Button("Suma");
        Button btnCalcularResta = new Button("Resta");
        Button btnCalcularDivicion = new Button("Divicion");

        TextField campo1 = new TextField();
        TextField campo2 = new TextField();

        campo1.setPrefWidth(80);
        campo1.setMaxWidth(80);

        campo2.setPrefWidth(80);
        campo2.setMaxWidth(80);

        btnLimpiar.setOnAction(evento -> {
            mostrarDatos.setText("");
            resultado.setText("");
            campo1.setText("");
            campo2.setText("");
        });

        btnCalcularmulti.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a * b;
            resultado.setText(String.valueOf(c));
            mostrarDatos.setText(a+"*"+b);
        });

        btnCalcularSuma.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a + b;
            resultado.setText(String.valueOf(c));
            mostrarDatos.setText(a+"+"+b);
        });

        btnCalcularResta.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a - b;
            resultado.setText(String.valueOf(c));
            mostrarDatos.setText(a+"-"+b);
        });

        btnCalcularDivicion.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            mostrarDatos.setText(a+"/"+b);
            if (a==0 || b==0){
                resultado.setText("No se puede dividir para 0");
            }else {
                int c = a / b;
                resultado.setText(String.valueOf(c));
            }
        });

        VBox contenedor = new VBox();

        contenedor.getChildren().add(etiqueta);
        contenedor.getChildren().add(btnCalcularSuma);
        contenedor.getChildren().add(btnCalcularResta);
        contenedor.getChildren().add(saltodelinea4);
        contenedor.getChildren().add(btnCalcularmulti);
        contenedor.getChildren().add(btnCalcularDivicion);

        contenedor.getChildren().add(saltodelinea1);
        contenedor.getChildren().add(mostrarDatos);
        contenedor.getChildren().add(saltodelinea3);
        contenedor.getChildren().add(resultado);

        contenedor.getChildren().add(campo1);
        contenedor.getChildren().add(campo2);
        contenedor.getChildren().add(saltodelinea2);
        contenedor.getChildren().add(btnLimpiar);

        Scene escena = new Scene(contenedor, 600, 400);

        stage.setTitle("Mi primera aplicacion");
        stage.setScene(escena);
        stage.show();
    }
}