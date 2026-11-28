package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements androidx.work.I1KGSb0S {
    public final Handler eszJ2B0a = p4g65ppv.HicDZW.eszJ2B0a(Looper.getMainLooper());

    @Override // androidx.work.I1KGSb0S
    public void aXYSYCVY(long j10, Runnable runnable) {
        this.eszJ2B0a.postDelayed(runnable, j10);
    }

    @Override // androidx.work.I1KGSb0S
    public void eszJ2B0a(Runnable runnable) {
        this.eszJ2B0a.removeCallbacks(runnable);
    }
}
