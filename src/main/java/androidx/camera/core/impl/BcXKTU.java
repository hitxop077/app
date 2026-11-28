package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {
    public int aXYSYCVY;
    public final kh5243.N1vNRFSd dUI84;
    public boolean eLbhX59K;
    public final Object eszJ2B0a;
    public final kh5243.N1vNRFSd ivfTYNl;
    public final Size oZ7qYn;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR osx7Pl0E;
    public final int rjljd6i;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR zDWsfFRp;
    public Class zPJpxWz;
    public static final Size qLLw0g = new Size(0, 0);
    public static final boolean q1ORKN = nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface");
    public static final AtomicInteger uTIfLNK0 = new AtomicInteger(0);
    public static final AtomicInteger uYRSwDm = new AtomicInteger(0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Exception {
        public AAnYcst(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Exception {
        BcXKTU mDeferrableSurface;

        public MY3jR(String str, BcXKTU bcXKTU) {
            super(str);
            this.mDeferrableSurface = bcXKTU;
        }

        public BcXKTU getDeferrableSurface() {
            return this.mDeferrableSurface;
        }
    }

    public BcXKTU() {
        this(qLLw0g, 0);
    }

    public static /* synthetic */ Object aXYSYCVY(BcXKTU bcXKTU, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        synchronized (bcXKTU.eszJ2B0a) {
            bcXKTU.osx7Pl0E = mY3jR;
        }
        return "DeferrableSurface-close(" + bcXKTU + ")";
    }

    public static /* synthetic */ void eLbhX59K(BcXKTU bcXKTU, String str) {
        bcXKTU.getClass();
        try {
            bcXKTU.ivfTYNl.get();
            bcXKTU.uYRSwDm("Surface terminated", uYRSwDm.decrementAndGet(), uTIfLNK0.get());
        } catch (Exception e10) {
            nuw20tz.BcXKTU.eLbhX59K("DeferrableSurface", "Unexpected surface termination for " + bcXKTU + "\nStack Trace:\n" + str);
            synchronized (bcXKTU.eszJ2B0a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", bcXKTU, Boolean.valueOf(bcXKTU.eLbhX59K), Integer.valueOf(bcXKTU.aXYSYCVY)), e10);
            }
        }
    }

    public static /* synthetic */ Object eszJ2B0a(BcXKTU bcXKTU, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        synchronized (bcXKTU.eszJ2B0a) {
            bcXKTU.zDWsfFRp = mY3jR;
        }
        return "DeferrableSurface-termination(" + bcXKTU + ")";
    }

    public Class dUI84() {
        return this.zPJpxWz;
    }

    public void ivfTYNl() {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR;
        synchronized (this.eszJ2B0a) {
            try {
                int i10 = this.aXYSYCVY;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.aXYSYCVY = i11;
                if (i11 == 0 && this.eLbhX59K) {
                    mY3jR = this.zDWsfFRp;
                    this.zDWsfFRp = null;
                } else {
                    mY3jR = null;
                }
                if (nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface")) {
                    nuw20tz.BcXKTU.eszJ2B0a("DeferrableSurface", "use count-1,  useCount=" + this.aXYSYCVY + " closed=" + this.eLbhX59K + " " + this);
                    if (this.aXYSYCVY == 0) {
                        uYRSwDm("Surface no longer in use", uYRSwDm.get(), uTIfLNK0.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
        }
    }

    public void mTWLV(Class cls) {
        this.zPJpxWz = cls;
    }

    public Size oZ7qYn() {
        return this.oZ7qYn;
    }

    public kh5243.N1vNRFSd osx7Pl0E() {
        return z4yzqcs.SFMiYa.rtsRj(this.dUI84);
    }

    public void q1ORKN() {
        synchronized (this.eszJ2B0a) {
            try {
                int i10 = this.aXYSYCVY;
                if (i10 == 0 && this.eLbhX59K) {
                    throw new MY3jR("Cannot begin use on a closed surface.", this);
                }
                this.aXYSYCVY = i10 + 1;
                if (nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface")) {
                    if (this.aXYSYCVY == 1) {
                        uYRSwDm("New surface in use", uYRSwDm.get(), uTIfLNK0.incrementAndGet());
                    }
                    nuw20tz.BcXKTU.eszJ2B0a("DeferrableSurface", "use count+1, useCount=" + this.aXYSYCVY + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public kh5243.N1vNRFSd qLLw0g() {
        return z4yzqcs.SFMiYa.rtsRj(this.ivfTYNl);
    }

    public int rjljd6i() {
        return this.rjljd6i;
    }

    public boolean uTIfLNK0() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            z10 = this.eLbhX59K;
        }
        return z10;
    }

    public final void uYRSwDm(String str, int i10, int i11) {
        if (!q1ORKN && nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface")) {
            nuw20tz.BcXKTU.eszJ2B0a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        nuw20tz.BcXKTU.eszJ2B0a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public abstract kh5243.N1vNRFSd yxejkub();

    public void zDWsfFRp() {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    mY3jR = null;
                } else {
                    this.eLbhX59K = true;
                    this.osx7Pl0E.eLbhX59K(null);
                    if (this.aXYSYCVY == 0) {
                        mY3jR = this.zDWsfFRp;
                        this.zDWsfFRp = null;
                    } else {
                        mY3jR = null;
                    }
                    if (nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface")) {
                        nuw20tz.BcXKTU.eszJ2B0a("DeferrableSurface", "surface closed,  useCount=" + this.aXYSYCVY + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
        }
    }

    public final kh5243.N1vNRFSd zPJpxWz() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K) {
                    return z4yzqcs.SFMiYa.uYRSwDm(new MY3jR("DeferrableSurface already closed.", this));
                }
                return yxejkub();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public BcXKTU(Size size, int i10) {
        this.eszJ2B0a = new Object();
        this.aXYSYCVY = 0;
        this.eLbhX59K = false;
        this.oZ7qYn = size;
        this.rjljd6i = i10;
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.core.impl.VaiTyLF
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return BcXKTU.eszJ2B0a(this.eszJ2B0a, mY3jR);
            }
        });
        this.ivfTYNl = n1vNRFSdEszJ2B0a;
        this.dUI84 = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.core.impl.ROakya
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return BcXKTU.aXYSYCVY(this.eszJ2B0a, mY3jR);
            }
        });
        if (nuw20tz.BcXKTU.osx7Pl0E("DeferrableSurface")) {
            uYRSwDm("Surface created", uYRSwDm.incrementAndGet(), uTIfLNK0.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            n1vNRFSdEszJ2B0a.yxejkub(new Runnable() { // from class: androidx.camera.core.impl.CPitRVD
                @Override // java.lang.Runnable
                public final void run() {
                    BcXKTU.eLbhX59K(this.njNibPNp, stackTraceString);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
    }
}
