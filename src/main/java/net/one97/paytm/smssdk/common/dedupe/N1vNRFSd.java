package net.one97.paytm.smssdk.common.dedupe;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p207gn.SmsDedupeItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static AAnYcst eLbhX59K;
    public static String ivfTYNl;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final String aXYSYCVY = N1vNRFSd.class.getName();
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.dedupe.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.rjljd6i();
        }
    });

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
            return N1vNRFSd.this.osx7Pl0E(null, this);
        }
    }

    public static final net.one97.paytm.smssdk.common.dedupe.repository.MY3jR rjljd6i() {
        return new net.one97.paytm.smssdk.common.dedupe.repository.MY3jR();
    }

    public static /* synthetic */ Object zDWsfFRp(N1vNRFSd n1vNRFSd, Context context, Long l10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        return n1vNRFSd.eLbhX59K(context, l10, continuation);
    }

    public final Object aXYSYCVY(Context context, SmsDedupeItem smsDedupeItem, Continuation continuation) {
        return ivfTYNl().eLbhX59K(context, smsDedupeItem, continuation);
    }

    public final boolean dUI84(SmsDedupeItem smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst != null) {
            return aAnYcst.eLbhX59K(smsData);
        }
        throw new IllegalStateException("Kindly call initChecker() first.");
    }

    public final Object eLbhX59K(Context context, Long l10, Continuation continuation) {
        return ivfTYNl().zDWsfFRp(context, l10, continuation);
    }

    public final net.one97.paytm.smssdk.common.dedupe.repository.MY3jR ivfTYNl() {
        return (net.one97.paytm.smssdk.common.dedupe.repository.MY3jR) zDWsfFRp.getValue();
    }

    public final void oZ7qYn() {
        AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl();
        }
        eLbhX59K = null;
        ivfTYNl = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(Context context, Continuation continuation) {
        MY3jR mY3jR;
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
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            AAnYcst aAnYcst = new AAnYcst();
            eLbhX59K = aAnYcst;
            net.one97.paytm.smssdk.common.dedupe.repository.MY3jR mY3jRIvfTYNl = ivfTYNl();
            mY3jR.label = 1;
            objDUI84 = aAnYcst.dUI84(context, mY3jRIvfTYNl, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return Boxing.boxInt(((Number) objDUI84).intValue());
    }
}
