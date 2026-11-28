package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static MediaPlayer aXYSYCVY;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final int eLbhX59K = 8;

    public static final void ivfTYNl(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
        aXYSYCVY = null;
    }

    public static final void zDWsfFRp(MediaPlayer mediaPlayer, MediaPlayer mediaPlayer2) {
        mediaPlayer.start();
    }

    public final void eLbhX59K(Context context, String path, Function1 onException) {
        int ringerMode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onException, "onException");
        try {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null || (ringerMode = audioManager.getRingerMode()) == 0 || ringerMode == 1 || audioManager.getStreamVolume(2) == 0) {
                return;
            }
            MediaPlayer mediaPlayer = aXYSYCVY;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            final MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setDataSource(path);
            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setContentType(4).setUsage(6).build());
            mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: net.one97.paytm.postpaymentsdk.util.N1vNRFSd
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer3) {
                    W7Cnq5.zDWsfFRp(mediaPlayer2, mediaPlayer3);
                }
            });
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: net.one97.paytm.postpaymentsdk.util.XbU7b
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    W7Cnq5.ivfTYNl(mediaPlayer3);
                }
            });
            mediaPlayer2.prepareAsync();
            aXYSYCVY = mediaPlayer2;
        } catch (Exception e10) {
            onException.invoke(e10);
        }
    }
}
