package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GMtmhHQ {
    public static final long aXYSYCVY;
    public static final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$appContext, continuation);
            aAnYcst.Z$0 = ((Boolean) obj).booleanValue();
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.work.impl.utils.AliKj1I.eLbhX59K(this.$appContext, RescheduleReceiver.class, this.Z$0);
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function4 {
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((kotlinx.coroutines.flow.JQAVH) obj, (Throwable) obj2, ((Number) obj3).longValue(), (Continuation<? super Boolean>) obj4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th2 = (Throwable) this.L$0;
                long j10 = this.J$0;
                androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(GMtmhHQ.eszJ2B0a, "Cannot check for unfinished work", th2);
                long jMin = Math.min(j10 * ((long) SDKConstants.DEFAULT_TIMEOUT), GMtmhHQ.aXYSYCVY);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(jMin, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }

        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, long j10, Continuation<? super Boolean> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.L$0 = th2;
            mY3jR.J$0 = j10;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("UnfinishedWorkListener");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"UnfinishedWorkListener\")");
        eszJ2B0a = strRjljd6i;
        aXYSYCVY = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void eLbhX59K(kotlinx.coroutines.QLaNltKD qLaNltKD, Context appContext, androidx.work.RFQ3AA8 configuration, WorkDatabase db2) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(db2, "db");
        if (androidx.work.impl.utils.GMtmhHQ.aXYSYCVY(appContext, configuration)) {
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.rJCQt16(kotlinx.coroutines.flow.Lx1jI.uTIfLNK0(kotlinx.coroutines.flow.Lx1jI.kOOHmYh(db2.bsO5Vo().eTQUrp(), new MY3jR(null)))), new AAnYcst(appContext, null)), qLaNltKD);
        }
    }
}
