package p257ib;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DuA2vx;
import kotlinx.coroutines.GMtmhHQ;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.PNhZ1c;
import kotlinx.coroutines.RNKsLmd;
import kotlinx.coroutines.S9Hj6Bxi;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class JQAVH {
    public static final EY5bX eszJ2B0a = new EY5bX("UNDEFINED");
    public static final EY5bX aXYSYCVY = new EY5bX("REUSABLE_CLAIMED");

    public static final void aXYSYCVY(Continuation continuation, Object obj) {
        if (!(continuation instanceof HicDZW)) {
            continuation.resumeWith(obj);
            return;
        }
        HicDZW hicDZW = (HicDZW) continuation;
        Object objAXYSYCVY = GMtmhHQ.aXYSYCVY(obj);
        if (zDWsfFRp(hicDZW.zYD7SXW6, hicDZW.getContext())) {
            hicDZW.fdmP9GD = objAXYSYCVY;
            hicDZW.gmzPK = 1;
            eLbhX59K(hicDZW.zYD7SXW6, hicDZW.getContext(), hicDZW);
            return;
        }
        PNhZ1c pNhZ1cAXYSYCVY = DuA2vx.eszJ2B0a.aXYSYCVY();
        if (pNhZ1cAXYSYCVY.nZaGFW()) {
            hicDZW.fdmP9GD = objAXYSYCVY;
            hicDZW.gmzPK = 1;
            pNhZ1cAXYSYCVY.iQPti(hicDZW);
            return;
        }
        pNhZ1cAXYSYCVY.pIeOLUO0(true);
        try {
            IDClkQ0 iDClkQ0 = (IDClkQ0) hicDZW.getContext().get(IDClkQ0.eTQUrp);
            if (iDClkQ0 == null || iDClkQ0.isActive()) {
                Continuation continuation2 = hicDZW.xINpNt2d;
                Object obj2 = hicDZW.vskcqLTQ;
                CoroutineContext context = continuation2.getContext();
                Object objRjljd6i = UvR31Td.rjljd6i(context, obj2);
                S9Hj6Bxi s9Hj6BxiUTIfLNK0 = objRjljd6i != UvR31Td.eszJ2B0a ? RNKsLmd.uTIfLNK0(continuation2, context, objRjljd6i) : null;
                try {
                    hicDZW.xINpNt2d.resumeWith(obj);
                    Unit unit = Unit.INSTANCE;
                    if (s9Hj6BxiUTIfLNK0 == null || s9Hj6BxiUTIfLNK0.bYzRfh()) {
                        UvR31Td.osx7Pl0E(context, objRjljd6i);
                    }
                } catch (Throwable th2) {
                    if (s9Hj6BxiUTIfLNK0 == null || s9Hj6BxiUTIfLNK0.bYzRfh()) {
                        UvR31Td.osx7Pl0E(context, objRjljd6i);
                    }
                    throw th2;
                }
            } else {
                CancellationException cancellationExceptionETQUrp = iDClkQ0.eTQUrp();
                hicDZW.eszJ2B0a(objAXYSYCVY, cancellationExceptionETQUrp);
                Result.Companion companion = Result.INSTANCE;
                hicDZW.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(cancellationExceptionETQUrp)));
            }
            while (pNhZ1cAXYSYCVY.pwNLHN6()) {
            }
        } catch (Throwable th3) {
            try {
                hicDZW.dUI84(th3);
            } finally {
                pNhZ1cAXYSYCVY.cn2fu(true);
            }
        }
    }

    public static final void eLbhX59K(UjGBKKw ujGBKKw, CoroutineContext coroutineContext, Runnable runnable) {
        try {
            ujGBKKw.jAM6dcNA(coroutineContext, runnable);
        } catch (Throwable th2) {
            throw new ZnYtB8l(th2, ujGBKKw, coroutineContext);
        }
    }

    public static final boolean ivfTYNl(HicDZW hicDZW) {
        Unit unit = Unit.INSTANCE;
        PNhZ1c pNhZ1cAXYSYCVY = DuA2vx.eszJ2B0a.aXYSYCVY();
        if (pNhZ1cAXYSYCVY.r5PETn()) {
            return false;
        }
        if (pNhZ1cAXYSYCVY.nZaGFW()) {
            hicDZW.fdmP9GD = unit;
            hicDZW.gmzPK = 1;
            pNhZ1cAXYSYCVY.iQPti(hicDZW);
            return true;
        }
        pNhZ1cAXYSYCVY.pIeOLUO0(true);
        try {
            hicDZW.run();
            do {
            } while (pNhZ1cAXYSYCVY.pwNLHN6());
        } catch (Throwable th2) {
            try {
                hicDZW.dUI84(th2);
            } finally {
                pNhZ1cAXYSYCVY.cn2fu(true);
            }
        }
        return false;
    }

    public static final boolean zDWsfFRp(UjGBKKw ujGBKKw, CoroutineContext coroutineContext) throws ZnYtB8l {
        try {
            return ujGBKKw.n84TFkA9(coroutineContext);
        } catch (Throwable th2) {
            throw new ZnYtB8l(th2, ujGBKKw, coroutineContext);
        }
    }
}
