package coil3.intercept;

import aa9a0.GU39Hcg;
import android.graphics.Bitmap;
import coil3.JmXmcSi;
import coil3.SFMiYa;
import coil3.util.O5Z56VT6;
import coil3.util.W7Cnq5;
import coil3.util.ZKBAd;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final Bitmap eszJ2B0a(SFMiYa sFMiYa, aa9a0.SFMiYa sFMiYa2, List list, O5Z56VT6 o5z56vt6) {
        if (sFMiYa instanceof coil3.MY3jR) {
            Bitmap bitmapZDWsfFRp = ((coil3.MY3jR) sFMiYa).zDWsfFRp();
            Bitmap.Config configELbhX59K = coil3.util.AAnYcst.eLbhX59K(bitmapZDWsfFRp);
            if (ArraysKt.contains(ZKBAd.ivfTYNl(), configELbhX59K)) {
                return bitmapZDWsfFRp;
            }
            if (o5z56vt6 != null) {
                O5Z56VT6.MY3jR mY3jR = O5Z56VT6.MY3jR.Info;
                if (o5z56vt6.eszJ2B0a().compareTo(mY3jR) <= 0) {
                    o5z56vt6.aXYSYCVY("EngineInterceptor", mY3jR, "Converting bitmap with config " + configELbhX59K + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (o5z56vt6 != null) {
            O5Z56VT6.MY3jR mY3jR2 = O5Z56VT6.MY3jR.Info;
            if (o5z56vt6.eszJ2B0a().compareTo(mY3jR2) <= 0) {
                o5z56vt6.aXYSYCVY("EngineInterceptor", mY3jR2, "Converting image of type " + Reflection.getOrCreateKotlinClass(sFMiYa.getClass()).getQualifiedName() + " to apply transformations: " + list + '.', null);
            }
        }
        return W7Cnq5.eszJ2B0a.eszJ2B0a(JmXmcSi.eszJ2B0a(sFMiYa, sFMiYa2.eLbhX59K().getResources()), GU39Hcg.dUI84(sFMiYa2), sFMiYa2.qLLw0g(), sFMiYa2.zPJpxWz(), sFMiYa2.rjljd6i() == bk1xwvoq.RFQ3AA8.INEXACT);
    }
}
