package nhyo99;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.GAJbYy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import nuw20tz.HTDmd;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class UjGBKKw {
    public final Matrix aXYSYCVY;
    public final GAJbYy dUI84;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public int oZ7qYn;
    public final int osx7Pl0E;
    public MY3jR q1ORKN;
    public Wl27nX2 qLLw0g;
    public int rjljd6i;
    public final Rect zDWsfFRp;
    public boolean zPJpxWz = false;
    public final Set uTIfLNK0 = new HashSet();
    public boolean uYRSwDm = false;
    public final List yxejkub = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends BcXKTU {
        public O0DWnU jAM6dcNA;
        public androidx.concurrent.futures.RFQ3AA8.MY3jR mTWLV;
        public BcXKTU rJCQt16;
        public final kh5243.N1vNRFSd yxejkub;

        public MY3jR(Size size, int i10) {
            super(size, i10);
            this.yxejkub = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nhyo99.RNKsLmd
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return UjGBKKw.MY3jR.jAM6dcNA(this.eszJ2B0a, mY3jR);
                }
            });
        }

        public static /* synthetic */ Object jAM6dcNA(MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
            mY3jR.mTWLV = mY3jR2;
            return "SettableFuture hashCode: " + mY3jR.hashCode();
        }

        public static /* synthetic */ void rJCQt16(MY3jR mY3jR) {
            O0DWnU o0DWnU = mY3jR.jAM6dcNA;
            if (o0DWnU != null) {
                o0DWnU.rjljd6i();
            }
            if (mY3jR.rJCQt16 == null) {
                mY3jR.mTWLV.zDWsfFRp();
            }
            mY3jR.rJCQt16 = null;
        }

        public boolean n84TFkA9(final BcXKTU bcXKTU, Runnable runnable) {
            irvr1b.LksRT6.aXYSYCVY();
            wodoxfe.HicDZW.dUI84(bcXKTU);
            BcXKTU bcXKTU2 = this.rJCQt16;
            if (bcXKTU2 == bcXKTU) {
                return false;
            }
            wodoxfe.HicDZW.zPJpxWz(bcXKTU2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            wodoxfe.HicDZW.aXYSYCVY(oZ7qYn().equals(bcXKTU.oZ7qYn()), String.format("The provider's size(%s) must match the parent(%s)", oZ7qYn(), bcXKTU.oZ7qYn()));
            wodoxfe.HicDZW.aXYSYCVY(rjljd6i() == bcXKTU.rjljd6i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(rjljd6i()), Integer.valueOf(bcXKTU.rjljd6i())));
            wodoxfe.HicDZW.zPJpxWz(!uTIfLNK0(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.rJCQt16 = bcXKTU;
            z4yzqcs.SFMiYa.oyaOvpOs(bcXKTU.zPJpxWz(), this.mTWLV);
            bcXKTU.q1ORKN();
            qLLw0g().yxejkub(new Runnable() { // from class: nhyo99.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    bcXKTU.ivfTYNl();
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
            bcXKTU.osx7Pl0E().yxejkub(runnable, dqrdahh.MY3jR.zDWsfFRp());
            return true;
        }

        public void oyaOvpOs(O0DWnU o0DWnU) {
            wodoxfe.HicDZW.zPJpxWz(this.jAM6dcNA == null, "Consumer can only be linked once.");
            this.jAM6dcNA = o0DWnU;
        }

        public boolean rtsRj() {
            irvr1b.LksRT6.aXYSYCVY();
            return this.rJCQt16 == null && !uTIfLNK0();
        }

        @Override // androidx.camera.core.impl.BcXKTU
        public kh5243.N1vNRFSd yxejkub() {
            return this.yxejkub;
        }

        @Override // androidx.camera.core.impl.BcXKTU
        public void zDWsfFRp() {
            super.zDWsfFRp();
            irvr1b.LksRT6.ivfTYNl(new Runnable() { // from class: nhyo99.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    UjGBKKw.MY3jR.rJCQt16(this.njNibPNp);
                }
            });
        }
    }

    public UjGBKKw(int i10, int i11, GAJbYy gAJbYy, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.osx7Pl0E = i10;
        this.eszJ2B0a = i11;
        this.dUI84 = gAJbYy;
        this.aXYSYCVY = matrix;
        this.eLbhX59K = z10;
        this.zDWsfFRp = rect;
        this.rjljd6i = i12;
        this.oZ7qYn = i13;
        this.ivfTYNl = z11;
        this.q1ORKN = new MY3jR(gAJbYy.osx7Pl0E(), i11);
    }

    public static /* synthetic */ void aXYSYCVY(UjGBKKw ujGBKKw) {
        if (ujGBKKw.uYRSwDm) {
            return;
        }
        ujGBKKw.bsO5Vo();
    }

    public static /* synthetic */ void eLbhX59K(UjGBKKw ujGBKKw, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (ujGBKKw.rjljd6i != i10) {
            ujGBKKw.rjljd6i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (ujGBKKw.oZ7qYn != i11) {
            ujGBKKw.oZ7qYn = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            ujGBKKw.c1pvtY();
        }
    }

    public static /* synthetic */ void eszJ2B0a(final UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: nhyo99.EY5bX
            @Override // java.lang.Runnable
            public final void run() {
                UjGBKKw.aXYSYCVY(this.njNibPNp);
            }
        });
    }

    public static /* synthetic */ kh5243.N1vNRFSd zDWsfFRp(UjGBKKw ujGBKKw, final MY3jR mY3jR, int i10, HTDmd.MY3jR mY3jR2, HTDmd.MY3jR mY3jR3, Surface surface) {
        ujGBKKw.getClass();
        wodoxfe.HicDZW.dUI84(surface);
        try {
            mY3jR.q1ORKN();
            O0DWnU o0DWnU = new O0DWnU(surface, ujGBKKw.oyaOvpOs(), i10, ujGBKKw.dUI84.osx7Pl0E(), mY3jR2, mY3jR3, ujGBKKw.aXYSYCVY);
            o0DWnU.oZ7qYn().yxejkub(new Runnable() { // from class: nhyo99.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.ivfTYNl();
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
            mY3jR.oyaOvpOs(o0DWnU);
            return z4yzqcs.SFMiYa.mTWLV(o0DWnU);
        } catch (BcXKTU.MY3jR e10) {
            return z4yzqcs.SFMiYa.uYRSwDm(e10);
        }
    }

    public void bsO5Vo() {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        if (this.q1ORKN.rtsRj()) {
            return;
        }
        this.zPJpxWz = false;
        this.q1ORKN.zDWsfFRp();
        this.q1ORKN = new MY3jR(this.dUI84.osx7Pl0E(), this.eszJ2B0a);
        Iterator it2 = this.uTIfLNK0.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
    }

    public final void c1pvtY() {
        irvr1b.LksRT6.aXYSYCVY();
        Wl27nX2.GU39Hcg gU39HcgDUI84 = Wl27nX2.GU39Hcg.dUI84(this.zDWsfFRp, this.rjljd6i, this.oZ7qYn, n84TFkA9(), this.aXYSYCVY, this.ivfTYNl);
        Wl27nX2 wl27nX2 = this.qLLw0g;
        if (wl27nX2 != null) {
            wl27nX2.eImdmIyv(gU39HcgDUI84);
        }
        Iterator it2 = this.yxejkub.iterator();
        while (it2.hasNext()) {
            ((wodoxfe.MY3jR) it2.next()).accept(gU39HcgDUI84);
        }
    }

    public final void dUI84() {
        wodoxfe.HicDZW.zPJpxWz(!this.zPJpxWz, "Consumer can only be linked once.");
        this.zPJpxWz = true;
    }

    public void eImdmIyv(BcXKTU bcXKTU) {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        MY3jR mY3jR = this.q1ORKN;
        Objects.requireNonNull(mY3jR);
        mY3jR.n84TFkA9(bcXKTU, new PGzD6265(mY3jR));
    }

    public void ivfTYNl(Runnable runnable) {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        this.uTIfLNK0.add(runnable);
    }

    public Matrix jAM6dcNA() {
        return this.aXYSYCVY;
    }

    public void mK94T(final int i10, final int i11) {
        irvr1b.LksRT6.ivfTYNl(new Runnable() { // from class: nhyo99.ZKBAd
            @Override // java.lang.Runnable
            public final void run() {
                UjGBKKw.eLbhX59K(this.njNibPNp, i10, i11);
            }
        });
    }

    public int mTWLV() {
        return this.eszJ2B0a;
    }

    public boolean n84TFkA9() {
        return this.eLbhX59K;
    }

    public final void oZ7qYn() {
        wodoxfe.HicDZW.zPJpxWz(!this.uYRSwDm, "Edge is already closed.");
    }

    public void osx7Pl0E(wodoxfe.MY3jR mY3jR) {
        wodoxfe.HicDZW.dUI84(mY3jR);
        this.yxejkub.add(mY3jR);
    }

    public int oyaOvpOs() {
        return this.osx7Pl0E;
    }

    public Wl27nX2 q1ORKN(androidx.camera.core.impl.QChIE25g qChIE25g, boolean z10) {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        Wl27nX2 wl27nX2 = new Wl27nX2(this.dUI84.osx7Pl0E(), qChIE25g, z10, this.dUI84.aXYSYCVY(), this.dUI84.dUI84(), this.dUI84.eLbhX59K(), new Runnable() { // from class: nhyo99.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                UjGBKKw.eszJ2B0a(this.njNibPNp);
            }
        });
        try {
            final BcXKTU bcXKTUUYRSwDm = wl27nX2.uYRSwDm();
            MY3jR mY3jR = this.q1ORKN;
            Objects.requireNonNull(mY3jR);
            if (mY3jR.n84TFkA9(bcXKTUUYRSwDm, new PGzD6265(mY3jR))) {
                kh5243.N1vNRFSd n1vNRFSdQLLw0g = mY3jR.qLLw0g();
                Objects.requireNonNull(bcXKTUUYRSwDm);
                n1vNRFSdQLLw0g.yxejkub(new Runnable() { // from class: nhyo99.ItX6BnZf
                    @Override // java.lang.Runnable
                    public final void run() {
                        bcXKTUUYRSwDm.zDWsfFRp();
                    }
                }, dqrdahh.MY3jR.eszJ2B0a());
            }
            this.qLLw0g = wl27nX2;
            c1pvtY();
            return wl27nX2;
        } catch (BcXKTU.MY3jR e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            wl27nX2.mK94T();
            throw e11;
        }
    }

    public Wl27nX2 qLLw0g(androidx.camera.core.impl.QChIE25g qChIE25g) {
        return q1ORKN(qChIE25g, true);
    }

    public int rJCQt16() {
        return this.rjljd6i;
    }

    public final void rjljd6i() {
        irvr1b.LksRT6.aXYSYCVY();
        this.q1ORKN.zDWsfFRp();
        this.uYRSwDm = true;
        this.yxejkub.clear();
        this.uTIfLNK0.clear();
    }

    public GAJbYy rtsRj() {
        return this.dUI84;
    }

    public boolean sMxPLer() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "SurfaceEdge{targets=" + this.osx7Pl0E + ", format=" + this.eszJ2B0a + ", resolution=" + this.dUI84.osx7Pl0E() + ", cropRect=" + this.zDWsfFRp + ", rotationDegrees=" + this.rjljd6i + ", mirroring=" + this.ivfTYNl + ", sensorToBufferTransform= " + this.aXYSYCVY + ", rotationInTransform= " + irvr1b.RkdvoZ.dUI84(this.aXYSYCVY) + ", isMirrorInTransform= " + irvr1b.RkdvoZ.q1ORKN(this.aXYSYCVY) + ", isClosed=" + this.uYRSwDm + '}';
    }

    public final void uTIfLNK0() {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        this.q1ORKN.zDWsfFRp();
    }

    public Rect uYRSwDm() {
        return this.zDWsfFRp;
    }

    public BcXKTU yxejkub() {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        dUI84();
        return this.q1ORKN;
    }

    public kh5243.N1vNRFSd zPJpxWz(final int i10, final HTDmd.MY3jR mY3jR, final HTDmd.MY3jR mY3jR2) {
        irvr1b.LksRT6.aXYSYCVY();
        oZ7qYn();
        dUI84();
        final MY3jR mY3jR3 = this.q1ORKN;
        return z4yzqcs.SFMiYa.eImdmIyv(mY3jR3.zPJpxWz(), new z4yzqcs.MY3jR() { // from class: nhyo99.GMtmhHQ
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                return UjGBKKw.zDWsfFRp(this.eszJ2B0a, mY3jR3, i10, mY3jR, mY3jR2, (Surface) obj);
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
    }
}
