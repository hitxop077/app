package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class I1KGSb0S extends kotlinx.coroutines.flow.internal.LNd998w {
    public Continuation aXYSYCVY;
    public long eszJ2B0a = -1;

    @Override // kotlinx.coroutines.flow.internal.LNd998w
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(AfGFIA afGFIA) {
        if (this.eszJ2B0a >= 0) {
            return false;
        }
        this.eszJ2B0a = afGFIA.jNLC3lHE();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.LNd998w
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Continuation[] aXYSYCVY(AfGFIA afGFIA) {
        long j10 = this.eszJ2B0a;
        this.eszJ2B0a = -1L;
        this.aXYSYCVY = null;
        return afGFIA.bzHsCEa(j10);
    }
}
