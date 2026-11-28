package f5kfo1;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public final boolean aXYSYCVY(BoringLayout boringLayout) {
        if (Build.VERSION.SDK_INT >= 33) {
            return JQAVH.eLbhX59K(boringLayout);
        }
        return false;
    }

    public final BoringLayout.Metrics eLbhX59K(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return Build.VERSION.SDK_INT >= 33 ? JQAVH.aXYSYCVY(charSequence, textPaint, textDirectionHeuristic) : Bv3FS.aXYSYCVY(charSequence, textPaint, textDirectionHeuristic);
    }

    public final BoringLayout eszJ2B0a(CharSequence charSequence, TextPaint textPaint, int i10, BoringLayout.Metrics metrics, Layout.Alignment alignment, boolean z10, boolean z11, TextUtils.TruncateAt truncateAt, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException("negative width");
        }
        if (i11 >= 0) {
            return Build.VERSION.SDK_INT >= 33 ? JQAVH.eszJ2B0a(charSequence, textPaint, i10, alignment, 1.0f, 0.0f, metrics, z10, z11, truncateAt, i11) : Bv3FS.eszJ2B0a(charSequence, textPaint, i10, alignment, 1.0f, 0.0f, metrics, z10, truncateAt, i11);
        }
        throw new IllegalArgumentException("negative ellipsized width");
    }
}
