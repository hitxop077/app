package p502qd;

import android.content.Context;
import android.content.res.Resources;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final int aXYSYCVY(Context context) {
        Resources resources = context != null ? context.getResources() : null;
        Integer numValueOf = resources != null ? Integer.valueOf(resources.getIdentifier("status_bar_height", "dimen", "android")) : null;
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(numValueOf.intValue());
    }

    public final int eszJ2B0a(Context context, boolean z10) {
        int iAXYSYCVY = aXYSYCVY(context);
        return z10 ? iAXYSYCVY + Lx1jI.mTWLV(12.0f, context) : iAXYSYCVY;
    }
}
