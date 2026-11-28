package oyh4h;

import androidx.camera.core.impl.D4KLUvX;
import java.util.concurrent.Executor;
import nuw20tz.VVpVRy;
import w1kfa9.LksRT6;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public androidx.concurrent.futures.RFQ3AA8.MY3jR dUI84;
    public final LksRT6 eLbhX59K;
    public final Executor zDWsfFRp;
    public boolean eszJ2B0a = false;
    public boolean aXYSYCVY = false;
    public final Object ivfTYNl = new Object();
    public n0wir8t.MY3jR.C1570MY3jR osx7Pl0E = new n0wir8t.MY3jR.C1570MY3jR();

    public W7Cnq5(LksRT6 lksRT6, Executor executor) {
        this.eLbhX59K = lksRT6;
        this.zDWsfFRp = executor;
    }

    public static /* synthetic */ Object aXYSYCVY(final W7Cnq5 w7Cnq5, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        w7Cnq5.zDWsfFRp.execute(new Runnable() { // from class: oyh4h.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rJCQt16(mY3jR);
            }
        });
        return "clearCaptureRequestOptions";
    }

    public static /* synthetic */ Object eszJ2B0a(final W7Cnq5 w7Cnq5, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        w7Cnq5.zDWsfFRp.execute(new Runnable() { // from class: oyh4h.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rJCQt16(mY3jR);
            }
        });
        return "addCaptureRequestOptions";
    }

    public kh5243.N1vNRFSd dUI84(Bv3FS bv3FS) {
        oZ7qYn(bv3FS);
        return SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: oyh4h.MY3jR
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return W7Cnq5.eszJ2B0a(this.eszJ2B0a, mY3jR);
            }
        }));
    }

    public final void jAM6dcNA() {
        this.eLbhX59K.ax4dV().yxejkub(new Runnable() { // from class: oyh4h.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.q1ORKN();
            }
        }, this.zDWsfFRp);
        this.aXYSYCVY = false;
    }

    public final void mTWLV(boolean z10) {
        if (this.eszJ2B0a == z10) {
            return;
        }
        this.eszJ2B0a = z10;
        if (!z10) {
            uTIfLNK0(new VVpVRy.MY3jR("The camera control has became inactive."));
        } else if (this.aXYSYCVY) {
            jAM6dcNA();
        }
    }

    public final void oZ7qYn(Bv3FS bv3FS) {
        synchronized (this.ivfTYNl) {
            this.osx7Pl0E.eLbhX59K(bv3FS);
        }
    }

    public final void q1ORKN() {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.dUI84;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
            this.dUI84 = null;
        }
    }

    public final void qLLw0g() {
        synchronized (this.ivfTYNl) {
            this.osx7Pl0E = new n0wir8t.MY3jR.C1570MY3jR();
        }
    }

    public final void rJCQt16(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        this.aXYSYCVY = true;
        uTIfLNK0(new VVpVRy.MY3jR("Camera2CameraControl was updated with new options."));
        this.dUI84 = mY3jR;
        if (this.eszJ2B0a) {
            jAM6dcNA();
        }
    }

    public void rjljd6i(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        synchronized (this.ivfTYNl) {
            c1570MY3jR.zDWsfFRp(this.osx7Pl0E.aXYSYCVY(), D4KLUvX.RFQ3AA8.ALWAYS_OVERRIDE);
        }
    }

    public final void uTIfLNK0(Exception exc) {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.dUI84;
        if (mY3jR != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            mY3jR.osx7Pl0E(exc);
            this.dUI84 = null;
        }
    }

    public n0wir8t.MY3jR uYRSwDm() {
        n0wir8t.MY3jR mY3jREszJ2B0a;
        synchronized (this.ivfTYNl) {
            mY3jREszJ2B0a = this.osx7Pl0E.eszJ2B0a();
        }
        return mY3jREszJ2B0a;
    }

    public void yxejkub(final boolean z10) {
        this.zDWsfFRp.execute(new Runnable() { // from class: oyh4h.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.mTWLV(z10);
            }
        });
    }

    public kh5243.N1vNRFSd zPJpxWz() {
        qLLw0g();
        return SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: oyh4h.RFQ3AA8
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return W7Cnq5.aXYSYCVY(this.eszJ2B0a, mY3jR);
            }
        }));
    }
}
