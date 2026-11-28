package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RNKsLmd {
    public static final p257ib.EY5bX eszJ2B0a = new p257ib.EY5bX("NO_VALUE");

    public static /* synthetic */ AliKj1I aXYSYCVY(int i10, int i11, kotlinx.coroutines.channels.MY3jR mY3jR, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            mY3jR = kotlinx.coroutines.channels.MY3jR.SUSPEND;
        }
        return eszJ2B0a(i10, i11, mY3jR);
    }

    public static final void dUI84(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }

    public static final AliKj1I eszJ2B0a(int i10, int i11, kotlinx.coroutines.channels.MY3jR mY3jR) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i11).toString());
        }
        if (i10 > 0 || i11 > 0 || mY3jR == kotlinx.coroutines.channels.MY3jR.SUSPEND) {
            int i12 = i11 + i10;
            if (i12 < 0) {
                i12 = IntCompanionObject.MAX_VALUE;
            }
            return new AfGFIA(i10, i12, mY3jR);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + mY3jR).toString());
    }

    public static final HicDZW ivfTYNl(Qq2TyU2J qq2TyU2J, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return ((i10 == 0 || i10 == -3) && mY3jR == kotlinx.coroutines.channels.MY3jR.SUSPEND) ? qq2TyU2J : new kotlinx.coroutines.flow.internal.HicDZW(qq2TyU2J, coroutineContext, i10, mY3jR);
    }

    public static final Object osx7Pl0E(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }
}
