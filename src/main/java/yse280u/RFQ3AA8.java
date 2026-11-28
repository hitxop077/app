package yse280u;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.YcaGN;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final ZwLPSrZ eszJ2B0a(ZwLPSrZ.MY3jR mY3jR, Resources resources, int i10) {
        Drawable drawable = resources.getDrawable(i10, null);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return YcaGN.eLbhX59K(((BitmapDrawable) drawable).getBitmap());
    }
}
