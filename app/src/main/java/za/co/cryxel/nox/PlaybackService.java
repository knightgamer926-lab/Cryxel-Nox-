package za.co.cryxel.nox;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.collect.ImmutableList;
import java.util.Collections;

public class PlaybackService extends MediaLibraryService {
    private ExoPlayer player;
    private MediaLibrarySession session;
    @Override public void onCreate() {
        super.onCreate();
        player = new ExoPlayer.Builder(this).build();
        session = new MediaLibrarySession.Builder(this, player, new MediaLibrarySession.Callback() {
            @Override public ListenableFuture<LibraryResult<MediaItem>> onGetLibraryRoot(@NonNull MediaLibrarySession s, @NonNull MediaSession.ControllerInfo browser, @Nullable LibraryParams params) {
                MediaItem root = new MediaItem.Builder().setMediaId("root").setMediaMetadata(new MediaMetadata.Builder().setTitle("Cryxel NOX").setIsBrowsable(true).setIsPlayable(false).build()).build();
                return Futures.immediateFuture(LibraryResult.ofItem(root, params));
            }
            @Override public ListenableFuture<LibraryResult<ImmutableList<MediaItem>>> onGetChildren(@NonNull MediaLibrarySession s, @NonNull MediaSession.ControllerInfo browser, @NonNull String parentId, int page, int pageSize, @Nullable LibraryParams params) {
                return Futures.immediateFuture(LibraryResult.ofItemList(Collections.<MediaItem>emptyList(), params));
            }
        }).build();
    }
    @Nullable @Override public MediaLibrarySession onGetSession(@NonNull MediaSession.ControllerInfo controllerInfo) { return session; }
    @Override public void onDestroy() { if(session != null) session.release(); if(player != null) player.release(); super.onDestroy(); }
}
