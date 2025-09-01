package com.example.handlerprogresspractica;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnIniciarDescarga;
    private ProgressBar progressBarDescarga;
    private TextView tvEstadoDescarga;

    private Handler handler=new Handler(Looper.myLooper());
    private boolean estado=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
       btnIniciarDescarga=findViewById(R.id.btnDescarga);
       progressBarDescarga=findViewById(R.id.progBarArchivo);
       tvEstadoDescarga=findViewById(R.id.tvTitulo);

       btnIniciarDescarga.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               if(estado)return;
               estado=true;
               progressBarDescarga.setProgress(0);
               tvEstadoDescarga.setText(R.string.tv_iniciando_descarga);
               Thread thread = new Thread(){
                   @Override
                   public void run (){
                       try{
                           for (int i = 1; i <=100; i++) {
                               Thread.sleep(100);
                               int progress=i;

                               //empieza la descarga y notifica a la UI con el handler
                               handler.post(new Runnable() {
                                   @Override
                                   public void run() {
                                       progressBarDescarga.setProgress(progress);
                                       tvEstadoDescarga.setText("Descargando..."+progress+"%");
                                   }
                               });

                           }

                           handler.post(new Runnable() {
                               @Override
                               public void run() {
                                   tvEstadoDescarga.setText(R.string.descarga_completada );
                                   progressBarDescarga.setProgress(100);
                                   estado=false;
                               }
                           });
                       }catch (Exception e){
                           e.printStackTrace();
                       }

                   }


               };
               thread.start();
           }
       });
    }
}