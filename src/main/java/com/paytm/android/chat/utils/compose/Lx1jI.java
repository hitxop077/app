package com.paytm.android.chat.utils.compose;

import androidx.compose.animation.core.QChIE25g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Lx1jI {
    public static /* synthetic */ p067c3.MY3jR aXYSYCVY(p067c3.MY3jR.C0780MY3jR c0780MY3jR, long j10, QChIE25g qChIE25g, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            qChIE25g = p067c3.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        }
        if ((i10 & 4) != 0) {
            f10 = 0.6f;
        }
        return eszJ2B0a(c0780MY3jR, j10, qChIE25g, f10);
    }

    public static final p067c3.MY3jR eszJ2B0a(p067c3.MY3jR.C0780MY3jR shimmer, long j10, QChIE25g animationSpec, float f10) {
        Intrinsics.checkNotNullParameter(shimmer, "$this$shimmer");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        return new JQAVH(j10, animationSpec, f10, null);
    }
}
