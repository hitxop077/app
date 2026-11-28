package net.one97.paytm.homepage.applaunch;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.listeners.IHomeTraceListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements IHomeTraceListener {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Activity activity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p740yc.RFQ3AA8.aXYSYCVY().mTWLV(this.$activity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // net.one97.storefront.listeners.IHomeTraceListener
    public void logAppStartTimeHawkeye(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // net.one97.storefront.listeners.IHomeTraceListener
    public void runAfterHomeSettle(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // net.one97.storefront.listeners.IHomeTraceListener
    public void stopMainActivityTrace(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(activity, null), 3, null);
    }

    @Override // net.one97.storefront.listeners.IHomeTraceListener
    public void stopAppClickToHomeRenderingTrace() {
    }

    @Override // net.one97.storefront.listeners.IHomeTraceListener
    public void initH5(Activity activity) {
    }
}
