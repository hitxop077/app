package l0cqwz;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.FtzTzIH2;
import androidx.camera.core.impl.IGmZk;
import java.util.List;
import java.util.Objects;
import nuw20tz.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XR9Xco {
    public androidx.camera.core.XbU7b aXYSYCVY;
    public androidx.camera.core.XbU7b eLbhX59K;
    public FsJiNjAN.MY3jR ivfTYNl;
    public RFQ3AA8 osx7Pl0E;
    public androidx.camera.core.XbU7b zDWsfFRp;
    public Kuh1mAB7 eszJ2B0a = null;
    public AfGFIA dUI84 = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.camera.core.impl.NUIvmoc {
        public MY3jR() {
        }

        public static /* synthetic */ void ivfTYNl(MY3jR mY3jR) {
            Kuh1mAB7 kuh1mAB7 = XR9Xco.this.eszJ2B0a;
            if (kuh1mAB7 != null) {
                kuh1mAB7.mTWLV();
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void zDWsfFRp(int i10) {
            dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    XR9Xco.MY3jR.ivfTYNl(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public androidx.camera.core.impl.NUIvmoc aXYSYCVY;
        public BcXKTU eLbhX59K;
        public androidx.camera.core.impl.NUIvmoc eszJ2B0a = new MY3jR();
        public BcXKTU ivfTYNl = null;
        public BcXKTU zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends androidx.camera.core.impl.NUIvmoc {
            public MY3jR() {
            }
        }

        public static RFQ3AA8 uYRSwDm(Size size, int i10, List list, boolean z10, nuw20tz.FtRxP0tp ftRxP0tp, RNKsLmd rNKsLmd) {
            return new l0cqwz.AAnYcst(size, i10, list, z10, ftRxP0tp, rNKsLmd, new nhyo99.JmXmcSi(), new nhyo99.JmXmcSi());
        }

        public abstract nhyo99.JmXmcSi aXYSYCVY();

        public BcXKTU dUI84() {
            return this.ivfTYNl;
        }

        public abstract nuw20tz.FtRxP0tp eLbhX59K();

        public androidx.camera.core.impl.NUIvmoc eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public abstract List ivfTYNl();

        public void jAM6dcNA(Surface surface) {
            wodoxfe.HicDZW.zPJpxWz(this.zDWsfFRp == null, "The secondary surface is already set.");
            this.zDWsfFRp = new FtzTzIH2(surface, qLLw0g(), zDWsfFRp());
        }

        public void mTWLV(Surface surface, Size size, int i10) {
            this.ivfTYNl = new FtzTzIH2(surface, size, i10);
        }

        public abstract nhyo99.JmXmcSi oZ7qYn();

        public abstract RNKsLmd osx7Pl0E();

        public BcXKTU q1ORKN() {
            BcXKTU bcXKTU = this.eLbhX59K;
            Objects.requireNonNull(bcXKTU);
            return bcXKTU;
        }

        public abstract Size qLLw0g();

        public void rJCQt16(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
            this.aXYSYCVY = nUIvmoc;
        }

        public androidx.camera.core.impl.NUIvmoc rjljd6i() {
            return this.aXYSYCVY;
        }

        public void rtsRj(Surface surface) {
            wodoxfe.HicDZW.zPJpxWz(this.eLbhX59K == null, "The surface is already set.");
            this.eLbhX59K = new FtzTzIH2(surface, qLLw0g(), zDWsfFRp());
        }

        public abstract boolean uTIfLNK0();

        public void yxejkub(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
            this.eszJ2B0a = nUIvmoc;
        }

        public abstract int zDWsfFRp();

        public BcXKTU zPJpxWz() {
            return this.zDWsfFRp;
        }
    }

    public static /* synthetic */ void aXYSYCVY(XR9Xco xR9Xco, Kuh1mAB7 kuh1mAB7) {
        xR9Xco.q1ORKN(kuh1mAB7);
        xR9Xco.dUI84.oZ7qYn(kuh1mAB7);
    }

    public static /* synthetic */ void eszJ2B0a(XR9Xco xR9Xco, IGmZk iGmZk) {
        xR9Xco.getClass();
        try {
            androidx.camera.core.LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
            if (lNd998wZDWsfFRp != null) {
                xR9Xco.qLLw0g(lNd998wZDWsfFRp);
                return;
            }
            Kuh1mAB7 kuh1mAB7 = xR9Xco.eszJ2B0a;
            if (kuh1mAB7 != null) {
                xR9Xco.mTWLV(ZnYtB8l.MY3jR.eLbhX59K(kuh1mAB7.ivfTYNl(), new nuw20tz.TPlO3(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            Kuh1mAB7 kuh1mAB8 = xR9Xco.eszJ2B0a;
            if (kuh1mAB8 != null) {
                xR9Xco.mTWLV(ZnYtB8l.MY3jR.eLbhX59K(kuh1mAB8.ivfTYNl(), new nuw20tz.TPlO3(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    public static /* synthetic */ void ivfTYNl(XR9Xco xR9Xco, IGmZk iGmZk) {
        xR9Xco.getClass();
        try {
            androidx.camera.core.LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
            if (lNd998wZDWsfFRp != null) {
                xR9Xco.uTIfLNK0(lNd998wZDWsfFRp);
            }
        } catch (IllegalStateException e10) {
            nuw20tz.BcXKTU.zDWsfFRp("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    public static IGmZk oZ7qYn(nuw20tz.FtRxP0tp ftRxP0tp, int i10, int i11, int i12) {
        return ftRxP0tp != null ? ftRxP0tp.eszJ2B0a(i10, i11, i12, 4, 0L) : PNhZ1c.eszJ2B0a(i10, i11, i12, 4);
    }

    public static /* synthetic */ void osx7Pl0E(androidx.camera.core.XbU7b xbU7b) {
        if (xbU7b != null) {
            xbU7b.zPJpxWz();
        }
    }

    public static /* synthetic */ void zDWsfFRp(androidx.camera.core.XbU7b xbU7b) {
        if (xbU7b != null) {
            xbU7b.zPJpxWz();
        }
    }

    public void jAM6dcNA(androidx.camera.core.AAnYcst.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.HicDZW.zPJpxWz(this.aXYSYCVY != null, "The ImageReader is not initialized.");
        this.aXYSYCVY.qLLw0g(mY3jR);
    }

    public void mTWLV(ZnYtB8l.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        Kuh1mAB7 kuh1mAB7 = this.eszJ2B0a;
        if (kuh1mAB7 == null || kuh1mAB7.ivfTYNl() != mY3jR.aXYSYCVY()) {
            return;
        }
        this.eszJ2B0a.uYRSwDm(mY3jR.eszJ2B0a());
    }

    public void q1ORKN(Kuh1mAB7 kuh1mAB7) {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.HicDZW.zPJpxWz(kuh1mAB7.rjljd6i().size() == 1, "only one capture stage is supported.");
        wodoxfe.HicDZW.zPJpxWz(rjljd6i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.eszJ2B0a = kuh1mAB7;
        z4yzqcs.SFMiYa.zPJpxWz(kuh1mAB7.eszJ2B0a(), new AAnYcst(kuh1mAB7), dqrdahh.MY3jR.eszJ2B0a());
    }

    public void qLLw0g(androidx.camera.core.LNd998w lNd998w) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.eszJ2B0a == null) {
            nuw20tz.BcXKTU.q1ORKN("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + lNd998w);
            lNd998w.close();
            return;
        }
        if (((Integer) lNd998w.nCkWf().aXYSYCVY().zDWsfFRp(this.eszJ2B0a.zPJpxWz())) != null) {
            zPJpxWz(lNd998w);
        } else {
            nuw20tz.BcXKTU.q1ORKN("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            lNd998w.close();
        }
    }

    public final void rJCQt16(IGmZk iGmZk) {
        iGmZk.dUI84(new IGmZk.MY3jR() { // from class: l0cqwz.JmXmcSi
            @Override // androidx.camera.core.impl.IGmZk.MY3jR
            public final void eszJ2B0a(IGmZk iGmZk2) {
                XR9Xco.eszJ2B0a(this.eszJ2B0a, iGmZk2);
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
    }

    public int rjljd6i() {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.HicDZW.zPJpxWz(this.aXYSYCVY != null, "The ImageReader is not initialized.");
        return this.aXYSYCVY.rjljd6i();
    }

    public FsJiNjAN.MY3jR rtsRj(RFQ3AA8 rfq3aa8) {
        IGmZk iGmZk;
        wodoxfe.MY3jR mY3jR;
        androidx.camera.core.N1vNRFSd n1vNRFSd;
        IGmZk iGmZk2;
        wodoxfe.HicDZW.zPJpxWz(this.osx7Pl0E == null && this.aXYSYCVY == null, "CaptureNode does not support recreation yet.");
        this.osx7Pl0E = rfq3aa8;
        Size sizeQLLw0g = rfq3aa8.qLLw0g();
        int iZDWsfFRp = rfq3aa8.zDWsfFRp();
        boolean zUTIfLNK0 = rfq3aa8.uTIfLNK0();
        androidx.camera.core.impl.NUIvmoc mY3jR2 = new MY3jR();
        boolean z10 = rfq3aa8.ivfTYNl().size() > 1;
        androidx.camera.core.impl.NUIvmoc nUIvmocAXYSYCVY = null;
        if (zUTIfLNK0) {
            rfq3aa8.eLbhX59K();
            AfGFIA afGFIA = new AfGFIA(oZ7qYn(null, sizeQLLw0g.getWidth(), sizeQLLw0g.getHeight(), iZDWsfFRp));
            this.dUI84 = afGFIA;
            iGmZk = afGFIA;
            mY3jR = new wodoxfe.MY3jR() { // from class: l0cqwz.U080F
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    XR9Xco.aXYSYCVY(this.eszJ2B0a, (Kuh1mAB7) obj);
                }
            };
            n1vNRFSd = null;
        } else {
            rfq3aa8.eLbhX59K();
            if (z10) {
                androidx.camera.core.N1vNRFSd n1vNRFSd2 = new androidx.camera.core.N1vNRFSd(sizeQLLw0g.getWidth(), sizeQLLw0g.getHeight(), 256, 4);
                androidx.camera.core.impl.NUIvmoc nUIvmocAXYSYCVY2 = androidx.camera.core.impl.O5Z56VT6.aXYSYCVY(mY3jR2, n1vNRFSd2.uTIfLNK0());
                n1vNRFSd = new androidx.camera.core.N1vNRFSd(sizeQLLw0g.getWidth(), sizeQLLw0g.getHeight(), 32, 4);
                androidx.camera.core.impl.NUIvmoc[] nUIvmocArr = {mY3jR2, n1vNRFSd.uTIfLNK0()};
                mY3jR2 = nUIvmocAXYSYCVY2;
                nUIvmocAXYSYCVY = androidx.camera.core.impl.O5Z56VT6.aXYSYCVY(nUIvmocArr);
                iGmZk2 = n1vNRFSd2;
            } else {
                androidx.camera.core.N1vNRFSd n1vNRFSd3 = new androidx.camera.core.N1vNRFSd(sizeQLLw0g.getWidth(), sizeQLLw0g.getHeight(), iZDWsfFRp, 4);
                mY3jR2 = androidx.camera.core.impl.O5Z56VT6.aXYSYCVY(mY3jR2, n1vNRFSd3.uTIfLNK0());
                iGmZk2 = n1vNRFSd3;
                n1vNRFSd = null;
            }
            mY3jR = new wodoxfe.MY3jR() { // from class: l0cqwz.SFMiYa
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    this.eszJ2B0a.q1ORKN((Kuh1mAB7) obj);
                }
            };
            iGmZk = iGmZk2;
        }
        rfq3aa8.yxejkub(mY3jR2);
        if (z10 && nUIvmocAXYSYCVY != null) {
            rfq3aa8.rJCQt16(nUIvmocAXYSYCVY);
        }
        Surface surface = iGmZk.getSurface();
        Objects.requireNonNull(surface);
        rfq3aa8.rtsRj(surface);
        this.aXYSYCVY = new androidx.camera.core.XbU7b(iGmZk);
        rJCQt16(iGmZk);
        rfq3aa8.osx7Pl0E();
        if (z10 && n1vNRFSd != null) {
            rfq3aa8.jAM6dcNA(n1vNRFSd.getSurface());
            this.eLbhX59K = new androidx.camera.core.XbU7b(n1vNRFSd);
            rJCQt16(n1vNRFSd);
        }
        rfq3aa8.oZ7qYn().eszJ2B0a(mY3jR);
        rfq3aa8.aXYSYCVY().eszJ2B0a(new wodoxfe.MY3jR() { // from class: l0cqwz.Gyx10a
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                this.eszJ2B0a.mTWLV((ZnYtB8l.MY3jR) obj);
            }
        });
        FsJiNjAN.MY3jR mY3jRIvfTYNl = FsJiNjAN.MY3jR.ivfTYNl(rfq3aa8.zDWsfFRp(), rfq3aa8.ivfTYNl());
        this.ivfTYNl = mY3jRIvfTYNl;
        return mY3jRIvfTYNl;
    }

    public final void uTIfLNK0(androidx.camera.core.LNd998w lNd998w) {
        if (this.eszJ2B0a == null) {
            nuw20tz.BcXKTU.q1ORKN("CaptureNode", "Postview image is closed due to request completed or aborted");
            lNd998w.close();
        } else {
            FsJiNjAN.MY3jR mY3jR = this.ivfTYNl;
            Objects.requireNonNull(mY3jR);
            mY3jR.zDWsfFRp().accept(FsJiNjAN.AAnYcst.eLbhX59K(this.eszJ2B0a, lNd998w));
        }
    }

    public void uYRSwDm() {
        irvr1b.LksRT6.aXYSYCVY();
        RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
        Objects.requireNonNull(rfq3aa8);
        androidx.camera.core.XbU7b xbU7b = this.aXYSYCVY;
        Objects.requireNonNull(xbU7b);
        yxejkub(rfq3aa8, xbU7b, this.eLbhX59K, this.zDWsfFRp);
    }

    public final void yxejkub(RFQ3AA8 rfq3aa8, final androidx.camera.core.XbU7b xbU7b, final androidx.camera.core.XbU7b xbU7b2, final androidx.camera.core.XbU7b xbU7b3) {
        rfq3aa8.q1ORKN().zDWsfFRp();
        rfq3aa8.q1ORKN().qLLw0g().yxejkub(new Runnable() { // from class: l0cqwz.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                xbU7b.zPJpxWz();
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
        if (rfq3aa8.dUI84() != null) {
            rfq3aa8.dUI84().zDWsfFRp();
            rfq3aa8.dUI84().qLLw0g().yxejkub(new Runnable() { // from class: l0cqwz.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    XR9Xco.osx7Pl0E(xbU7b3);
                }
            }, dqrdahh.MY3jR.zDWsfFRp());
        }
        if (rfq3aa8.ivfTYNl().size() <= 1 || rfq3aa8.zPJpxWz() == null) {
            return;
        }
        rfq3aa8.zPJpxWz().zDWsfFRp();
        rfq3aa8.zPJpxWz().qLLw0g().yxejkub(new Runnable() { // from class: l0cqwz.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                XR9Xco.zDWsfFRp(xbU7b2);
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
    }

    public final void zPJpxWz(androidx.camera.core.LNd998w lNd998w) {
        Kuh1mAB7 kuh1mAB7;
        Kuh1mAB7 kuh1mAB8;
        irvr1b.LksRT6.aXYSYCVY();
        FsJiNjAN.MY3jR mY3jR = this.ivfTYNl;
        Objects.requireNonNull(mY3jR);
        mY3jR.eszJ2B0a().accept(FsJiNjAN.AAnYcst.eLbhX59K(this.eszJ2B0a, lNd998w));
        Kuh1mAB7 kuh1mAB9 = this.eszJ2B0a;
        RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
        boolean z10 = rfq3aa8 != null && rfq3aa8.ivfTYNl().size() > 1;
        if (z10 && (kuh1mAB8 = this.eszJ2B0a) != null) {
            kuh1mAB8.qLLw0g().n84TFkA9(lNd998w.getFormat(), true);
        }
        if (!z10 || ((kuh1mAB7 = this.eszJ2B0a) != null && kuh1mAB7.qLLw0g().rtsRj())) {
            this.eszJ2B0a = null;
        }
        kuh1mAB9.rtsRj();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ Kuh1mAB7 eszJ2B0a;

        public AAnYcst(Kuh1mAB7 kuh1mAB7) {
            this.eszJ2B0a = kuh1mAB7;
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            irvr1b.LksRT6.aXYSYCVY();
            if (this.eszJ2B0a == XR9Xco.this.eszJ2B0a) {
                nuw20tz.BcXKTU.q1ORKN("CaptureNode", "request aborted, id=" + XR9Xco.this.eszJ2B0a.ivfTYNl());
                if (XR9Xco.this.dUI84 != null) {
                    XR9Xco.this.dUI84.rjljd6i();
                }
                XR9Xco.this.eszJ2B0a = null;
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
