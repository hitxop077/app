package l0cqwz;

import android.graphics.Bitmap;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZQB7k implements VX4rr {
    public final FtRxP0tp.MY3jR aXYSYCVY;
    public final FtRxP0tp eszJ2B0a;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR ivfTYNl;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR osx7Pl0E;
    public kh5243.N1vNRFSd rjljd6i;
    public boolean dUI84 = false;
    public boolean oZ7qYn = false;
    public final kh5243.N1vNRFSd eLbhX59K = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: l0cqwz.ECK8f
        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
        public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            return ZQB7k.rjljd6i(this.eszJ2B0a, mY3jR);
        }
    });
    public final kh5243.N1vNRFSd zDWsfFRp = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: l0cqwz.ZTkvew3
        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
        public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            return ZQB7k.zPJpxWz(this.eszJ2B0a, mY3jR);
        }
    });

    public ZQB7k(FtRxP0tp ftRxP0tp, FtRxP0tp.MY3jR mY3jR) {
        this.eszJ2B0a = ftRxP0tp;
        this.aXYSYCVY = mY3jR;
    }

    public static /* synthetic */ Object rjljd6i(ZQB7k zQB7k, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        zQB7k.ivfTYNl = mY3jR;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object zPJpxWz(ZQB7k zQB7k, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        zQB7k.osx7Pl0E = mY3jR;
        return "RequestCompleteFuture";
    }

    @Override // l0cqwz.VX4rr
    public void aXYSYCVY() {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84 || this.oZ7qYn) {
            return;
        }
        this.oZ7qYn = true;
        this.eszJ2B0a.zPJpxWz();
        nuw20tz.B7egvu.W7Cnq5 w7Cnq5Q1ORKN = this.eszJ2B0a.q1ORKN();
        if (w7Cnq5Q1ORKN != null) {
            w7Cnq5Q1ORKN.aXYSYCVY();
        }
    }

    @Override // l0cqwz.VX4rr
    public void dUI84(nuw20tz.TPlO3 tPlO3) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        uYRSwDm();
        rJCQt16();
        jAM6dcNA(tPlO3);
    }

    @Override // l0cqwz.VX4rr
    public void eLbhX59K(Bitmap bitmap) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        this.eszJ2B0a.eImdmIyv(bitmap);
    }

    @Override // l0cqwz.VX4rr
    public void eszJ2B0a(int i10) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        this.eszJ2B0a.sMxPLer(i10);
    }

    @Override // l0cqwz.VX4rr
    public boolean isAborted() {
        return this.dUI84;
    }

    @Override // l0cqwz.VX4rr
    public void ivfTYNl(androidx.camera.core.LNd998w lNd998w) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            lNd998w.close();
            return;
        }
        uYRSwDm();
        rJCQt16();
        this.eszJ2B0a.mK94T(lNd998w);
    }

    public final void jAM6dcNA(nuw20tz.TPlO3 tPlO3) {
        irvr1b.LksRT6.aXYSYCVY();
        this.eszJ2B0a.c1pvtY(tPlO3);
    }

    public kh5243.N1vNRFSd mTWLV() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.zDWsfFRp;
    }

    @Override // l0cqwz.VX4rr
    public void oZ7qYn(nuw20tz.B7egvu.HicDZW hicDZW) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        uYRSwDm();
        rJCQt16();
        this.eszJ2B0a.eTQUrp(hicDZW);
    }

    @Override // l0cqwz.VX4rr
    public void osx7Pl0E() {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        if (!this.oZ7qYn) {
            aXYSYCVY();
        }
        this.ivfTYNl.eLbhX59K(null);
    }

    public void q1ORKN(nuw20tz.TPlO3 tPlO3) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.zDWsfFRp.isDone()) {
            return;
        }
        qLLw0g(tPlO3);
        jAM6dcNA(tPlO3);
    }

    public final void qLLw0g(nuw20tz.TPlO3 tPlO3) {
        irvr1b.LksRT6.aXYSYCVY();
        this.dUI84 = true;
        kh5243.N1vNRFSd n1vNRFSd = this.rjljd6i;
        Objects.requireNonNull(n1vNRFSd);
        n1vNRFSd.cancel(true);
        this.ivfTYNl.osx7Pl0E(tPlO3);
        this.osx7Pl0E.eLbhX59K(null);
    }

    public final void rJCQt16() {
        if (!this.eszJ2B0a.oyaOvpOs() || this.eszJ2B0a.rtsRj()) {
            if (!this.eszJ2B0a.oyaOvpOs()) {
                wodoxfe.HicDZW.zPJpxWz(!this.zDWsfFRp.isDone(), "The callback can only complete once.");
            }
            this.osx7Pl0E.eLbhX59K(null);
        }
    }

    public void rtsRj(kh5243.N1vNRFSd n1vNRFSd) {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.HicDZW.zPJpxWz(this.rjljd6i == null, "CaptureRequestFuture can only be set once.");
        this.rjljd6i = n1vNRFSd;
    }

    public void uTIfLNK0() {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.zDWsfFRp.isDone()) {
            return;
        }
        qLLw0g(new nuw20tz.TPlO3(3, "The request is aborted silently and retried.", null));
        this.aXYSYCVY.ivfTYNl(this.eszJ2B0a);
    }

    public final void uYRSwDm() {
        wodoxfe.HicDZW.zPJpxWz(this.eLbhX59K.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    public kh5243.N1vNRFSd yxejkub() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.eLbhX59K;
    }

    @Override // l0cqwz.VX4rr
    public void zDWsfFRp(nuw20tz.TPlO3 tPlO3) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.dUI84) {
            return;
        }
        boolean zOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
        if (!zOsx7Pl0E) {
            jAM6dcNA(tPlO3);
        }
        rJCQt16();
        this.ivfTYNl.osx7Pl0E(tPlO3);
        if (zOsx7Pl0E) {
            this.aXYSYCVY.ivfTYNl(this.eszJ2B0a);
        }
    }
}
