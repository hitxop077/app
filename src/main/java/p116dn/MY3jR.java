package p116dn;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.common.arch.utils.LNd998w;
import p086cn.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface MY3jR extends AAnYcst {

    /* JADX INFO: renamed from: dn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C1321MY3jR {
        public static LNd998w.AAnYcst aXYSYCVY(MY3jR mY3jR) {
            return new LNd998w.AAnYcst(mY3jR.qLLw0g(), mY3jR.q1ORKN(), mY3jR.zPJpxWz());
        }

        public static void eLbhX59K(MY3jR mY3jR, String failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            AAnYcst.MY3jR.eszJ2B0a(mY3jR, failureReason);
        }

        public static String eszJ2B0a(MY3jR mY3jR) {
            return "";
        }

        public static Object ivfTYNl(MY3jR mY3jR, Continuation continuation) {
            Object objELbhX59K = AAnYcst.MY3jR.eLbhX59K(mY3jR, continuation);
            return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
        }

        public static Object zDWsfFRp(MY3jR mY3jR, Throwable th2, Continuation continuation) {
            Object objAXYSYCVY = AAnYcst.MY3jR.aXYSYCVY(mY3jR, th2, continuation);
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
        }
    }

    LNd998w.AAnYcst aXYSYCVY();

    String q1ORKN();

    AAnYcst qLLw0g();

    String zPJpxWz();
}
