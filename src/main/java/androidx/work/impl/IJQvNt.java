package androidx.work.impl;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class IJQvNt {
    public static final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ kh5243.N1vNRFSd $this_awaitWithin;
        final /* synthetic */ androidx.work.XR9Xco $worker;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.work.XR9Xco xR9Xco, kh5243.N1vNRFSd n1vNRFSd) {
            super(1);
            this.$worker = xR9Xco;
            this.$this_awaitWithin = n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 instanceof ZnYtB8l) {
                this.$worker.stop(((ZnYtB8l) th2).getReason());
            }
            this.$this_awaitWithin.cancel(false);
        }
    }

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("WorkerWrapper");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WorkerWrapper\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final Object ivfTYNl(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final Throwable osx7Pl0E(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.checkNotNull(cause);
        return cause;
    }

    public static final Object zDWsfFRp(kh5243.N1vNRFSd n1vNRFSd, androidx.work.XR9Xco xR9Xco, Continuation continuation) throws Throwable {
        try {
            if (n1vNRFSd.isDone()) {
                return ivfTYNl(n1vNRFSd);
            }
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            n1vNRFSd.yxejkub(new ItX6BnZf(n1vNRFSd, vI3TfJlk), androidx.work.HicDZW.INSTANCE);
            vI3TfJlk.wtGiK9b(new MY3jR(xR9Xco, n1vNRFSd));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        } catch (ExecutionException e10) {
            throw osx7Pl0E(e10);
        }
    }
}
