package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public final MY3jR aXYSYCVY;
    public AAnYcst eLbhX59K;
    public final AudioManager eszJ2B0a;
    public AudioFocusRequest oZ7qYn;
    public int osx7Pl0E;
    public boolean rjljd6i;
    public q57uv07c.N1vNRFSd zDWsfFRp;
    public float dUI84 = 1.0f;
    public int ivfTYNl = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eTQUrp(int i10);

        void mK94T(float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AudioManager.OnAudioFocusChangeListener {
        public final Handler eszJ2B0a;

        public MY3jR(Handler handler) {
            this.eszJ2B0a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.eszJ2B0a.post(new Runnable() { // from class: com.google.android.exoplayer2.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.this.oZ7qYn(i10);
                }
            });
        }
    }

    public VVpVRy(Context context, Handler handler, AAnYcst aAnYcst) {
        this.eszJ2B0a = (AudioManager) t3jmd7k.MY3jR.ivfTYNl((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.eLbhX59K = aAnYcst;
        this.aXYSYCVY = new MY3jR(handler);
    }

    public static int ivfTYNl(q57uv07c.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            return 0;
        }
        int i10 = n1vNRFSd.gmzPK;
        switch (i10) {
            case 0:
                t3jmd7k.O5Z56VT6.rjljd6i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (n1vNRFSd.njNibPNp == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Unidentified audio usage: ");
                sb2.append(i10);
                t3jmd7k.O5Z56VT6.rjljd6i("AudioFocusManager", sb2.toString());
                return 0;
            case 16:
                return t3jmd7k.YcaGN.eszJ2B0a >= 19 ? 4 : 2;
        }
    }

    public final void aXYSYCVY() {
        if (this.ivfTYNl == 0) {
            return;
        }
        if (t3jmd7k.YcaGN.eszJ2B0a >= 26) {
            eLbhX59K();
        } else {
            eszJ2B0a();
        }
        uYRSwDm(0);
    }

    public float dUI84() {
        return this.dUI84;
    }

    public final void eLbhX59K() {
        AudioFocusRequest audioFocusRequest = this.oZ7qYn;
        if (audioFocusRequest != null) {
            this.eszJ2B0a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.abandonAudioFocus(this.aXYSYCVY);
    }

    public int mTWLV(boolean z10, int i10) {
        if (yxejkub(i10)) {
            aXYSYCVY();
            return z10 ? 1 : -1;
        }
        if (z10) {
            return zPJpxWz();
        }
        return -1;
    }

    public final void oZ7qYn(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !rJCQt16()) {
                uYRSwDm(3);
                return;
            } else {
                osx7Pl0E(0);
                uYRSwDm(2);
                return;
            }
        }
        if (i10 == -1) {
            osx7Pl0E(-1);
            aXYSYCVY();
        } else if (i10 == 1) {
            uYRSwDm(1);
            osx7Pl0E(1);
        } else {
            StringBuilder sb2 = new StringBuilder(38);
            sb2.append("Unknown focus change type: ");
            sb2.append(i10);
            t3jmd7k.O5Z56VT6.rjljd6i("AudioFocusManager", sb2.toString());
        }
    }

    public final void osx7Pl0E(int i10) {
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            aAnYcst.eTQUrp(i10);
        }
    }

    public final int q1ORKN() {
        AudioFocusRequest.Builder builderEszJ2B0a;
        AudioFocusRequest audioFocusRequest = this.oZ7qYn;
        if (audioFocusRequest == null || this.rjljd6i) {
            if (audioFocusRequest == null) {
                Lx1jI.eszJ2B0a();
                builderEszJ2B0a = HicDZW.eszJ2B0a(this.osx7Pl0E);
            } else {
                Lx1jI.eszJ2B0a();
                builderEszJ2B0a = JQAVH.eszJ2B0a(this.oZ7qYn);
            }
            this.oZ7qYn = builderEszJ2B0a.setAudioAttributes(((q57uv07c.N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl(this.zDWsfFRp)).aXYSYCVY()).setWillPauseWhenDucked(rJCQt16()).setOnAudioFocusChangeListener(this.aXYSYCVY).build();
            this.rjljd6i = false;
        }
        return this.eszJ2B0a.requestAudioFocus(this.oZ7qYn);
    }

    public final int qLLw0g() {
        return this.eszJ2B0a.requestAudioFocus(this.aXYSYCVY, t3jmd7k.YcaGN.akPTh9t(((q57uv07c.N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl(this.zDWsfFRp)).gmzPK), this.osx7Pl0E);
    }

    public final boolean rJCQt16() {
        q57uv07c.N1vNRFSd n1vNRFSd = this.zDWsfFRp;
        return n1vNRFSd != null && n1vNRFSd.njNibPNp == 1;
    }

    public void rjljd6i() {
        this.eLbhX59K = null;
        aXYSYCVY();
    }

    public void uTIfLNK0(q57uv07c.N1vNRFSd n1vNRFSd) {
        if (t3jmd7k.YcaGN.eLbhX59K(this.zDWsfFRp, n1vNRFSd)) {
            return;
        }
        this.zDWsfFRp = n1vNRFSd;
        int iIvfTYNl = ivfTYNl(n1vNRFSd);
        this.osx7Pl0E = iIvfTYNl;
        boolean z10 = true;
        if (iIvfTYNl != 1 && iIvfTYNl != 0) {
            z10 = false;
        }
        t3jmd7k.MY3jR.aXYSYCVY(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public final void uYRSwDm(int i10) {
        if (this.ivfTYNl == i10) {
            return;
        }
        this.ivfTYNl = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.dUI84 == f10) {
            return;
        }
        this.dUI84 = f10;
        AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst != null) {
            aAnYcst.mK94T(f10);
        }
    }

    public final boolean yxejkub(int i10) {
        return i10 == 1 || this.osx7Pl0E != 1;
    }

    public final int zPJpxWz() {
        if (this.ivfTYNl == 1) {
            return 1;
        }
        if ((t3jmd7k.YcaGN.eszJ2B0a >= 26 ? q1ORKN() : qLLw0g()) == 1) {
            uYRSwDm(1);
            return 1;
        }
        uYRSwDm(0);
        return -1;
    }
}
