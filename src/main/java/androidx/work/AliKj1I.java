package androidx.work;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements PGzD6265 {
    public final androidx.lifecycle.ZKBAd eLbhX59K;
    public final kh5243.N1vNRFSd zDWsfFRp;

    public AliKj1I(androidx.lifecycle.ZKBAd state, kh5243.N1vNRFSd future) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(future, "future");
        this.eLbhX59K = state;
        this.zDWsfFRp = future;
    }

    @Override // androidx.work.PGzD6265
    public kh5243.N1vNRFSd getResult() {
        return this.zDWsfFRp;
    }

    @Override // androidx.work.PGzD6265
    public androidx.lifecycle.ZKBAd getState() {
        return this.eLbhX59K;
    }
}
