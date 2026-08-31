package com.ilbeniamelo.openworld;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

/**
 * MainActivity - Atividade principal do jogo
 * Renderização 3D e lógica do mundo aberto
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Inicializar engine 3D
        initializeGameEngine();
    }

    private void initializeGameEngine() {
        System.out.println("🎮 OpenWorld 3D Simulation iniciado!");
        System.out.println("📱 Versão Android: 10 (API 29+)");
    }
}