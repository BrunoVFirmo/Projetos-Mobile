package br.com.aula02.mp3playerciclodevida;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private Button btPlayPause;
    private Boolean isplaying = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btPlayPause = findViewById(R.id.tb_play_pause);

        mediaPlayer = MediaPlayer.create(this, R.raw.mymusic);
        //Iniciando o MediaPlayer com um arquivo de audio local.
        btPlayPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mediaPlayer.isPlaying()) {
                    pauseMusic();
                }else{
                    playMusic();
                }
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        //se a musica estava tocando antes de parar a activity
        if(isplaying){
            playMusic();
        }
    }

    @Override
    protected void onStop() {
        //pausa a musica quando a activity sai de foco
        super.onStop();
        if (mediaPlayer.isPlaying()) {
            pauseMusic();
            isplaying=true;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //Libera recurso do MediaPlayer quando a activity
        if (mediaPlayer != null){
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    private void playMusic(){
        if (mediaPlayer !=null){
            mediaPlayer.start();
            btPlayPause.setText("Pause");
            isplaying = true;
        }
    }

    private void pauseMusic(){
        if (mediaPlayer !=null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            btPlayPause.setText("Play");
            isplaying = false;
        }
    }
}