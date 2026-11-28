package tbabm;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.video.DummySurface;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public final AAnYcst aXYSYCVY;
    public float dUI84;
    public final N1vNRFSd eLbhX59K;
    public final tbabm.N1vNRFSd eszJ2B0a = new tbabm.N1vNRFSd();
    public Surface ivfTYNl;
    public long mTWLV;
    public float oZ7qYn;
    public float osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public long rJCQt16;
    public float rjljd6i;
    public long uTIfLNK0;
    public long uYRSwDm;
    public long yxejkub;
    public boolean zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            void eszJ2B0a(Display display);
        }

        void aXYSYCVY(MY3jR mY3jR);

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void eszJ2B0a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                t3jmd7k.O5Z56VT6.zDWsfFRp(npHpAFFKC.Jzd, "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Choreographer.FrameCallback, Handler.Callback {
        public static final N1vNRFSd fdmP9GD = new N1vNRFSd();
        public final HandlerThread gmzPK;
        public volatile long njNibPNp = -9223372036854775807L;
        public final Handler vo5p9AUA;
        public int xINpNt2d;
        public Choreographer zYD7SXW6;

        public N1vNRFSd() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.gmzPK = handlerThread;
            handlerThread.start();
            Handler handlerOyaOvpOs = YcaGN.oyaOvpOs(handlerThread.getLooper(), this);
            this.vo5p9AUA = handlerOyaOvpOs;
            handlerOyaOvpOs.sendEmptyMessage(0);
        }

        public static N1vNRFSd zDWsfFRp() {
            return fdmP9GD;
        }

        public final void aXYSYCVY() {
            Choreographer choreographer = this.zYD7SXW6;
            if (choreographer != null) {
                int i10 = this.xINpNt2d + 1;
                this.xINpNt2d = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.njNibPNp = j10;
            ((Choreographer) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).postFrameCallbackDelayed(this, 500L);
        }

        public final void eLbhX59K() {
            try {
                this.zYD7SXW6 = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                t3jmd7k.O5Z56VT6.zPJpxWz("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        public void eszJ2B0a() {
            this.vo5p9AUA.sendEmptyMessage(1);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                eLbhX59K();
                return true;
            }
            if (i10 == 1) {
                aXYSYCVY();
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            osx7Pl0E();
            return true;
        }

        public void ivfTYNl() {
            this.vo5p9AUA.sendEmptyMessage(2);
        }

        public final void osx7Pl0E() {
            Choreographer choreographer = this.zYD7SXW6;
            if (choreographer != null) {
                int i10 = this.xINpNt2d - 1;
                this.xINpNt2d = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.njNibPNp = -9223372036854775807L;
                }
            }
        }
    }

    public VVpVRy(Context context) {
        AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(context);
        this.aXYSYCVY = aAnYcstOsx7Pl0E;
        this.eLbhX59K = aAnYcstOsx7Pl0E != null ? N1vNRFSd.zDWsfFRp() : null;
        this.qLLw0g = -9223372036854775807L;
        this.q1ORKN = -9223372036854775807L;
        this.osx7Pl0E = -1.0f;
        this.rjljd6i = 1.0f;
        this.zPJpxWz = 0;
    }

    public static boolean eLbhX59K(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    public static long ivfTYNl(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            long j15 = j12 + j14;
            j13 = j14;
            j14 = j15;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    public static AAnYcst osx7Pl0E(Context context) {
        AAnYcst aAnYcstZDWsfFRp = null;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            aAnYcstZDWsfFRp = YcaGN.eszJ2B0a >= 17 ? LNd998w.zDWsfFRp(applicationContext) : null;
            if (aAnYcstZDWsfFRp == null) {
                return RFQ3AA8.eLbhX59K(applicationContext);
            }
        }
        return aAnYcstZDWsfFRp;
    }

    public long aXYSYCVY(long j10) {
        long j11;
        if (this.mTWLV == -1 || !this.eszJ2B0a.ivfTYNl()) {
            j11 = j10;
        } else {
            long jEszJ2B0a = this.rJCQt16 + ((long) ((this.eszJ2B0a.eszJ2B0a() * (this.uTIfLNK0 - this.mTWLV)) / this.rjljd6i));
            if (eLbhX59K(j10, jEszJ2B0a)) {
                j11 = jEszJ2B0a;
            } else {
                uYRSwDm();
                j11 = j10;
            }
        }
        this.uYRSwDm = this.uTIfLNK0;
        this.yxejkub = j11;
        N1vNRFSd n1vNRFSd = this.eLbhX59K;
        if (n1vNRFSd != null && this.qLLw0g != -9223372036854775807L) {
            long j12 = n1vNRFSd.njNibPNp;
            if (j12 != -9223372036854775807L) {
                return ivfTYNl(j11, j12, this.qLLw0g) - this.q1ORKN;
            }
        }
        return j11;
    }

    public void dUI84(float f10) {
        this.osx7Pl0E = f10;
        this.eszJ2B0a.dUI84();
        rJCQt16();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public final void jAM6dcNA(boolean z10) {
        Surface surface;
        float f10;
        if (YcaGN.eszJ2B0a < 30 || (surface = this.ivfTYNl) == null || this.zPJpxWz == Integer.MIN_VALUE) {
            return;
        }
        if (this.zDWsfFRp) {
            float f11 = this.dUI84;
            if (f11 != -1.0f) {
                f10 = f11 * this.rjljd6i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.oZ7qYn != f10) {
            this.oZ7qYn = f10;
            MY3jR.eszJ2B0a(surface, f10);
        }
    }

    public final void mTWLV(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.qLLw0g = refreshRate;
            this.q1ORKN = (refreshRate * 80) / 100;
        } else {
            t3jmd7k.O5Z56VT6.rjljd6i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.qLLw0g = -9223372036854775807L;
            this.q1ORKN = -9223372036854775807L;
        }
    }

    public void oZ7qYn(long j10) {
        long j11 = this.uYRSwDm;
        if (j11 != -1) {
            this.mTWLV = j11;
            this.rJCQt16 = this.yxejkub;
        }
        this.uTIfLNK0++;
        this.eszJ2B0a.osx7Pl0E(j10 * 1000);
        rJCQt16();
    }

    public void q1ORKN() {
        this.zDWsfFRp = false;
        AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
            ((N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).ivfTYNl();
        }
        zDWsfFRp();
    }

    public void qLLw0g() {
        this.zDWsfFRp = true;
        uYRSwDm();
        if (this.aXYSYCVY != null) {
            ((N1vNRFSd) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).eszJ2B0a();
            this.aXYSYCVY.aXYSYCVY(new AAnYcst.MY3jR() { // from class: tbabm.Lx1jI
                @Override // tbabm.VVpVRy.AAnYcst.MY3jR
                public final void eszJ2B0a(Display display) {
                    this.eszJ2B0a.mTWLV(display);
                }
            });
        }
        jAM6dcNA(false);
    }

    public final void rJCQt16() {
        if (YcaGN.eszJ2B0a < 30 || this.ivfTYNl == null) {
            return;
        }
        float fAXYSYCVY = this.eszJ2B0a.ivfTYNl() ? this.eszJ2B0a.aXYSYCVY() : this.osx7Pl0E;
        float f10 = this.dUI84;
        if (fAXYSYCVY == f10) {
            return;
        }
        if (fAXYSYCVY != -1.0f && f10 != -1.0f) {
            if (Math.abs(fAXYSYCVY - this.dUI84) < ((!this.eszJ2B0a.ivfTYNl() || this.eszJ2B0a.zDWsfFRp() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fAXYSYCVY == -1.0f && this.eszJ2B0a.eLbhX59K() < 30) {
            return;
        }
        this.dUI84 = fAXYSYCVY;
        jAM6dcNA(false);
    }

    public void rjljd6i(float f10) {
        this.rjljd6i = f10;
        uYRSwDm();
        jAM6dcNA(false);
    }

    public void uTIfLNK0(Surface surface) {
        if (surface instanceof DummySurface) {
            surface = null;
        }
        if (this.ivfTYNl == surface) {
            return;
        }
        zDWsfFRp();
        this.ivfTYNl = surface;
        jAM6dcNA(true);
    }

    public final void uYRSwDm() {
        this.uTIfLNK0 = 0L;
        this.mTWLV = -1L;
        this.uYRSwDm = -1L;
    }

    public void yxejkub(int i10) {
        if (this.zPJpxWz == i10) {
            return;
        }
        this.zPJpxWz = i10;
        jAM6dcNA(true);
    }

    public final void zDWsfFRp() {
        Surface surface;
        if (YcaGN.eszJ2B0a < 30 || (surface = this.ivfTYNl) == null || this.zPJpxWz == Integer.MIN_VALUE || this.oZ7qYn == 0.0f) {
            return;
        }
        this.oZ7qYn = 0.0f;
        MY3jR.eszJ2B0a(surface, 0.0f);
    }

    public void zPJpxWz() {
        uYRSwDm();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final WindowManager eszJ2B0a;

        public RFQ3AA8(WindowManager windowManager) {
            this.eszJ2B0a = windowManager;
        }

        public static AAnYcst eLbhX59K(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new RFQ3AA8(windowManager);
            }
            return null;
        }

        @Override // tbabm.VVpVRy.AAnYcst
        public void aXYSYCVY(AAnYcst.MY3jR mY3jR) {
            mY3jR.eszJ2B0a(this.eszJ2B0a.getDefaultDisplay());
        }

        @Override // tbabm.VVpVRy.AAnYcst
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst, DisplayManager.DisplayListener {
        public AAnYcst.MY3jR aXYSYCVY;
        public final DisplayManager eszJ2B0a;

        public LNd998w(DisplayManager displayManager) {
            this.eszJ2B0a = displayManager;
        }

        public static AAnYcst zDWsfFRp(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new LNd998w(displayManager);
            }
            return null;
        }

        @Override // tbabm.VVpVRy.AAnYcst
        public void aXYSYCVY(AAnYcst.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
            this.eszJ2B0a.registerDisplayListener(this, YcaGN.n84TFkA9());
            mY3jR.eszJ2B0a(eLbhX59K());
        }

        public final Display eLbhX59K() {
            return this.eszJ2B0a.getDisplay(0);
        }

        @Override // tbabm.VVpVRy.AAnYcst
        public void eszJ2B0a() {
            this.eszJ2B0a.unregisterDisplayListener(this);
            this.aXYSYCVY = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            AAnYcst.MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR == null || i10 != 0) {
                return;
            }
            mY3jR.eszJ2B0a(eLbhX59K());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
