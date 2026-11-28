package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Si68Zh {
    public static LNzHhbfh aXYSYCVY(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        return new LNzHhbfh(i10, i11, i14, i12, i13, SystemClock.elapsedRealtime() - j10, i15);
    }

    public static void eszJ2B0a(VvCWING vvCWING, int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        vvCWING.eLbhX59K(aXYSYCVY(i10, i11, j10, i12, i13, i14, i15), MsY3Fb1M.INPUT_IMAGE_CONSTRUCTION);
    }
}
