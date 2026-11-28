package Yc;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static final int aXYSYCVY = 0;
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static /* synthetic */ long dUI84(XbU7b xbU7b, Context context, int i10, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "";
        }
        return xbU7b.osx7Pl0E(context, i10, str);
    }

    public final int aXYSYCVY(Context context, int i10, String str) {
        if (context == null || str == null) {
            return 0;
        }
        return N1vNRFSd.eszJ2B0a.ivfTYNl(context, i10, str);
    }

    public final int eLbhX59K(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        return N1vNRFSd.eszJ2B0a.osx7Pl0E(view, i10);
    }

    public final int eszJ2B0a(Context context, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValueAXYSYCVY = N1vNRFSd.eszJ2B0a.aXYSYCVY(context, i10);
        return typedValueAXYSYCVY != null ? typedValueAXYSYCVY.data : i11;
    }

    public final long ivfTYNl(int i10, String str, SFMiYa sFMiYa, int i11, int i12) {
        sFMiYa.rJCQt16(-1644534137);
        if ((i12 & 2) != 0) {
            str = "";
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1644534137, i11, -1, "net.one97.paytm.design.utils.PaytmColors.getColorByAttr (PaytmColors.kt:132)");
        }
        long jAXYSYCVY = IvVqPzQ.aXYSYCVY(aXYSYCVY((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10, str));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jAXYSYCVY;
    }

    public final int oZ7qYn(int i10, int i11) {
        return xg1i86h.LNd998w.qLLw0g(i11, i10);
    }

    public final long osx7Pl0E(Context context, int i10, String errorMessageComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMessageComponent, "errorMessageComponent");
        int iAXYSYCVY = aXYSYCVY(context, i10, errorMessageComponent);
        return IvVqPzQ.eLbhX59K(Color.red(iAXYSYCVY), Color.green(iAXYSYCVY), Color.blue(iAXYSYCVY), Color.alpha(iAXYSYCVY));
    }

    public final int rjljd6i(int i10, int i11, float f10) {
        return oZ7qYn(i10, xg1i86h.LNd998w.mTWLV(i11, MathKt.roundToInt(Color.alpha(i11) * f10)));
    }

    public final int zDWsfFRp(View view, int i10, int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return eszJ2B0a(context, i10, i11);
    }
}
