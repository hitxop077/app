package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import net.one97.storefront.utils.VolumeChangeHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DfHk7 {
    public final Handler aXYSYCVY;
    public int dUI84;
    public final AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public RFQ3AA8 ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public final AudioManager zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void c1pvtY(int i10, boolean z10);

        void n84TFkA9(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends BroadcastReceiver {
        public RFQ3AA8() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = DfHk7.this.aXYSYCVY;
            final DfHk7 dfHk7 = DfHk7.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.O4Wup9pT
                @Override // java.lang.Runnable
                public final void run() {
                    dfHk7.rjljd6i();
                }
            });
        }
    }

    public DfHk7(Context context, Handler handler, AAnYcst aAnYcst) {
        Context applicationContext = context.getApplicationContext();
        this.eszJ2B0a = applicationContext;
        this.aXYSYCVY = handler;
        this.eLbhX59K = aAnYcst;
        AudioManager audioManager = (AudioManager) t3jmd7k.MY3jR.oZ7qYn((AudioManager) applicationContext.getSystemService("audio"));
        this.zDWsfFRp = audioManager;
        this.osx7Pl0E = 3;
        this.dUI84 = osx7Pl0E(audioManager, 3);
        this.oZ7qYn = ivfTYNl(audioManager, this.osx7Pl0E);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        try {
            applicationContext.registerReceiver(rfq3aa8, new IntentFilter(VolumeChangeHelper.VOLUME_CHANGE_ACTION));
            this.ivfTYNl = rfq3aa8;
        } catch (RuntimeException e10) {
            t3jmd7k.O5Z56VT6.zPJpxWz("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    public static boolean ivfTYNl(AudioManager audioManager, int i10) {
        if (t3jmd7k.YcaGN.eszJ2B0a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return osx7Pl0E(audioManager, i10) == 0;
    }

    public static int osx7Pl0E(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(i10);
            t3jmd7k.O5Z56VT6.zPJpxWz("StreamVolumeManager", sb2.toString(), e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public void dUI84() {
        RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            try {
                this.eszJ2B0a.unregisterReceiver(rfq3aa8);
            } catch (RuntimeException e10) {
                t3jmd7k.O5Z56VT6.zPJpxWz("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.ivfTYNl = null;
        }
    }

    public int eLbhX59K() {
        return this.zDWsfFRp.getStreamMaxVolume(this.osx7Pl0E);
    }

    public void oZ7qYn(int i10) {
        if (this.osx7Pl0E == i10) {
            return;
        }
        this.osx7Pl0E = i10;
        rjljd6i();
        this.eLbhX59K.n84TFkA9(i10);
    }

    public final void rjljd6i() {
        int iOsx7Pl0E = osx7Pl0E(this.zDWsfFRp, this.osx7Pl0E);
        boolean zIvfTYNl = ivfTYNl(this.zDWsfFRp, this.osx7Pl0E);
        if (this.dUI84 == iOsx7Pl0E && this.oZ7qYn == zIvfTYNl) {
            return;
        }
        this.dUI84 = iOsx7Pl0E;
        this.oZ7qYn = zIvfTYNl;
        this.eLbhX59K.c1pvtY(iOsx7Pl0E, zIvfTYNl);
    }

    public int zDWsfFRp() {
        if (t3jmd7k.YcaGN.eszJ2B0a >= 28) {
            return this.zDWsfFRp.getStreamMinVolume(this.osx7Pl0E);
        }
        return 0;
    }
}
