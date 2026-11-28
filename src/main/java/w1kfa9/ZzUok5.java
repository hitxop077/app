package w1kfa9;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZzUok5 {
    public androidx.camera.core.impl.EzDLb aXYSYCVY;
    public androidx.camera.core.impl.BcXKTU eszJ2B0a;
    public final RFQ3AA8 osx7Pl0E;
    public final Size zDWsfFRp;
    public final pahtxf.H8UuVVi ivfTYNl = new pahtxf.H8UuVVi();
    public androidx.camera.core.impl.EzDLb.RFQ3AA8 dUI84 = null;
    public final AAnYcst eLbhX59K = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements androidx.camera.core.impl.Ncz6mJ {
        public final androidx.camera.core.impl.D4KLUvX fIz14cTt;

        public AAnYcst() {
            androidx.camera.core.impl.B7jyquGm b7jyquGmZlPyDfl = androidx.camera.core.impl.B7jyquGm.zlPyDfl();
            b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.Ncz6mJ.eImdmIyv, new MkXy0K3());
            b7jyquGmZlPyDfl.f4bPf(androidx.camera.core.impl.IDClkQ0.zPJpxWz, 34);
            dhljW(b7jyquGmZlPyDfl);
            this.fIz14cTt = b7jyquGmZlPyDfl;
        }

        public final void dhljW(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
            b7jyquGm.f4bPf(o6e1e5.Gyx10a.ydGaB1bU, ZzUok5.class);
            b7jyquGm.f4bPf(o6e1e5.Gyx10a.sgXstV, ZzUok5.class.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.ArqY6z
        public androidx.camera.core.impl.D4KLUvX getConfig() {
            return this.fIz14cTt;
        }

        @Override // androidx.camera.core.impl.Ncz6mJ
        public androidx.camera.core.impl.CkUmZ9.AAnYcst jNLC3lHE() {
            return androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ SurfaceTexture aXYSYCVY;
        public final /* synthetic */ Surface eszJ2B0a;

        public MY3jR(Surface surface, SurfaceTexture surfaceTexture) {
            this.eszJ2B0a = surface;
            this.aXYSYCVY = surfaceTexture;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.eszJ2B0a.release();
            this.aXYSYCVY.release();
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a();
    }

    public ZzUok5(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, O4Wup9pT o4Wup9pT, RFQ3AA8 rfq3aa8) {
        this.osx7Pl0E = rfq3aa8;
        Size sizeDUI84 = dUI84(gMtmhHQ, o4Wup9pT);
        this.zDWsfFRp = sizeDUI84;
        nuw20tz.BcXKTU.eszJ2B0a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeDUI84);
        this.aXYSYCVY = zDWsfFRp();
    }

    public static /* synthetic */ void eszJ2B0a(ZzUok5 zzUok5, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.EzDLb.W7Cnq5 w7Cnq5) {
        zzUok5.aXYSYCVY = zzUok5.zDWsfFRp();
        RFQ3AA8 rfq3aa8 = zzUok5.osx7Pl0E;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a();
        }
    }

    public final Size dUI84(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, O4Wup9pT o4Wup9pT) {
        Size[] sizeArrDUI84 = gMtmhHQ.ivfTYNl().dUI84(34);
        if (sizeArrDUI84 == null) {
            nuw20tz.BcXKTU.eLbhX59K("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrEszJ2B0a = this.ivfTYNl.eszJ2B0a(sizeArrDUI84);
        List listAsList = Arrays.asList(sizeArrEszJ2B0a);
        Collections.sort(listAsList, new Comparator() { // from class: w1kfa9.WK4bFH
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeOsx7Pl0E = o4Wup9pT.osx7Pl0E();
        long jMin = Math.min(((long) sizeOsx7Pl0E.getWidth()) * ((long) sizeOsx7Pl0E.getHeight()), 307200L);
        int length = sizeArrEszJ2B0a.length;
        Size size = null;
        int i10 = 0;
        while (i10 < length) {
            Size size2 = sizeArrEszJ2B0a[i10];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i10++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    public void eLbhX59K() {
        nuw20tz.BcXKTU.eszJ2B0a("MeteringRepeating", "MeteringRepeating clear!");
        androidx.camera.core.impl.BcXKTU bcXKTU = this.eszJ2B0a;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
        }
        this.eszJ2B0a = null;
    }

    public Size ivfTYNl() {
        return this.zDWsfFRp;
    }

    public androidx.camera.core.impl.EzDLb oZ7qYn() {
        return this.aXYSYCVY;
    }

    public String osx7Pl0E() {
        return "MeteringRepeating";
    }

    public androidx.camera.core.impl.Ncz6mJ rjljd6i() {
        return this.eLbhX59K;
    }

    public androidx.camera.core.impl.EzDLb zDWsfFRp() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.zDWsfFRp.getWidth(), this.zDWsfFRp.getHeight());
        Surface surface = new Surface(surfaceTexture);
        androidx.camera.core.impl.EzDLb.AAnYcst aAnYcstJAM6dcNA = androidx.camera.core.impl.EzDLb.AAnYcst.jAM6dcNA(this.eLbhX59K, this.zDWsfFRp);
        aAnYcstJAM6dcNA.nyeBEo(1);
        androidx.camera.core.impl.FtzTzIH2 ftzTzIH2 = new androidx.camera.core.impl.FtzTzIH2(surface);
        this.eszJ2B0a = ftzTzIH2;
        z4yzqcs.SFMiYa.zPJpxWz(ftzTzIH2.qLLw0g(), new MY3jR(surface, surfaceTexture), dqrdahh.MY3jR.eszJ2B0a());
        aAnYcstJAM6dcNA.q1ORKN(this.eszJ2B0a);
        androidx.camera.core.impl.EzDLb.RFQ3AA8 rfq3aa8 = this.dUI84;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        androidx.camera.core.impl.EzDLb.RFQ3AA8 rfq3aa9 = new androidx.camera.core.impl.EzDLb.RFQ3AA8(new androidx.camera.core.impl.EzDLb.LNd998w() { // from class: w1kfa9.QKCGraM
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.EzDLb.W7Cnq5 w7Cnq5) {
                ZzUok5.eszJ2B0a(this.eszJ2B0a, ezDLb, w7Cnq5);
            }
        });
        this.dUI84 = rfq3aa9;
        aAnYcstJAM6dcNA.n84TFkA9(rfq3aa9);
        return aAnYcstJAM6dcNA.mTWLV();
    }
}
