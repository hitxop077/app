package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Db8eU7XV {
    public static final boolean aXYSYCVY(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean eLbhX59K(int i10) {
        return i10 == 2;
    }

    public static final void eszJ2B0a(B7egvu b7egvu, int i10) {
        Continuation continuationAXYSYCVY = b7egvu.aXYSYCVY();
        boolean z10 = i10 == 4;
        if (z10 || !(continuationAXYSYCVY instanceof p257ib.HicDZW) || aXYSYCVY(i10) != aXYSYCVY(b7egvu.gmzPK)) {
            zDWsfFRp(b7egvu, continuationAXYSYCVY, z10);
            return;
        }
        p257ib.HicDZW hicDZW = (p257ib.HicDZW) continuationAXYSYCVY;
        UjGBKKw ujGBKKw = hicDZW.zYD7SXW6;
        CoroutineContext coroutineContext = hicDZW.get$context();
        if (p257ib.JQAVH.zDWsfFRp(ujGBKKw, coroutineContext)) {
            p257ib.JQAVH.eLbhX59K(ujGBKKw, coroutineContext, b7egvu);
        } else {
            ivfTYNl(b7egvu);
        }
    }

    public static final void ivfTYNl(B7egvu b7egvu) {
        PNhZ1c pNhZ1cAXYSYCVY = DuA2vx.eszJ2B0a.aXYSYCVY();
        if (pNhZ1cAXYSYCVY.nZaGFW()) {
            pNhZ1cAXYSYCVY.iQPti(b7egvu);
            return;
        }
        pNhZ1cAXYSYCVY.pIeOLUO0(true);
        try {
            zDWsfFRp(b7egvu, b7egvu.aXYSYCVY(), true);
            do {
            } while (pNhZ1cAXYSYCVY.pwNLHN6());
        } catch (Throwable th2) {
            try {
                b7egvu.dUI84(th2);
            } finally {
                pNhZ1cAXYSYCVY.cn2fu(true);
            }
        }
    }

    public static final void zDWsfFRp(B7egvu b7egvu, Continuation continuation, boolean z10) {
        Object objZDWsfFRp;
        Object objOZ7qYn = b7egvu.oZ7qYn();
        Throwable thELbhX59K = b7egvu.eLbhX59K(objOZ7qYn);
        if (thELbhX59K != null) {
            Result.Companion companion = Result.INSTANCE;
            objZDWsfFRp = ResultKt.createFailure(thELbhX59K);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objZDWsfFRp = b7egvu.zDWsfFRp(objOZ7qYn);
        }
        Object objM429constructorimpl = Result.m429constructorimpl(objZDWsfFRp);
        if (!z10) {
            continuation.resumeWith(objM429constructorimpl);
            return;
        }
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        p257ib.HicDZW hicDZW = (p257ib.HicDZW) continuation;
        Continuation continuation2 = hicDZW.xINpNt2d;
        Object obj = hicDZW.vskcqLTQ;
        CoroutineContext coroutineContext = continuation2.get$context();
        Object objRjljd6i = p257ib.UvR31Td.rjljd6i(coroutineContext, obj);
        S9Hj6Bxi s9Hj6BxiUTIfLNK0 = objRjljd6i != p257ib.UvR31Td.eszJ2B0a ? RNKsLmd.uTIfLNK0(continuation2, coroutineContext, objRjljd6i) : null;
        try {
            hicDZW.xINpNt2d.resumeWith(objM429constructorimpl);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (s9Hj6BxiUTIfLNK0 == null || s9Hj6BxiUTIfLNK0.bYzRfh()) {
                p257ib.UvR31Td.osx7Pl0E(coroutineContext, objRjljd6i);
            }
        }
    }
}
