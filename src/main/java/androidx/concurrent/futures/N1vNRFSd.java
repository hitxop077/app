package androidx.concurrent.futures;

import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ kh5243.N1vNRFSd $this_await;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kh5243.N1vNRFSd n1vNRFSd) {
            super(1);
            this.$this_await = n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            this.$this_await.cancel(false);
        }
    }

    public static final Throwable aXYSYCVY(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.checkNotNull(cause);
        return cause;
    }

    public static final Object eszJ2B0a(kh5243.N1vNRFSd n1vNRFSd, Continuation continuation) throws Throwable {
        try {
            if (n1vNRFSd.isDone()) {
                return androidx.concurrent.futures.MY3jR.fk0tr(n1vNRFSd);
            }
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            n1vNRFSd.yxejkub(new W7Cnq5(n1vNRFSd, vI3TfJlk), LNd998w.INSTANCE);
            vI3TfJlk.wtGiK9b(new MY3jR(n1vNRFSd));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        } catch (ExecutionException e10) {
            throw aXYSYCVY(e10);
        }
    }
}
