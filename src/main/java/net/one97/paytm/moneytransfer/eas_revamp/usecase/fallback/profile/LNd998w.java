package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import Jk.lHPv.dmEsJK;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final net.one97.paytm.pluginupi.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objELbhX59K = LNd998w.this.eLbhX59K(null, null, null, this);
            return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Result.m428boximpl(objELbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public final /* synthetic */ SFMiYa njNibPNp;

        public MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof GMtmhHQ.AAnYcst) {
                this.njNibPNp.jAM6dcNA(((GMtmhHQ.AAnYcst) result).eLbhX59K(), null);
            } else {
                if (!(result instanceof GMtmhHQ.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure((Throwable) ((GMtmhHQ.MY3jR) result).eLbhX59K())));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    public final Object aXYSYCVY(String str, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        this.eszJ2B0a.aXYSYCVY(str, new MY3jR(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r9 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eLbhX59K(net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg r6, java.lang.String r7, net.one97.paytm.pluginupi.AAnYcst r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w.AAnYcst
            if (r0 == 0) goto L13
            r0 = r9
            net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w$AAnYcst r0 = (net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w$AAnYcst r0 = new net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w$AAnYcst
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2c
            goto L63
        L2c:
            r6 = move-exception
            goto L6a
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$1
            r8 = r6
            net.one97.paytm.pluginupi.AAnYcst r8 = (net.one97.paytm.pluginupi.AAnYcst) r8
            java.lang.Object r6 = r0.L$0
            net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg r6 = (net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2c
            goto L53
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2c
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L2c
            r0.label = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r9 = r5.aXYSYCVY(r7, r0)     // Catch: java.lang.Throwable -> L2c
            if (r9 != r1) goto L53
            goto L62
        L53:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L2c
            r7 = 0
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2c
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L2c
            r0.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r9 = r6.eLbhX59K(r9, r8, r0)     // Catch: java.lang.Throwable -> L2c
            if (r9 != r1) goto L63
        L62:
            return r1
        L63:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r9)     // Catch: java.lang.Throwable -> L2c
            return r6
        L6a:
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile.LNd998w.eLbhX59K(net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg, java.lang.String, net.one97.paytm.pluginupi.AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public LNd998w(net.one97.paytm.pluginupi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, dmEsJK.BzsGaatPm);
        this.eszJ2B0a = rfq3aa8;
    }
}
