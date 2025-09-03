package com.example.vestir_personaje;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // Variables para las partes del personaje
    private ImageView ivBase, ivTop, ivBottom, ivHair;
    // Variables para los items del inventario
    private ImageView itemTop, itemBottom, itemHair;
    // Botones para quitar prendas
    private Button btnClearTop, btnClearBottom, btnClearHair, btnReset;
    private ProgressBar progressCircle;
    private TextView tvStatus;
    private Handler handler = new Handler(Looper.getMainLooper());
    // Variable para evitar descargas simultáneas
    private boolean downloading = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Inicializar elementos del personaje
        ivBase   = findViewById(R.id.ivBase);
        ivTop    = findViewById(R.id.ivTop);
        ivBottom = findViewById(R.id.ivBottom);
        ivHair   = findViewById(R.id.ivHair);
        // Inicializar items del inventario
        itemTop    = findViewById(R.id.itemTop);
        itemBottom = findViewById(R.id.itemBottom);
        itemHair   = findViewById(R.id.itemHair);
        // Inicializar botones
        btnClearTop    = findViewById(R.id.btnClearTop);
        btnClearBottom = findViewById(R.id.btnClearBottom);
        btnClearHair   = findViewById(R.id.btnClearHair);
        btnReset       = findViewById(R.id.btnReset);
        // Inicializar elementos de progreso
        progressCircle = findViewById(R.id.progressCircle);
        tvStatus       = findViewById(R.id.tvStatus);
        // Establecer imagen base del personaje
        ivBase.setImageResource(R.drawable.stive);
        // Configurar listeners para vestir
        itemTop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDownload("top", R.drawable.arriba);
            }
        });
        itemBottom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDownload("bottom", R.drawable.abajo);
            }
        });
        itemHair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDownload("hair", R.drawable.cabello);
            }
        });
        // Aqui se configura los listeners para quitar las prendas
        btnClearTop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivTop.setImageDrawable(null); 
                tvStatus.setText("Quitado: arriba");
            }
        });
        btnClearBottom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivBottom.setImageDrawable(null); 
                tvStatus.setText("Quitado: abajo");
            }
        });
        btnClearHair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivHair.setImageDrawable(null); 
                tvStatus.setText("Quitado: cabello");
            }
        });

        // Configurar boton reset
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivTop.setImageDrawable(null);
                ivBottom.setImageDrawable(null);
                ivHair.setImageDrawable(null);
                tvStatus.setText("Listo");
            }
        });
    }

    // Metodo que simula descraga con hilo
    private void startDownload(String slot, int resId) {
        if (downloading) { 
            tvStatus.setText("Espera: descargando..."); 
            return; 
        }

        downloading = true;
        progressCircle.setVisibility(View.VISIBLE);
        progressCircle.setProgress(0);
        tvStatus.setText("Descargando... 0%");

        // Crear hilo para descarga
        Thread downloadThread = new Thread(new Runnable() {
            @Override
            public void run() {
                // Simular progreso
                for (int progress = 0; progress <= 100; progress += 5) {
                    final int currentProgress = progress;
                    
                    // Actualizar UI desde hilo principal
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            progressCircle.setProgress(currentProgress);
                            tvStatus.setText("Descargando... " + currentProgress + "%");
                        }
                    });
                    
                    try { 
                        Thread.sleep(50); 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                
                // Aplicar prenda cuando termina
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        applySlot(slot, resId);
                        progressCircle.setVisibility(View.GONE);
                        tvStatus.setText("Aplicado ✔");
                        downloading = false;
                    }
                });
            }
        });
        
        downloadThread.start();
    }

    // Metodo que pone la ropa al personaje
    private void applySlot(String slot, int resId) {
        if ("top".equals(slot)) {
            ivTop.setImageResource(resId);
        } else if ("bottom".equals(slot)) {
            ivBottom.setImageResource(resId);
        } else if ("hair".equals(slot)) {
            ivHair.setImageResource(resId);
        }
    }
}
