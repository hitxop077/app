package coil3.compose;

import android.content.Context;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public static /* synthetic */ androidx.compose.ui.graphics.painter.LNd998w aXYSYCVY(coil3.SFMiYa sFMiYa, Context context, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();
        }
        return eszJ2B0a(sFMiYa, context, i10);
    }

    public static final Canvas eLbhX59K(Wg91SLQ wg91SLQ) {
        return Qq2TyU2J.zDWsfFRp(wg91SLQ);
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a(coil3.SFMiYa sFMiYa, Context context, int i10) {
        if (sFMiYa instanceof coil3.MY3jR) {
            return androidx.compose.ui.graphics.painter.AAnYcst.aXYSYCVY(YcaGN.eLbhX59K(((coil3.MY3jR) sFMiYa).zDWsfFRp()), 0L, 0L, i10, 6, null);
        }
        return sFMiYa instanceof coil3.HicDZW ? new dy3of.AAnYcst(coil3.JmXmcSi.eszJ2B0a(sFMiYa, context.getResources()).mutate()) : new Bv3FS(sFMiYa);
    }
}
