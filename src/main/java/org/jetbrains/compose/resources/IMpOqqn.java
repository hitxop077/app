package org.jetbrains.compose.resources;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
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
            return IMpOqqn.aXYSYCVY(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $resource;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(RkdvoZ rkdvoZ, O5Z56VT6 o5z56vt6, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$resource = rkdvoZ;
            this.$resourceReader = o5z56vt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$resource, this.$resourceReader, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            U080F u080f = (U080F) this.L$0;
            RkdvoZ rkdvoZ = this.$resource;
            O5Z56VT6 o5z56vt6 = this.$resourceReader;
            this.label = 1;
            Object objAXYSYCVY = IMpOqqn.aXYSYCVY(rkdvoZ, o5z56vt6, u080f, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(U080F u080f, Continuation<? super String> continuation) {
            return ((RFQ3AA8) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final String eLbhX59K(RkdvoZ resource, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        sFMiYa.rJCQt16(-1520244580);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1520244580, i10, -1, "org.jetbrains.compose.resources.stringResource (StringResources.kt:24)");
        }
        String strZDWsfFRp = zDWsfFRp(Jg4Z0Io9.aXYSYCVY(resource, AAnYcst.INSTANCE, new RFQ3AA8(resource, JmXmcSi.eszJ2B0a(AXWzg4r.aXYSYCVY(), sFMiYa, 6), null), sFMiYa, (i10 & 14) | 560));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return strZDWsfFRp;
    }

    public static final String zDWsfFRp(QwG7ExJ qwG7ExJ) {
        return (String) qwG7ExJ.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object aXYSYCVY(RkdvoZ rkdvoZ, O5Z56VT6 o5z56vt6, U080F u080f, Continuation continuation) {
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
            NUIvmoc nUIvmocOsx7Pl0E = VI3TfJlk.osx7Pl0E(rkdvoZ, u080f);
            mY3jR.label = 1;
            objDUI84 = PGzD6265.dUI84(nUIvmocOsx7Pl0E, o5z56vt6, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Intrinsics.checkNotNull(objDUI84, lqJkkIVotwJU.PwqqMtpgtaX);
        return ((LksRT6) objDUI84).eszJ2B0a();
    }
}
