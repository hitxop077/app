package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final net.one97.paytm.pluginupi.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1668MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1668MY3jR(Continuation<? super C1668MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objEszJ2B0a = MY3jR.this.eszJ2B0a(null, null, null, this);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Result.m428boximpl(objEszJ2B0a);
        }
    }

    public MY3jR(net.one97.paytm.pluginupi.RFQ3AA8 sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        this.eszJ2B0a = sdk;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(GU39Hcg gU39Hcg, String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) {
        C1668MY3jR c1668MY3jR;
        if (continuation instanceof C1668MY3jR) {
            c1668MY3jR = (C1668MY3jR) continuation;
            int i10 = c1668MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1668MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1668MY3jR = new C1668MY3jR(continuation);
            }
        } else {
            c1668MY3jR = new C1668MY3jR(continuation);
        }
        Object objOsx7Pl0E = c1668MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1668MY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objOsx7Pl0E);
                c1668MY3jR.label = 1;
                objOsx7Pl0E = gU39Hcg.osx7Pl0E(str, aAnYcst, c1668MY3jR);
                if (objOsx7Pl0E == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOsx7Pl0E);
            }
            return Result.m429constructorimpl((List) objOsx7Pl0E);
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }
}
