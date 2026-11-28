package net.one97.paytm.vipcashback.kmp.repository;

import Sp.GU39Hcg;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.aXYSYCVY(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eszJ2B0a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object aXYSYCVY(String str, Continuation continuation) {
        AAnYcst aAnYcst;
        Map mapEmptyMap;
        Sp.MY3jR mY3jROsx7Pl0E;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objEszJ2B0a = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            String str2 = Vp.MY3jR.eszJ2B0a.aXYSYCVY() + "?offer_tag=" + str + "&opted_in_required=true";
            Sp.AAnYcst aAnYcstELbhX59K = eLbhX59K();
            if (aAnYcstELbhX59K != null) {
                Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
                if (mY3jREszJ2B0a == null || (mY3jROsx7Pl0E = mY3jREszJ2B0a.osx7Pl0E()) == null || (mapEmptyMap = mY3jROsx7Pl0E.eszJ2B0a()) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map map = mapEmptyMap;
                aAnYcst2.label = 1;
                objEszJ2B0a = Sp.AAnYcst.MY3jR.eszJ2B0a(aAnYcstELbhX59K, "GET", str2, map, null, null, aAnYcst2, 16, null);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new GU39Hcg.MY3jR(0, "networkDelegate is null", null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEszJ2B0a);
        GU39Hcg gU39Hcg = (GU39Hcg) objEszJ2B0a;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        return new GU39Hcg.MY3jR(0, "networkDelegate is null", null);
    }

    public final Sp.AAnYcst eLbhX59K() {
        Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            return mY3jREszJ2B0a.rjljd6i();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eszJ2B0a(String str, Continuation continuation) {
        MY3jR mY3jR;
        Map mapEmptyMap;
        Sp.MY3jR mY3jROsx7Pl0E;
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
        MY3jR mY3jR2 = mY3jR;
        Object objEszJ2B0a = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            String str2 = Vp.MY3jR.eszJ2B0a.eszJ2B0a() + "?offer_tag=" + str + "&fetchActiveGames=true&opted_in_required=true";
            Sp.AAnYcst aAnYcstELbhX59K = eLbhX59K();
            if (aAnYcstELbhX59K != null) {
                Up.MY3jR mY3jREszJ2B0a = Up.MY3jR.qLLw0g.eszJ2B0a();
                if (mY3jREszJ2B0a == null || (mY3jROsx7Pl0E = mY3jREszJ2B0a.osx7Pl0E()) == null || (mapEmptyMap = mY3jROsx7Pl0E.eszJ2B0a()) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map map = mapEmptyMap;
                mY3jR2.label = 1;
                objEszJ2B0a = Sp.AAnYcst.MY3jR.eszJ2B0a(aAnYcstELbhX59K, "GET", str2, map, null, null, mY3jR2, 16, null);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new GU39Hcg.MY3jR(0, "networkDelegate is null", null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEszJ2B0a);
        GU39Hcg gU39Hcg = (GU39Hcg) objEszJ2B0a;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        return new GU39Hcg.MY3jR(0, "networkDelegate is null", null);
    }
}
