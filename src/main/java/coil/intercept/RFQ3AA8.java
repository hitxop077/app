package coil.intercept;

import azd8af.HicDZW;
import azd8af.W7Cnq5;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import l2hxr7s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements AAnYcst.MY3jR {
    public final List aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final W7Cnq5 eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public final coil.RFQ3AA8 osx7Pl0E;
    public final W7Cnq5 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.dUI84(null, this);
        }
    }

    public RFQ3AA8(W7Cnq5 w7Cnq5, List list, int i10, W7Cnq5 w7Cnq6, GU39Hcg gU39Hcg, coil.RFQ3AA8 rfq3aa8, boolean z10) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = list;
        this.eLbhX59K = i10;
        this.zDWsfFRp = w7Cnq6;
        this.ivfTYNl = gU39Hcg;
        this.osx7Pl0E = rfq3aa8;
        this.dUI84 = z10;
    }

    public static /* synthetic */ RFQ3AA8 zDWsfFRp(RFQ3AA8 rfq3aa8, int i10, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = rfq3aa8.eLbhX59K;
        }
        if ((i11 & 2) != 0) {
            w7Cnq5 = rfq3aa8.getRequest();
        }
        if ((i11 & 4) != 0) {
            gU39Hcg = rfq3aa8.aXYSYCVY();
        }
        return rfq3aa8.eLbhX59K(i10, w7Cnq5, gU39Hcg);
    }

    @Override // coil.intercept.AAnYcst.MY3jR
    public GU39Hcg aXYSYCVY() {
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object dUI84(W7Cnq5 w7Cnq5, Continuation continuation) {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        RFQ3AA8 rfq3aa8;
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
            int i12 = this.eLbhX59K;
            if (i12 > 0) {
                eszJ2B0a(w7Cnq5, (AAnYcst) this.aXYSYCVY.get(i12 - 1));
            }
            AAnYcst aAnYcst2 = (AAnYcst) this.aXYSYCVY.get(this.eLbhX59K);
            RFQ3AA8 rfq3aa8ZDWsfFRp = zDWsfFRp(this, this.eLbhX59K + 1, w7Cnq5, null, 4, null);
            mY3jR.L$0 = this;
            mY3jR.L$1 = aAnYcst2;
            mY3jR.label = 1;
            Object objEszJ2B0a = aAnYcst2.eszJ2B0a(rfq3aa8ZDWsfFRp, mY3jR);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objEszJ2B0a;
            aAnYcst = aAnYcst2;
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR.L$1;
            rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        azd8af.GU39Hcg gU39Hcg = (azd8af.GU39Hcg) obj;
        rfq3aa8.eszJ2B0a(gU39Hcg.aXYSYCVY(), aAnYcst);
        return gU39Hcg;
    }

    public final RFQ3AA8 eLbhX59K(int i10, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
        return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, i10, w7Cnq5, gU39Hcg, this.osx7Pl0E, this.dUI84);
    }

    public final void eszJ2B0a(W7Cnq5 w7Cnq5, AAnYcst aAnYcst) {
        if (w7Cnq5.q1ORKN() != this.eszJ2B0a.q1ORKN()) {
            throw new IllegalStateException(("Interceptor '" + aAnYcst + "' cannot modify the request's context.").toString());
        }
        if (w7Cnq5.uTIfLNK0() == HicDZW.eszJ2B0a) {
            throw new IllegalStateException(("Interceptor '" + aAnYcst + "' cannot set the request's data to null.").toString());
        }
        if (w7Cnq5.sgXstV() != this.eszJ2B0a.sgXstV()) {
            throw new IllegalStateException(("Interceptor '" + aAnYcst + "' cannot modify the request's target.").toString());
        }
        if (w7Cnq5.mK94T() != this.eszJ2B0a.mK94T()) {
            throw new IllegalStateException(("Interceptor '" + aAnYcst + "' cannot modify the request's lifecycle.").toString());
        }
        if (w7Cnq5.f4bPf() == this.eszJ2B0a.f4bPf()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + aAnYcst + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    @Override // coil.intercept.AAnYcst.MY3jR
    public W7Cnq5 getRequest() {
        return this.zDWsfFRp;
    }

    public final coil.RFQ3AA8 ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean osx7Pl0E() {
        return this.dUI84;
    }
}
