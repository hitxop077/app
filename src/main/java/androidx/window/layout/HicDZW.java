package androidx.window.layout;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements XbU7b {
    public final Bv3FS aXYSYCVY;
    public final j55dy3h5.MY3jR eLbhX59K;
    public final androidx.window.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.window.layout.HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0722MY3jR extends Lambda implements Function0 {
            final /* synthetic */ wodoxfe.MY3jR $listener;
            final /* synthetic */ HicDZW this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0722MY3jR(HicDZW hicDZW, wodoxfe.MY3jR mY3jR) {
                super(0);
                this.this$0 = hicDZW;
                this.$listener = mY3jR;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m304invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m304invoke() {
                this.this$0.eLbhX59K.aXYSYCVY(this.$listener);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Activity activity, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = HicDZW.this.new MY3jR(this.$activity, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                wodoxfe.MY3jR mY3jR = new wodoxfe.MY3jR() { // from class: androidx.window.layout.GU39Hcg
                    @Override // wodoxfe.MY3jR
                    public final void accept(Object obj2) {
                        jmXmcSi.eLbhX59K((JQAVH) obj2);
                    }
                };
                HicDZW.this.eLbhX59K.eszJ2B0a(this.$activity, new x5f8mmu.VVpVRy(), mY3jR);
                C0722MY3jR c0722MY3jR = new C0722MY3jR(HicDZW.this, mY3jR);
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, c0722MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HicDZW(Bv3FS windowMetricsCalculator, j55dy3h5.MY3jR windowBackend, androidx.window.RFQ3AA8 windowSdkExtensions) {
        Intrinsics.checkNotNullParameter(windowMetricsCalculator, "windowMetricsCalculator");
        Intrinsics.checkNotNullParameter(windowBackend, "windowBackend");
        Intrinsics.checkNotNullParameter(windowSdkExtensions, "windowSdkExtensions");
        this.aXYSYCVY = windowMetricsCalculator;
        this.eLbhX59K = windowBackend;
        this.zDWsfFRp = windowSdkExtensions;
    }

    @Override // androidx.window.layout.XbU7b
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(activity, null)), Q5YIo.eLbhX59K());
    }
}
