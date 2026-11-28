package coil3.intercept;

import aa9a0.HicDZW;
import aa9a0.Lx1jI;
import aa9a0.XbU7b;
import coil3.JQAVH;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements LNd998w.MY3jR {
    public final List aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final bk1xwvoq.XbU7b ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.dUI84(this);
        }
    }

    public N1vNRFSd(XbU7b xbU7b, List list, int i10, XbU7b xbU7b2, bk1xwvoq.XbU7b xbU7b3, JQAVH jqavh, boolean z10) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = list;
        this.eLbhX59K = i10;
        this.zDWsfFRp = xbU7b2;
        this.ivfTYNl = xbU7b3;
        this.osx7Pl0E = jqavh;
        this.dUI84 = z10;
    }

    public static /* synthetic */ N1vNRFSd zDWsfFRp(N1vNRFSd n1vNRFSd, int i10, XbU7b xbU7b, bk1xwvoq.XbU7b xbU7b2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = n1vNRFSd.eLbhX59K;
        }
        if ((i11 & 2) != 0) {
            xbU7b = n1vNRFSd.getRequest();
        }
        if ((i11 & 4) != 0) {
            xbU7b2 = n1vNRFSd.aXYSYCVY();
        }
        return n1vNRFSd.eLbhX59K(i10, xbU7b, xbU7b2);
    }

    @Override // coil3.intercept.LNd998w.MY3jR
    public bk1xwvoq.XbU7b aXYSYCVY() {
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object dUI84(Continuation continuation) {
        MY3jR mY3jR;
        LNd998w lNd998w;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            LNd998w lNd998w2 = (LNd998w) this.aXYSYCVY.get(this.eLbhX59K);
            LNd998w.MY3jR mY3jRZDWsfFRp = zDWsfFRp(this, this.eLbhX59K + 1, null, null, 6, null);
            mY3jR.L$0 = lNd998w2;
            mY3jR.label = 1;
            Object objEszJ2B0a = lNd998w2.eszJ2B0a(mY3jRZDWsfFRp, mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = lNd998w2;
            obj = objEszJ2B0a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        HicDZW hicDZW = (HicDZW) obj;
        eszJ2B0a(hicDZW.getRequest(), lNd998w);
        return hicDZW;
    }

    public final N1vNRFSd eLbhX59K(int i10, XbU7b xbU7b, bk1xwvoq.XbU7b xbU7b2) {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, i10, xbU7b, xbU7b2, this.osx7Pl0E, this.dUI84);
    }

    public final void eszJ2B0a(XbU7b xbU7b, LNd998w lNd998w) {
        if (xbU7b.eLbhX59K() != this.eszJ2B0a.eLbhX59K()) {
            throw new IllegalStateException(("Interceptor '" + lNd998w + "' cannot modify the request's context.").toString());
        }
        if (xbU7b.zDWsfFRp() == Lx1jI.eszJ2B0a) {
            throw new IllegalStateException(("Interceptor '" + lNd998w + "' cannot set the request's data to null.").toString());
        }
        if (xbU7b.eImdmIyv() != this.eszJ2B0a.eImdmIyv()) {
            throw new IllegalStateException(("Interceptor '" + lNd998w + "' cannot modify the request's target.").toString());
        }
        if (xbU7b.c1pvtY() == this.eszJ2B0a.c1pvtY()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + lNd998w + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    @Override // coil3.intercept.LNd998w.MY3jR
    public XbU7b getRequest() {
        return this.zDWsfFRp;
    }

    public final JQAVH ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean osx7Pl0E() {
        return this.dUI84;
    }
}
