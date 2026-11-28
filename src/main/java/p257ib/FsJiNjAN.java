package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Xad7syi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FsJiNjAN {
    public final Object[] aXYSYCVY;
    public final Xad7syi[] eLbhX59K;
    public final CoroutineContext eszJ2B0a;
    public int zDWsfFRp;

    public FsJiNjAN(CoroutineContext coroutineContext, int i10) {
        this.eszJ2B0a = coroutineContext;
        this.aXYSYCVY = new Object[i10];
        this.eLbhX59K = new Xad7syi[i10];
    }

    public final void aXYSYCVY(CoroutineContext coroutineContext) {
        int length = this.eLbhX59K.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            Xad7syi xad7syi = this.eLbhX59K[length];
            Intrinsics.checkNotNull(xad7syi);
            xad7syi.uTIfLNK0(coroutineContext, this.aXYSYCVY[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    public final void eszJ2B0a(Xad7syi xad7syi, Object obj) {
        Object[] objArr = this.aXYSYCVY;
        int i10 = this.zDWsfFRp;
        objArr[i10] = obj;
        Xad7syi[] xad7syiArr = this.eLbhX59K;
        this.zDWsfFRp = i10 + 1;
        Intrinsics.checkNotNull(xad7syi, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        xad7syiArr[i10] = xad7syi;
    }
}
