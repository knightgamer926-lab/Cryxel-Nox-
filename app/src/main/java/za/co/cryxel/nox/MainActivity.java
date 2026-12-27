package za.co.cryxel.nox;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import com.google.common.util.concurrent.ListenableFuture;

public class MainActivity extends Activity {
    private static final int PICK_AUDIO = 100;
    private ListenableFuture<MediaController> future;
    private MediaController controller;
    private TextView status;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout panel = new LinearLayout(this); panel.setOrientation(LinearLayout.VERTICAL); panel.setPadding(42,70,42,42); panel.setBackgroundColor(Color.rgb(15,13,29));
        TextView title = new TextView(this); title.setText("CRYXEL NOX"); title.setTextSize(32); title.setTextColor(Color.CYAN); panel.addView(title);
        TextView sub = new TextView(this); sub.setText("Your Sound. Your Universe.\nPhase 1 playback prototype"); sub.setTextSize(17); sub.setTextColor(Color.WHITE); panel.addView(sub);
        status = new TextView(this); status.setText("Choose a local audio file to begin."); status.setTextColor(Color.LTGRAY); status.setPadding(0,36,0,36); panel.addView(status);
        Button choose = new Button(this); choose.setText("Choose audio file"); panel.addView(choose);
        Button play = new Button(this); play.setText("Play / Pause"); panel.addView(play);
        Button stop = new Button(this); stop.setText("Stop"); panel.addView(stop);
        setContentView(panel);
        choose.setOnClickListener(v -> { Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT); i.setType("audio/*"); i.addCategory(Intent.CATEGORY_OPENABLE); startActivityForResult(i,PICK_AUDIO); });
        play.setOnClickListener(v -> { if(controller != null) { if(controller.isPlaying()) controller.pause(); else controller.play(); } });
        stop.setOnClickListener(v -> { if(controller != null) controller.stop(); });
        SessionToken token = new SessionToken(this, new android.content.ComponentName(this, PlaybackService.class));
        future = new MediaController.Builder(this, token).buildAsync();
        future.addListener(() -> { try { controller = future.get(); status.setText("Player ready. Choose an audio file."); } catch(Exception e) { status.setText("Playback connection failed: " + e.getMessage()); } }, ContextCompat.getMainExecutor(this));
    }
    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request,result,data);
        if(request == PICK_AUDIO && result == RESULT_OK && data != null && data.getData()!=null && controller!=null) {
            Uri uri=data.getData();
            try { getContentResolver().takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION); } catch(Exception ignored) {}
            controller.setMediaItem(MediaItem.fromUri(uri)); controller.prepare(); controller.play(); status.setText("Playing: " + uri.getLastPathSegment());
        }
    }
    @Override protected void onDestroy() { if(future!=null) MediaController.releaseFuture(future); super.onDestroy(); }
}
