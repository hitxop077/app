package p226hb;

import java.util.concurrent.ExecutionException;
import kh5243.N1vNRFSd;
import kh5243.W7Cnq5;
import kh5243.XbU7b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: hb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1394MY3jR implements Function1 {
        public final /* synthetic */ N1vNRFSd njNibPNp;

        public C1394MY3jR(N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.cancel(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public static final Object aXYSYCVY(N1vNRFSd n1vNRFSd, Continuation continuation) {
        try {
            if (n1vNRFSd.isDone()) {
                return W7Cnq5.eszJ2B0a(n1vNRFSd);
            }
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            n1vNRFSd.yxejkub(new AAnYcst(n1vNRFSd, vI3TfJlk), XbU7b.eszJ2B0a());
            vI3TfJlk.wtGiK9b(new C1394MY3jR(n1vNRFSd));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        } catch (ExecutionException e10) {
            throw eLbhX59K(e10);
        }
    }

    public static final Throwable eLbhX59K(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.checkNotNull(cause);
        return cause;
    }
}
