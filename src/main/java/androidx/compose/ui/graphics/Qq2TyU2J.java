package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {
    public static final Canvas eszJ2B0a = new Canvas();

    public static final Wg91SLQ aXYSYCVY(Canvas canvas) {
        EY5bX eY5bX = new EY5bX();
        eY5bX.jdF33N(canvas);
        return eY5bX;
    }

    public static final Wg91SLQ eszJ2B0a(ZwLPSrZ zwLPSrZ) {
        EY5bX eY5bX = new EY5bX();
        eY5bX.jdF33N(new Canvas(YcaGN.aXYSYCVY(zwLPSrZ)));
        return eY5bX;
    }

    public static final Canvas zDWsfFRp(Wg91SLQ wg91SLQ) {
        Intrinsics.checkNotNull(wg91SLQ, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((EY5bX) wg91SLQ).wtGiK9b();
    }
}
