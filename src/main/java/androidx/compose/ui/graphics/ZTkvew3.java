package androidx.compose.ui.graphics;

import android.graphics.DashPathEffect;
import android.graphics.PathEffect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZTkvew3 {
    public static final PathEffect aXYSYCVY(C0PPI c0ppi) {
        Intrinsics.checkNotNull(c0ppi, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((ECK8f) c0ppi).eszJ2B0a();
    }

    public static final C0PPI eszJ2B0a(float[] fArr, float f10) {
        return new ECK8f(new DashPathEffect(fArr, f10));
    }
}
