package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.drawscope.W7Cnq5;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.Lx1jI;
import androidx.compose.ui.text.style.O5Z56VT6;
import androidx.compose.ui.text.style.U080F;
import fu36n3.VVpVRy;
import fxz8mb.H8UuVVi;
import fxz8mb.Jg4Z0Io9;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final float aXYSYCVY(float f10) {
        if (f10 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f10;
    }

    public static final EY5bX eLbhX59K(long j10, boolean z10, long j11, androidx.compose.ui.text.style.MY3jR mY3jR) {
        long jOsx7Pl0E = j11;
        boolean z11 = false;
        boolean z12 = z10 && H8UuVVi.dUI84(Jg4Z0Io9.dUI84(j10), H8UuVVi.aXYSYCVY.aXYSYCVY()) && Jg4Z0Io9.oZ7qYn(j10) != 0.0f;
        ANa7XE.MY3jR mY3jR2 = ANa7XE.aXYSYCVY;
        boolean z13 = (ANa7XE.yxejkub(jOsx7Pl0E, mY3jR2.osx7Pl0E()) || ANa7XE.yxejkub(jOsx7Pl0E, mY3jR2.ivfTYNl())) ? false : true;
        if (mY3jR != null) {
            if (!androidx.compose.ui.text.style.MY3jR.dUI84(mY3jR.zPJpxWz(), androidx.compose.ui.text.style.MY3jR.aXYSYCVY.eszJ2B0a())) {
                z11 = true;
            }
        }
        if (!z12 && !z13 && !z11) {
            return null;
        }
        long jEszJ2B0a = z12 ? j10 : Jg4Z0Io9.aXYSYCVY.eszJ2B0a();
        if (!z13) {
            jOsx7Pl0E = mY3jR2.osx7Pl0E();
        }
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, jEszJ2B0a, z11 ? mY3jR : null, (U080F) null, (yerx2.N1vNRFSd) null, jOsx7Pl0E, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 63103, (DefaultConstructorMarker) null);
    }

    public static final EY5bX eszJ2B0a(androidx.compose.ui.text.platform.W7Cnq5 w7Cnq5, EY5bX eY5bX, Function4 function4, fxz8mb.LNd998w lNd998w, boolean z10) {
        long jDUI84 = Jg4Z0Io9.dUI84(eY5bX.qLLw0g());
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            w7Cnq5.setTextSize(lNd998w.r1Qlf(eY5bX.qLLw0g()));
        } else if (H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
            w7Cnq5.setTextSize(w7Cnq5.getTextSize() * Jg4Z0Io9.oZ7qYn(eY5bX.qLLw0g()));
        }
        if (zDWsfFRp(eY5bX)) {
            VI3TfJlk vI3TfJlkRjljd6i = eY5bX.rjljd6i();
            ZKBAd zKBAdUYRSwDm = eY5bX.uYRSwDm();
            if (zKBAdUYRSwDm == null) {
                zKBAdUYRSwDm = ZKBAd.vo5p9AUA.dUI84();
            }
            IMpOqqn iMpOqqnQ1ORKN = eY5bX.q1ORKN();
            IMpOqqn iMpOqqnELbhX59K = IMpOqqn.eLbhX59K(iMpOqqnQ1ORKN != null ? iMpOqqnQ1ORKN.rjljd6i() : IMpOqqn.aXYSYCVY.aXYSYCVY());
            PGzD6265 pGzD6265UTIfLNK0 = eY5bX.uTIfLNK0();
            w7Cnq5.setTypeface((Typeface) function4.invoke(vI3TfJlkRjljd6i, zKBAdUYRSwDm, iMpOqqnELbhX59K, PGzD6265.ivfTYNl(pGzD6265UTIfLNK0 != null ? pGzD6265UTIfLNK0.uTIfLNK0() : PGzD6265.aXYSYCVY.eszJ2B0a())));
        }
        if (eY5bX.mTWLV() != null && !Intrinsics.areEqual(eY5bX.mTWLV(), yerx2.N1vNRFSd.gmzPK.eszJ2B0a())) {
            MY3jR.eszJ2B0a.aXYSYCVY(w7Cnq5, eY5bX.mTWLV());
        }
        if (eY5bX.zPJpxWz() != null && !Intrinsics.areEqual(eY5bX.zPJpxWz(), "")) {
            w7Cnq5.setFontFeatureSettings(eY5bX.zPJpxWz());
        }
        if (eY5bX.n84TFkA9() != null && !Intrinsics.areEqual(eY5bX.n84TFkA9(), U080F.eLbhX59K.eszJ2B0a())) {
            w7Cnq5.setTextScaleX(w7Cnq5.getTextScaleX() * eY5bX.n84TFkA9().aXYSYCVY());
            w7Cnq5.setTextSkewX(w7Cnq5.getTextSkewX() + eY5bX.n84TFkA9().eLbhX59K());
        }
        w7Cnq5.osx7Pl0E(eY5bX.dUI84());
        w7Cnq5.ivfTYNl(eY5bX.osx7Pl0E(), VVpVRy.aXYSYCVY.eszJ2B0a(), eY5bX.eLbhX59K());
        w7Cnq5.oZ7qYn(eY5bX.jAM6dcNA());
        w7Cnq5.rjljd6i(eY5bX.rtsRj());
        w7Cnq5.dUI84(eY5bX.oZ7qYn());
        if (H8UuVVi.dUI84(Jg4Z0Io9.dUI84(eY5bX.yxejkub()), mY3jR.aXYSYCVY()) && Jg4Z0Io9.oZ7qYn(eY5bX.yxejkub()) != 0.0f) {
            float textSize = w7Cnq5.getTextSize() * w7Cnq5.getTextScaleX();
            float fR1Qlf = lNd998w.r1Qlf(eY5bX.yxejkub());
            if (textSize != 0.0f) {
                w7Cnq5.setLetterSpacing(fR1Qlf / textSize);
            }
        } else if (H8UuVVi.dUI84(Jg4Z0Io9.dUI84(eY5bX.yxejkub()), mY3jR.eszJ2B0a())) {
            w7Cnq5.setLetterSpacing(Jg4Z0Io9.oZ7qYn(eY5bX.yxejkub()));
        }
        return eLbhX59K(eY5bX.yxejkub(), z10, eY5bX.zDWsfFRp(), eY5bX.ivfTYNl());
    }

    public static final void ivfTYNl(androidx.compose.ui.text.platform.W7Cnq5 w7Cnq5, O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == null) {
            o5z56vt6 = O5Z56VT6.eLbhX59K.eszJ2B0a();
        }
        w7Cnq5.setFlags(o5z56vt6.eLbhX59K() ? w7Cnq5.getFlags() | 128 : w7Cnq5.getFlags() & (-129));
        int iAXYSYCVY = o5z56vt6.aXYSYCVY();
        O5Z56VT6.AAnYcst.MY3jR mY3jR = O5Z56VT6.AAnYcst.eszJ2B0a;
        if (O5Z56VT6.AAnYcst.ivfTYNl(iAXYSYCVY, mY3jR.aXYSYCVY())) {
            w7Cnq5.setFlags(w7Cnq5.getFlags() | 64);
            w7Cnq5.setHinting(0);
        } else if (O5Z56VT6.AAnYcst.ivfTYNl(iAXYSYCVY, mY3jR.eszJ2B0a())) {
            w7Cnq5.getFlags();
            w7Cnq5.setHinting(1);
        } else if (!O5Z56VT6.AAnYcst.ivfTYNl(iAXYSYCVY, mY3jR.eLbhX59K())) {
            w7Cnq5.getFlags();
        } else {
            w7Cnq5.getFlags();
            w7Cnq5.setHinting(0);
        }
    }

    public static final boolean zDWsfFRp(EY5bX eY5bX) {
        return (eY5bX.rjljd6i() == null && eY5bX.q1ORKN() == null && eY5bX.uYRSwDm() == null) ? false : true;
    }
}
