package p677w7;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.YcaGN;
import androidx.compose.ui.graphics.painter.MY3jR;
import androidx.compose.ui.graphics.painter.RFQ3AA8;
import fu36n3.VVpVRy;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class LNd998w {
    public static final Lazy eszJ2B0a = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: w7.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.aXYSYCVY();
        }
    });

    public static final Handler aXYSYCVY() {
        return new Handler(Looper.getMainLooper());
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w dUI84(Drawable drawable, SFMiYa sFMiYa, int i10) {
        Object aAnYcst;
        sFMiYa.rJCQt16(1363112148);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1363112148, i10, -1, "com.paytm.utility.imagelib.compose.drawable.rememberDrawablePainter (DrawablePainter.kt:136)");
        }
        sFMiYa.rJCQt16(2086793518);
        boolean zMTWLV = sFMiYa.mTWLV(drawable);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            if (drawable == null) {
                objSgXstV = N1vNRFSd.vskcqLTQ;
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                objSgXstV = new MY3jR(YcaGN.eLbhX59K(bitmap), 0L, 0L, 6, null);
            } else {
                if (drawable instanceof ColorDrawable) {
                    aAnYcst = new RFQ3AA8(IvVqPzQ.aXYSYCVY(((ColorDrawable) drawable).getColor()), null);
                } else {
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    aAnYcst = new AAnYcst(drawableMutate);
                }
                objSgXstV = aAnYcst;
            }
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.ui.graphics.painter.LNd998w lNd998w = (androidx.compose.ui.graphics.painter.LNd998w) objSgXstV;
        sFMiYa.uYRSwDm();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998w;
    }

    public static final long ivfTYNl(Drawable drawable) {
        return (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? VVpVRy.aXYSYCVY.eszJ2B0a() : fu36n3.SFMiYa.eszJ2B0a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    public static final Handler osx7Pl0E() {
        return (Handler) eszJ2B0a.getValue();
    }
}
