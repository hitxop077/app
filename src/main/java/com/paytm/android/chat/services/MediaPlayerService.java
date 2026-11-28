package com.paytm.android.chat.services;

import android.app.Service;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.utils.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MediaPlayerService extends Service {
    public AudioManager.OnAudioFocusChangeListener gmzPK;
    public AudioManager vo5p9AUA;
    public N1vNRFSd zYD7SXW6;
    public MediaPlayer njNibPNp = null;
    public final IBinder xINpNt2d = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements MediaPlayer.OnPreparedListener {
        public AAnYcst() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            MediaPlayerService.this.q1ORKN();
            mediaPlayer.start();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements MediaPlayer.OnCompletionListener {
        public LNd998w() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            MediaPlayerService mediaPlayerService = MediaPlayerService.this;
            mediaPlayerService.qLLw0g(mediaPlayerService.gmzPK);
            N1vNRFSd n1vNRFSd = MediaPlayerService.this.zYD7SXW6;
            if (n1vNRFSd != null) {
                n1vNRFSd.onCompletion(mediaPlayer);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void onCompletion(MediaPlayer mediaPlayer);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements MediaPlayer.OnErrorListener {
        public RFQ3AA8() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            if (i10 == -38) {
                return false;
            }
            UvR31Td.eszJ2B0a(LksRT6.chat_module_file_corruption);
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends Binder {
        public XbU7b() {
        }

        public MediaPlayerService eszJ2B0a() {
            return MediaPlayerService.this;
        }
    }

    public void dUI84(String str) {
        this.njNibPNp.reset();
        try {
            this.njNibPNp.setDataSource(str);
            this.njNibPNp.prepareAsync();
        } catch (Exception unused) {
        }
    }

    public int ivfTYNl() {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return 0;
    }

    public boolean oZ7qYn() {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            return mediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String string;
        Bundle extras = intent.getExtras();
        if (extras != null && (string = extras.getString("url")) != null && !string.equals("")) {
            dUI84(string);
        }
        return this.xINpNt2d;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.njNibPNp == null) {
            this.njNibPNp = new MediaPlayer();
        }
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(new AAnYcst());
            this.njNibPNp.setOnErrorListener(new RFQ3AA8());
            this.njNibPNp.setOnCompletionListener(new LNd998w());
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        zDWsfFRp();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        zDWsfFRp();
        return super.onUnbind(intent);
    }

    public int osx7Pl0E() {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0;
    }

    public final int q1ORKN() {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = (AudioManager) getSystemService("audio");
        }
        if (this.gmzPK == null) {
            this.gmzPK = new MY3jR();
        }
        return this.vo5p9AUA.requestAudioFocus(this.gmzPK, 3, 2);
    }

    public final void qLLw0g(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        AudioManager audioManager = this.vo5p9AUA;
        if (audioManager == null || onAudioFocusChangeListener == null) {
            return;
        }
        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
    }

    public void rjljd6i() {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        qLLw0g(this.gmzPK);
        this.njNibPNp.pause();
    }

    public void uTIfLNK0(int i10) {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(i10);
        }
    }

    public void uYRSwDm(N1vNRFSd n1vNRFSd) {
        this.zYD7SXW6 = n1vNRFSd;
    }

    public void zDWsfFRp() {
        qLLw0g(this.gmzPK);
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.njNibPNp.stop();
            }
            this.njNibPNp.release();
            this.njNibPNp = null;
        }
    }

    public void zPJpxWz() {
        MediaPlayer mediaPlayer = this.njNibPNp;
        if (mediaPlayer == null || mediaPlayer.isPlaying()) {
            return;
        }
        q1ORKN();
        this.njNibPNp.start();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AudioManager.OnAudioFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
        }
    }
}
