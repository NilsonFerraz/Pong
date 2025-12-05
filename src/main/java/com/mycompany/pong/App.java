package com.mycompany.pong;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.animation.AnimationTimer;
import javafx.scene.text.Font;
import javafx.scene.input.MouseEvent;
import javafx.application.Application;
import javafx.scene.input.KeyCode;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//import java.awt.event.KeyEvent;
//import java.awt.event.KeyListener;
//import javax.swing.JFrame;

/**
 * JavaFX App
 */
public class App extends Application {
    
    private Circle bola;
    private Rectangle barraDireita;
    private Rectangle barraEsquerda;
    private Text PlacarTextoEsquerdo;
    private Text PlacarTextoDireito;
    private int pontuacaoEsq = 0;
    private int pontuacaoDir = 0;
    
    //fisica do jogo//
    
    private double velocidadex = 3.0;
    private double velocidadey = 3.0;
    
    //tamanho da tela//
    
    private final double LARGURA_TELA = 600;
    private final double ALTURA_TELA = 400;
    private final double RAIO = 15;
    
    //tamanho da barra
    private final double LARGURA_BARRA = 10;
    private final double ALTURA_BARRA = 100;
    

    @Override
    public void start(Stage stage) {
        
        Pane root = new Pane();
        Scene cena = new Scene(root, LARGURA_TELA,ALTURA_TELA, Color.BLACK);
        
        // placar esquerdo  
        pontuacaoEsq = 10;
        PlacarTextoEsquerdo = new Text("Pontos: " + pontuacaoEsq);
        PlacarTextoEsquerdo.setX(20);
        PlacarTextoEsquerdo.setY(30);
        PlacarTextoEsquerdo.setFill(Color.WHITE);
        PlacarTextoEsquerdo.setFont(new Font("Arial", 20));
        
        // placa direito  
        pontuacaoDir = 10;
        PlacarTextoDireito = new Text("Pontos: " + pontuacaoDir);
        PlacarTextoDireito.setX(500);
        PlacarTextoDireito.setY(30);
        PlacarTextoDireito.setFill(Color.WHITE);
        PlacarTextoDireito.setFont(new Font("Arial", 20));
       
        //bola
        bola = new Circle(RAIO, Color.WHITE);
        bola.setCenterX(300);
        bola.setCenterY(200);
        
        //retangulo
        
        barraDireita = new Rectangle();
        
        barraDireita.setWidth(LARGURA_BARRA);
        barraDireita.setHeight(ALTURA_BARRA);
        barraDireita.setX(550);
        barraDireita.setY(50);
        barraDireita.setFill(Color.GREEN); // Define a cor de preenchimento
        barraDireita.setStroke(Color.BLACK); // cor da borda
        barraDireita.setStrokeWidth(1); // espessura da borda

        barraEsquerda = new Rectangle();
        
        barraEsquerda.setWidth(LARGURA_BARRA);
        barraEsquerda.setHeight(ALTURA_BARRA);
        barraEsquerda.setX(50);
        barraEsquerda.setY(50);
        barraEsquerda.setFill(Color.RED); // Define a cor de preenchimento
        barraEsquerda.setStroke(Color.BLACK); // Define a cor da borda
        barraEsquerda.setStrokeWidth(2); // Define a espessura da borda
        
        cena.setOnKeyPressed(event -> {
     
        if (event.getCode() == KeyCode.UP) {
            double novaY = barraDireita.getY() - 20;
            if (novaY >= 0) {  // não deixa subir além do topo
                barraDireita.setY(novaY);
            } else {
                barraDireita.setY(0);  // cola no topo se tentar passar
            }
        }
        else if (event.getCode() == KeyCode.DOWN) {
            double novaY = barraDireita.getY() + 20;
            if (novaY <= ALTURA_TELA - ALTURA_BARRA) {  // não deixa descer além do fundo
                barraDireita.setY(novaY);
            } else {
                barraDireita.setY(ALTURA_TELA - ALTURA_BARRA);  // cola no fundo
            }
        }
        if (event.getCode() == KeyCode.W) {
            double novaY = barraEsquerda.getY() - 20;
            if (novaY >= 0) {
                barraEsquerda.setY(novaY);
            } else {
                barraEsquerda.setY(0);
            }
        }
        else if (event.getCode() == KeyCode.S) {
            double novaY = barraEsquerda.getY() + 20;
            if (novaY <= ALTURA_TELA - ALTURA_BARRA) {
                barraEsquerda.setY(novaY);
            } else {
                barraEsquerda.setY(ALTURA_TELA - ALTURA_BARRA);
            }
        }
    });
                 
        root.getChildren().addAll(bola, barraDireita, barraEsquerda, 
                PlacarTextoEsquerdo, PlacarTextoDireito);
        stage.setScene(cena);
        stage.show();
        
        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long agora) {
                atualizaFisica();
            }
        };
        gameLoop.start();
    }

    private void atualizaFisica(){
    bola.setCenterX(bola.getCenterX() + velocidadex);
    bola.setCenterY(bola.getCenterY() + velocidadey);

    // Colisão com as paredes laterais
    if (bola.getCenterX() >= (LARGURA_TELA - RAIO)) {
        // Bola bateu na parede direita → jogador DIREITO perde 1 ponto
        pontuacaoDir--;
        PlacarTextoDireito.setText("Pontos: " + pontuacaoDir);
        velocidadex *= -1;  // rebate
        bola.setCenterX(LARGURA_TELA - RAIO - 1); // evita ficar grudada
    }
    if (bola.getCenterX() <= RAIO) {
        // Bola bateu na parede esquerda → jogador ESQUERDO perde 1 ponto
        pontuacaoEsq--;
        PlacarTextoEsquerdo.setText("Pontos: " + pontuacaoEsq);
        velocidadex *= -1;  // rebate
        bola.setCenterX(RAIO + 1); // evita ficar grudada
    }

    //Colisão com topo e fundo
    if (bola.getCenterY() >= (ALTURA_TELA - RAIO) || bola.getCenterY() <= RAIO){
        velocidadey *= -1;
    }

    //COLISÃO COM AS BARRAS
    //Barra Esquerda
    if (bola.getCenterX() - RAIO <= barraEsquerda.getX() + LARGURA_BARRA &&
        bola.getCenterX() + RAIO >= barraEsquerda.getX() &&
        bola.getCenterY() - RAIO <= barraEsquerda.getY() + ALTURA_BARRA &&
        bola.getCenterY() + RAIO >= barraEsquerda.getY()) {
        
        velocidadex = Math.abs(velocidadex); // garante que vai para a direita
        pontuacaoEsq++; // +1 ponto para o jogador esquerdo
        PlacarTextoEsquerdo.setText("Pontos: " + pontuacaoEsq);
    }

    //Barra Direita
    if (bola.getCenterX() - RAIO <= barraDireita.getX() + LARGURA_BARRA &&
        bola.getCenterX() + RAIO >= barraDireita.getX() &&
        bola.getCenterY() - RAIO <= barraDireita.getY() + ALTURA_BARRA &&
        bola.getCenterY() + RAIO >= barraDireita.getY()) {
        
        velocidadex = -Math.abs(velocidadex); // garante que vai para a esquerda
        pontuacaoDir++; // +1 ponto para o jogador direito
        PlacarTextoDireito.setText("Pontos: " + pontuacaoDir);
    }
}

    public static void main(String[] args) {
        launch();
    }

}