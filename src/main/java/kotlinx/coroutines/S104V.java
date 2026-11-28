package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class S104V {
    public static /* synthetic */ IMpOqqn aXYSYCVY(IDClkQ0 iDClkQ0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iDClkQ0 = null;
        }
        return eszJ2B0a(iDClkQ0);
    }

    public static final Object eLbhX59K(Function2 function2, Continuation continuation) {
        OTtpwH oTtpwH = new OTtpwH(continuation.getContext(), continuation);
        Object objZDWsfFRp = p287jb.AAnYcst.zDWsfFRp(oTtpwH, oTtpwH, function2);
        if (objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objZDWsfFRp;
    }

    public static final IMpOqqn eszJ2B0a(IDClkQ0 iDClkQ0) {
        return new QeEV5ji(iDClkQ0);
    }
}
