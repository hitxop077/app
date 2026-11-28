package Ac;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final int eszJ2B0a(Context context, boolean z10) {
        Resources resources = context != null ? context.getResources() : null;
        Integer numValueOf = resources != null ? Integer.valueOf(resources.getIdentifier("status_bar_height", "dimen", "android")) : null;
        int dimensionPixelSize = (numValueOf == null || numValueOf.intValue() <= 0) ? 0 : resources.getDimensionPixelSize(numValueOf.intValue());
        return z10 ? dimensionPixelSize + p497q7.Lx1jI.mTWLV(8.0f, context) : dimensionPixelSize;
    }
}
