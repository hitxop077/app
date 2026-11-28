package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.text.AL02fFI;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.VX4rr;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.RNKsLmd;
import androidx.compose.ui.text.font.ZKBAd;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final SpannableString aXYSYCVY(androidx.compose.ui.text.LNd998w lNd998w, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, Jg4Z0Io9 jg4Z0Io9) {
        SpannableString spannableString = new SpannableString(lNd998w.qLLw0g());
        List listOZ7qYn = lNd998w.oZ7qYn();
        if (listOZ7qYn != null) {
            int size = listOZ7qYn.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listOZ7qYn.get(i10);
                eszJ2B0a(spannableString, EY5bX.aXYSYCVY((EY5bX) rfq3aa8.eszJ2B0a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), rfq3aa8.aXYSYCVY(), rfq3aa8.eLbhX59K(), lNd998w2, aAnYcst);
            }
        }
        List listQ1ORKN = lNd998w.q1ORKN(0, lNd998w.length());
        int size2 = listQ1ORKN.size();
        for (int i11 = 0; i11 < size2; i11++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa9 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listQ1ORKN.get(i11);
            spannableString.setSpan(androidx.compose.ui.text.platform.extensions.N1vNRFSd.eszJ2B0a((AL02fFI) rfq3aa9.eszJ2B0a()), rfq3aa9.aXYSYCVY(), rfq3aa9.eLbhX59K(), 33);
        }
        List listUTIfLNK0 = lNd998w.uTIfLNK0(0, lNd998w.length());
        int size3 = listUTIfLNK0.size();
        for (int i12 = 0; i12 < size3; i12++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa10 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listUTIfLNK0.get(i12);
            spannableString.setSpan(jg4Z0Io9.eLbhX59K((VX4rr) rfq3aa10.eszJ2B0a()), rfq3aa10.aXYSYCVY(), rfq3aa10.eLbhX59K(), 33);
        }
        List listZDWsfFRp = lNd998w.zDWsfFRp(0, lNd998w.length());
        int size4 = listZDWsfFRp.size();
        for (int i13 = 0; i13 < size4; i13++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa11 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) listZDWsfFRp.get(i13);
            if (rfq3aa11.osx7Pl0E() != rfq3aa11.zDWsfFRp()) {
                androidx.compose.ui.text.Bv3FS bv3FS = (androidx.compose.ui.text.Bv3FS) rfq3aa11.ivfTYNl();
                if ((bv3FS instanceof androidx.compose.ui.text.Bv3FS.AAnYcst) && bv3FS.eszJ2B0a() == null) {
                    spannableString.setSpan(jg4Z0Io9.aXYSYCVY(eLbhX59K(rfq3aa11)), rfq3aa11.osx7Pl0E(), rfq3aa11.zDWsfFRp(), 33);
                } else {
                    spannableString.setSpan(jg4Z0Io9.eszJ2B0a(rfq3aa11), rfq3aa11.osx7Pl0E(), rfq3aa11.zDWsfFRp(), 33);
                }
            }
        }
        return spannableString;
    }

    public static final androidx.compose.ui.text.LNd998w.RFQ3AA8 eLbhX59K(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8) {
        Object objIvfTYNl = rfq3aa8.ivfTYNl();
        Intrinsics.checkNotNull(objIvfTYNl, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new androidx.compose.ui.text.LNd998w.RFQ3AA8((androidx.compose.ui.text.Bv3FS.AAnYcst) objIvfTYNl, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp());
    }

    public static final void eszJ2B0a(SpannableString spannableString, EY5bX eY5bX, int i10, int i11, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst) {
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.qLLw0g(spannableString, eY5bX.dUI84(), i10, i11);
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.yxejkub(spannableString, eY5bX.qLLw0g(), lNd998w, i10, i11);
        if (eY5bX.uYRSwDm() != null || eY5bX.q1ORKN() != null) {
            ZKBAd zKBAdUYRSwDm = eY5bX.uYRSwDm();
            if (zKBAdUYRSwDm == null) {
                zKBAdUYRSwDm = ZKBAd.vo5p9AUA.dUI84();
            }
            IMpOqqn iMpOqqnQ1ORKN = eY5bX.q1ORKN();
            spannableString.setSpan(new StyleSpan(androidx.compose.ui.text.font.XbU7b.eLbhX59K(zKBAdUYRSwDm, iMpOqqnQ1ORKN != null ? iMpOqqnQ1ORKN.rjljd6i() : IMpOqqn.aXYSYCVY.aXYSYCVY())), i10, i11, 33);
        }
        if (eY5bX.rjljd6i() != null) {
            if (eY5bX.rjljd6i() instanceof RNKsLmd) {
                spannableString.setSpan(new TypefaceSpan(((RNKsLmd) eY5bX.rjljd6i()).yxejkub()), i10, i11, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkRjljd6i = eY5bX.rjljd6i();
                PGzD6265 pGzD6265UTIfLNK0 = eY5bX.uTIfLNK0();
                Object value = androidx.compose.ui.text.font.VI3TfJlk.AAnYcst.aXYSYCVY(aAnYcst, vI3TfJlkRjljd6i, null, 0, pGzD6265UTIfLNK0 != null ? pGzD6265UTIfLNK0.uTIfLNK0() : PGzD6265.aXYSYCVY.eszJ2B0a(), 6, null).getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(Lx1jI.eszJ2B0a.eszJ2B0a((Typeface) value), i10, i11, 33);
            }
        }
        if (eY5bX.rtsRj() != null) {
            androidx.compose.ui.text.style.Lx1jI lx1jIRtsRj = eY5bX.rtsRj();
            androidx.compose.ui.text.style.Lx1jI.MY3jR mY3jR = androidx.compose.ui.text.style.Lx1jI.aXYSYCVY;
            if (lx1jIRtsRj.zDWsfFRp(mY3jR.zDWsfFRp())) {
                spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
            }
            if (eY5bX.rtsRj().zDWsfFRp(mY3jR.aXYSYCVY())) {
                spannableString.setSpan(new StrikethroughSpan(), i10, i11, 33);
            }
        }
        if (eY5bX.n84TFkA9() != null) {
            spannableString.setSpan(new ScaleXSpan(eY5bX.n84TFkA9().aXYSYCVY()), i10, i11, 33);
        }
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.rtsRj(spannableString, eY5bX.mTWLV(), i10, i11);
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.oZ7qYn(spannableString, eY5bX.zDWsfFRp(), i10, i11);
    }
}
