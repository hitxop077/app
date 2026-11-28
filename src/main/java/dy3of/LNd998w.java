package dy3of;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import fu36n3.SFMiYa;
import fu36n3.VVpVRy;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final Lazy eszJ2B0a = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: dy3of.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.aXYSYCVY();
        }
    });

    public static final Handler aXYSYCVY() {
        return new Handler(Looper.getMainLooper());
    }

    public static final long ivfTYNl(Drawable drawable) {
        return (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? VVpVRy.aXYSYCVY.eszJ2B0a() : SFMiYa.eszJ2B0a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    public static final Handler osx7Pl0E() {
        return (Handler) eszJ2B0a.getValue();
    }
}
