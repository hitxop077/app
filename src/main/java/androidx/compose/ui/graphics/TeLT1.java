package androidx.compose.ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TeLT1 {
    public static final Rect aXYSYCVY(fxz8mb.VI3TfJlk vI3TfJlk) {
        return new Rect(vI3TfJlk.osx7Pl0E(), vI3TfJlk.rjljd6i(), vI3TfJlk.dUI84(), vI3TfJlk.zDWsfFRp());
    }

    public static final RectF eLbhX59K(fu36n3.HicDZW hicDZW) {
        return new RectF(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl());
    }

    public static final Rect eszJ2B0a(fu36n3.HicDZW hicDZW) {
        return new Rect((int) hicDZW.rjljd6i(), (int) hicDZW.q1ORKN(), (int) hicDZW.zPJpxWz(), (int) hicDZW.ivfTYNl());
    }

    public static final fu36n3.HicDZW ivfTYNl(Rect rect) {
        return new fu36n3.HicDZW(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final fu36n3.HicDZW osx7Pl0E(RectF rectF) {
        return new fu36n3.HicDZW(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final fxz8mb.VI3TfJlk zDWsfFRp(Rect rect) {
        return new fxz8mb.VI3TfJlk(rect.left, rect.top, rect.right, rect.bottom);
    }
}
