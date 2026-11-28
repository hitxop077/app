package p116dn;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p086cn.N1vNRFSd;
import p086cn.TaskSummaryEventModel;
import p482pn.Payload;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public static Object aXYSYCVY(AAnYcst aAnYcst, Throwable th2, Continuation continuation) {
            return Unit.INSTANCE;
        }

        public static Object eLbhX59K(AAnYcst aAnYcst, Continuation continuation) {
            return Unit.INSTANCE;
        }

        public static void eszJ2B0a(AAnYcst aAnYcst, String failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        }
    }

    Object dUI84(Continuation continuation);

    Object eLbhX59K(Continuation continuation);

    Object eszJ2B0a(Throwable th2, Continuation continuation);

    String getName();

    Object ivfTYNl(Payload payload, Continuation continuation);

    Object oZ7qYn(N1vNRFSd n1vNRFSd, Continuation continuation);

    void osx7Pl0E(String str);

    boolean rjljd6i();

    Object zDWsfFRp(TaskSummaryEventModel taskSummaryEventModel, Continuation continuation);
}
