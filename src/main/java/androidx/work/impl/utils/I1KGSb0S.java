package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.IJQvNt;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class I1KGSb0S {
    public static final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ androidx.work.VVpVRy $foregroundUpdater;
        final /* synthetic */ weea2.JmXmcSi $spec;
        final /* synthetic */ androidx.work.XR9Xco $worker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.work.XR9Xco xR9Xco, weea2.JmXmcSi jmXmcSi, androidx.work.VVpVRy vVpVRy, Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$worker = xR9Xco;
            this.$spec = jmXmcSi;
            this.$foregroundUpdater = vVpVRy;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$worker, this.$spec, this.$foregroundUpdater, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kh5243.N1vNRFSd foregroundInfoAsync = this.$worker.getForegroundInfoAsync();
                Intrinsics.checkNotNullExpressionValue(foregroundInfoAsync, "worker.getForegroundInfoAsync()");
                androidx.work.XR9Xco xR9Xco = this.$worker;
                this.label = 1;
                obj = IJQvNt.zDWsfFRp(foregroundInfoAsync, xR9Xco, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            androidx.work.Bv3FS bv3FS = (androidx.work.Bv3FS) obj;
            if (bv3FS == null) {
                throw new IllegalStateException("Worker was marked important (" + this.$spec.eLbhX59K + ") but did not provide ForegroundInfo");
            }
            String str = I1KGSb0S.eszJ2B0a;
            weea2.JmXmcSi jmXmcSi = this.$spec;
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(str, "Updating notification for " + jmXmcSi.eLbhX59K);
            kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = this.$foregroundUpdater.eszJ2B0a(this.$context, this.$worker.getId(), bv3FS);
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "foregroundUpdater.setFor…orker.id, foregroundInfo)");
            this.label = 2;
            Object objEszJ2B0a = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Void> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("WorkForegroundRunnable");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WorkForegroundRunnable\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final Object aXYSYCVY(Context context, weea2.JmXmcSi jmXmcSi, androidx.work.XR9Xco xR9Xco, androidx.work.VVpVRy vVpVRy, k5en3m.AAnYcst aAnYcst, Continuation continuation) {
        if (!jmXmcSi.rJCQt16 || Build.VERSION.SDK_INT >= 31) {
            return Unit.INSTANCE;
        }
        Executor executorELbhX59K = aAnYcst.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(executorELbhX59K, "taskExecutor.mainThreadExecutor");
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Ctz0A.aXYSYCVY(executorELbhX59K), new MY3jR(xR9Xco, jmXmcSi, vVpVRy, context, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
