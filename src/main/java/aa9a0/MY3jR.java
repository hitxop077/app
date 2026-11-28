package aa9a0;

import android.graphics.Bitmap;
import coil3.util.IMpOqqn;
import coil3.util.O5Z56VT6;
import coil3.util.ZKBAd;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements VI3TfJlk {
    public final IMpOqqn aXYSYCVY;
    public final coil3.util.VVpVRy eLbhX59K = coil3.util.SFMiYa.eszJ2B0a(null);
    public final coil3.NUIvmoc eszJ2B0a;

    public MY3jR(coil3.NUIvmoc nUIvmoc, IMpOqqn iMpOqqn, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = iMpOqqn;
    }

    @Override // aa9a0.VI3TfJlk
    public U080F aXYSYCVY(XbU7b xbU7b, IDClkQ0 iDClkQ0, boolean z10) {
        xbU7b.eImdmIyv();
        androidx.lifecycle.VI3TfJlk vI3TfJlkZPJpxWz = GU39Hcg.zPJpxWz(xbU7b);
        if (vI3TfJlkZPJpxWz == null) {
            vI3TfJlkZPJpxWz = z10 ? osx7Pl0E(xbU7b) : null;
        }
        return vI3TfJlkZPJpxWz != null ? new JQAVH(vI3TfJlkZPJpxWz, iDClkQ0) : AAnYcst.eszJ2B0a(AAnYcst.aXYSYCVY(iDClkQ0));
    }

    public final boolean dUI84(XbU7b xbU7b, bk1xwvoq.XbU7b xbU7b2) {
        return (W7Cnq5.osx7Pl0E(xbU7b).isEmpty() || ArraysKt.contains(ZKBAd.ivfTYNl(), GU39Hcg.osx7Pl0E(xbU7b))) && (!coil3.util.AAnYcst.zDWsfFRp(GU39Hcg.osx7Pl0E(xbU7b)) || (rjljd6i(xbU7b, GU39Hcg.osx7Pl0E(xbU7b)) && this.eLbhX59K.aXYSYCVY(xbU7b2)));
    }

    @Override // aa9a0.VI3TfJlk
    public SFMiYa eLbhX59K(SFMiYa sFMiYa) {
        boolean z10;
        coil3.Bv3FS bv3FSOsx7Pl0E = sFMiYa.osx7Pl0E();
        if (oZ7qYn(sFMiYa)) {
            z10 = false;
        } else {
            bv3FSOsx7Pl0E = bv3FSOsx7Pl0E.zDWsfFRp().aXYSYCVY(GU39Hcg.oZ7qYn(coil3.Bv3FS.RFQ3AA8.aXYSYCVY), Bitmap.Config.ARGB_8888).eszJ2B0a();
            z10 = true;
        }
        return z10 ? SFMiYa.aXYSYCVY(sFMiYa, null, null, null, null, null, null, null, null, null, bv3FSOsx7Pl0E, 511, null) : sFMiYa;
    }

    @Override // aa9a0.VI3TfJlk
    public boolean eszJ2B0a(XbU7b xbU7b, b0p387t.LNd998w.RFQ3AA8 rfq3aa8) {
        coil3.SFMiYa sFMiYaAXYSYCVY = rfq3aa8.aXYSYCVY();
        coil3.MY3jR mY3jR = sFMiYaAXYSYCVY instanceof coil3.MY3jR ? (coil3.MY3jR) sFMiYaAXYSYCVY : null;
        if (mY3jR == null) {
            return true;
        }
        return rjljd6i(xbU7b, coil3.util.AAnYcst.eLbhX59K(mY3jR.zDWsfFRp()));
    }

    @Override // aa9a0.VI3TfJlk
    public XbU7b ivfTYNl(XbU7b xbU7b) {
        XbU7b.MY3jR mY3jRZDWsfFRp = XbU7b.eTQUrp(xbU7b, null, 1, null).zDWsfFRp(this.eszJ2B0a.aXYSYCVY());
        bk1xwvoq.GU39Hcg gU39HcgUTIfLNK0 = xbU7b.oZ7qYn().uTIfLNK0();
        if (gU39HcgUTIfLNK0 == null) {
            gU39HcgUTIfLNK0 = uTIfLNK0(xbU7b);
            mY3jRZDWsfFRp.oZ7qYn(gU39HcgUTIfLNK0);
        }
        if (xbU7b.oZ7qYn().q1ORKN() == null) {
            mY3jRZDWsfFRp.dUI84(q1ORKN(xbU7b));
        }
        if (xbU7b.oZ7qYn().qLLw0g() == null) {
            mY3jRZDWsfFRp.osx7Pl0E(qLLw0g(xbU7b, gU39HcgUTIfLNK0));
        }
        return mY3jRZDWsfFRp.eszJ2B0a();
    }

    public final boolean oZ7qYn(SFMiYa sFMiYa) {
        return !coil3.util.AAnYcst.zDWsfFRp(GU39Hcg.dUI84(sFMiYa)) || this.eLbhX59K.eszJ2B0a();
    }

    public final androidx.lifecycle.VI3TfJlk osx7Pl0E(XbU7b xbU7b) {
        xbU7b.eImdmIyv();
        return coil3.util.LNd998w.ivfTYNl(xbU7b.eLbhX59K());
    }

    public final bk1xwvoq.N1vNRFSd q1ORKN(XbU7b xbU7b) {
        xbU7b.eImdmIyv();
        return xbU7b.sMxPLer();
    }

    public final bk1xwvoq.RFQ3AA8 qLLw0g(XbU7b xbU7b, bk1xwvoq.GU39Hcg gU39Hcg) {
        if (xbU7b.oZ7qYn().uTIfLNK0() == null && Intrinsics.areEqual(gU39Hcg, bk1xwvoq.GU39Hcg.eLbhX59K)) {
            return bk1xwvoq.RFQ3AA8.INEXACT;
        }
        xbU7b.eImdmIyv();
        return bk1xwvoq.RFQ3AA8.EXACT;
    }

    public final boolean rjljd6i(XbU7b xbU7b, Bitmap.Config config) {
        if (!coil3.util.AAnYcst.zDWsfFRp(config)) {
            return true;
        }
        if (!GU39Hcg.aXYSYCVY(xbU7b)) {
            return false;
        }
        xbU7b.eImdmIyv();
        return true;
    }

    public final bk1xwvoq.GU39Hcg uTIfLNK0(XbU7b xbU7b) {
        xbU7b.eImdmIyv();
        return bk1xwvoq.GU39Hcg.eLbhX59K;
    }

    @Override // aa9a0.VI3TfJlk
    public SFMiYa zDWsfFRp(XbU7b xbU7b, bk1xwvoq.XbU7b xbU7b2) {
        return new SFMiYa(xbU7b.eLbhX59K(), xbU7b2, xbU7b.sMxPLer(), xbU7b.bsO5Vo(), xbU7b.rjljd6i(), xbU7b.uYRSwDm(), xbU7b.rtsRj(), xbU7b.zPJpxWz(), xbU7b.oyaOvpOs(), zPJpxWz(xbU7b, xbU7b2));
    }

    public final coil3.Bv3FS zPJpxWz(XbU7b xbU7b, bk1xwvoq.XbU7b xbU7b2) {
        Bitmap.Config configOsx7Pl0E = GU39Hcg.osx7Pl0E(xbU7b);
        boolean zZDWsfFRp = GU39Hcg.zDWsfFRp(xbU7b);
        if (!dUI84(xbU7b, xbU7b2)) {
            configOsx7Pl0E = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zZDWsfFRp && W7Cnq5.osx7Pl0E(xbU7b).isEmpty() && configOsx7Pl0E != Bitmap.Config.ALPHA_8;
        coil3.Bv3FS.MY3jR mY3jR = new coil3.Bv3FS.MY3jR(MapsKt.plus(xbU7b.dUI84().osx7Pl0E().aXYSYCVY(), xbU7b.qLLw0g().aXYSYCVY()));
        if (configOsx7Pl0E != GU39Hcg.osx7Pl0E(xbU7b)) {
            mY3jR = mY3jR.aXYSYCVY(GU39Hcg.oZ7qYn(coil3.Bv3FS.RFQ3AA8.aXYSYCVY), configOsx7Pl0E);
        }
        if (z10 != GU39Hcg.zDWsfFRp(xbU7b)) {
            mY3jR = mY3jR.aXYSYCVY(GU39Hcg.eLbhX59K(coil3.Bv3FS.RFQ3AA8.aXYSYCVY), Boolean.valueOf(z10));
        }
        return mY3jR.eszJ2B0a();
    }
}
