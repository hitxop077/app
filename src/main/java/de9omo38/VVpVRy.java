package de9omo38;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements Lx1jI {
    public static final VVpVRy aXYSYCVY = new VVpVRy();

    @Override // de9omo38.Lx1jI
    public float eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density;
    }
}
