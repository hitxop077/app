package azd8af;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil.util.JmXmcSi;
import coil.util.O5Z56VT6;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final JmXmcSi aXYSYCVY;
    public final coil.util.U080F eLbhX59K;
    public final coil.N1vNRFSd eszJ2B0a;

    public SFMiYa(coil.N1vNRFSd n1vNRFSd, JmXmcSi jmXmcSi, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = jmXmcSi;
        this.eLbhX59K = coil.util.XbU7b.eszJ2B0a(o5z56vt6);
    }

    public final N1vNRFSd aXYSYCVY(W7Cnq5 w7Cnq5, Throwable th2) {
        Drawable drawableOyaOvpOs;
        if (!(th2 instanceof JQAVH) || (drawableOyaOvpOs = w7Cnq5.n84TFkA9()) == null) {
            drawableOyaOvpOs = w7Cnq5.oyaOvpOs();
        }
        return new N1vNRFSd(drawableOyaOvpOs, w7Cnq5, th2);
    }

    public final VVpVRy dUI84(W7Cnq5 w7Cnq5, IDClkQ0 iDClkQ0) {
        androidx.lifecycle.VI3TfJlk vI3TfJlkMK94T = w7Cnq5.mK94T();
        w7Cnq5.sgXstV();
        return new MY3jR(vI3TfJlkMK94T, iDClkQ0);
    }

    public final boolean eLbhX59K(W7Cnq5 w7Cnq5, Bitmap.Config config) {
        if (!coil.util.MY3jR.zDWsfFRp(config)) {
            return true;
        }
        if (!w7Cnq5.oZ7qYn()) {
            return false;
        }
        w7Cnq5.sgXstV();
        return true;
    }

    public final boolean eszJ2B0a(Lx1jI lx1jI) {
        return !coil.util.MY3jR.zDWsfFRp(lx1jI.osx7Pl0E()) || this.eLbhX59K.eszJ2B0a();
    }

    public final boolean ivfTYNl(W7Cnq5 w7Cnq5) {
        return w7Cnq5.aNB31q().isEmpty() || ArraysKt.contains(coil.util.Lx1jI.uYRSwDm(), w7Cnq5.zPJpxWz());
    }

    public final Lx1jI osx7Pl0E(W7Cnq5 w7Cnq5, l2hxr7s.GU39Hcg gU39Hcg) {
        Bitmap.Config configZPJpxWz = (ivfTYNl(w7Cnq5) && zDWsfFRp(w7Cnq5, gU39Hcg)) ? w7Cnq5.zPJpxWz() : Bitmap.Config.ARGB_8888;
        AAnYcst aAnYcstJdF33N = this.aXYSYCVY.aXYSYCVY() ? w7Cnq5.jdF33N() : AAnYcst.DISABLED;
        l2hxr7s.RFQ3AA8 rfq3aa8ZDWsfFRp = gU39Hcg.zDWsfFRp();
        l2hxr7s.RFQ3AA8.AAnYcst aAnYcst = l2hxr7s.RFQ3AA8.AAnYcst.eszJ2B0a;
        return new Lx1jI(w7Cnq5.q1ORKN(), configZPJpxWz, w7Cnq5.qLLw0g(), gU39Hcg, (Intrinsics.areEqual(rfq3aa8ZDWsfFRp, aAnYcst) || Intrinsics.areEqual(gU39Hcg.eLbhX59K(), aAnYcst)) ? l2hxr7s.W7Cnq5.FIT : w7Cnq5.d3penA(), coil.util.HicDZW.eszJ2B0a(w7Cnq5), w7Cnq5.rjljd6i() && w7Cnq5.aNB31q().isEmpty() && configZPJpxWz != Bitmap.Config.ALPHA_8, w7Cnq5.ceTXybVl(), w7Cnq5.jAM6dcNA(), w7Cnq5.c1pvtY(), w7Cnq5.myMyVU(), w7Cnq5.gA0EO(), w7Cnq5.wtGiK9b(), w7Cnq5.rtsRj(), aAnYcstJdF33N);
    }

    public final boolean zDWsfFRp(W7Cnq5 w7Cnq5, l2hxr7s.GU39Hcg gU39Hcg) {
        if (coil.util.MY3jR.zDWsfFRp(w7Cnq5.zPJpxWz())) {
            return eLbhX59K(w7Cnq5, w7Cnq5.zPJpxWz()) && this.eLbhX59K.aXYSYCVY(gU39Hcg);
        }
        return true;
    }
}
