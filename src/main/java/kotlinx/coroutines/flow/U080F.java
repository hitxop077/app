package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class U080F {
    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            mY3jR = kotlinx.coroutines.channels.MY3jR.SUSPEND;
        }
        return Lx1jI.eLbhX59K(hicDZW, i10, mY3jR);
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW) {
        return hicDZW instanceof RFQ3AA8 ? hicDZW : new LNd998w(hicDZW);
    }

    public static final HicDZW eszJ2B0a(HicDZW hicDZW, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && mY3jR != kotlinx.coroutines.channels.MY3jR.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        kotlinx.coroutines.channels.MY3jR mY3jR2 = mY3jR;
        if (hicDZW instanceof kotlinx.coroutines.flow.internal.NUIvmoc) {
            return kotlinx.coroutines.flow.internal.NUIvmoc.MY3jR.eszJ2B0a((kotlinx.coroutines.flow.internal.NUIvmoc) hicDZW, null, i11, mY3jR2, 1, null);
        }
        return new kotlinx.coroutines.flow.internal.HicDZW(hicDZW, null, i11, mY3jR2, 2, null);
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW) {
        return aXYSYCVY(hicDZW, -1, null, 2, null);
    }

    public static final HicDZW osx7Pl0E(HicDZW hicDZW, CoroutineContext coroutineContext) {
        zDWsfFRp(coroutineContext);
        if (Intrinsics.areEqual(coroutineContext, EmptyCoroutineContext.INSTANCE)) {
            return hicDZW;
        }
        if (hicDZW instanceof kotlinx.coroutines.flow.internal.NUIvmoc) {
            return kotlinx.coroutines.flow.internal.NUIvmoc.MY3jR.eszJ2B0a((kotlinx.coroutines.flow.internal.NUIvmoc) hicDZW, coroutineContext, 0, null, 6, null);
        }
        return new kotlinx.coroutines.flow.internal.HicDZW(hicDZW, coroutineContext, 0, null, 12, null);
    }

    public static final void zDWsfFRp(CoroutineContext coroutineContext) {
        if (coroutineContext.get(IDClkQ0.eTQUrp) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }
}
