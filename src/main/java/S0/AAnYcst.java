package S0;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.preference.PreferenceManager;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, Closeable, AutoCloseable {
    public boolean gmzPK;
    public final Activity njNibPNp;
    public boolean zYD7SXW6;
    public int xINpNt2d = Jg4Z0Io9.qr_scansound;
    public MediaPlayer vo5p9AUA = null;

    public AAnYcst(Activity activity) {
        this.njNibPNp = activity;
        dUI84();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        MediaPlayer mediaPlayer = this.vo5p9AUA;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.vo5p9AUA = null;
        }
    }

    public synchronized void dUI84() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.njNibPNp);
        this.gmzPK = osx7Pl0E(defaultSharedPreferences, this.njNibPNp);
        this.zYD7SXW6 = defaultSharedPreferences.getBoolean("preferences_vibrate", false);
        if (this.gmzPK && this.vo5p9AUA == null) {
            this.njNibPNp.setVolumeControlStream(3);
            this.vo5p9AUA = eszJ2B0a(this.njNibPNp);
        }
    }

    public final MediaPlayer eszJ2B0a(Context context) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(this.xINpNt2d);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(1.0f, 1.0f);
                mediaPlayer.prepare();
                return mediaPlayer;
            } catch (Throwable th2) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th2;
            }
        } catch (IOException unused) {
            mediaPlayer.release();
            return null;
        }
    }

    public synchronized void ivfTYNl() {
        MediaPlayer mediaPlayer;
        try {
            if (this.gmzPK && (mediaPlayer = this.vo5p9AUA) != null) {
                mediaPlayer.start();
            }
            if (this.zYD7SXW6) {
                ((Vibrator) this.njNibPNp.getSystemService("vibrator")).vibrate(200L);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        mediaPlayer.seekTo(0);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public synchronized boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        try {
            if (i10 == 100) {
                this.njNibPNp.finish();
            } else {
                mediaPlayer.release();
                this.vo5p9AUA = null;
                dUI84();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    public static boolean osx7Pl0E(SharedPreferences sharedPreferences, Context context) {
        boolean z10 = sharedPreferences.getBoolean(cGjUweLtXwkulA.qoUeQ, true);
        if (!z10 || ((AudioManager) context.getSystemService("audio")).getRingerMode() == 2) {
            return z10;
        }
        return false;
    }
}
