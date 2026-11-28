package p381mc;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ssvz6b3.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 {
    public static volatile boolean zDWsfFRp;
    public static final PGzD6265 eszJ2B0a = new PGzD6265();
    public static String aXYSYCVY = "net.one97.paytm.dynamic.module.calling.PaytmCallingSdkBridgeImpl";
    public static Function1 eLbhX59K = new Function1() { // from class: mc.IMpOqqn
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PGzD6265.eLbhX59K((Context) obj);
        }
    };
    public static final int ivfTYNl = 8;

    public static final Unit eLbhX59K(Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        MY3jR.eszJ2B0a(it2);
        return Unit.INSTANCE;
    }

    public final void aXYSYCVY(Context context) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (zDWsfFRp) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingSdkBridgeRegistrar", "bridge already registered (" + RkdvoZ.eszJ2B0a.eszJ2B0a().getClass().getSimpleName() + ") - no-op");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            eLbhX59K.invoke(context);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingSdkBridgeRegistrar", "SplitCompat.install completed - loading " + aXYSYCVY);
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingSdkBridgeRegistrar", "SplitCompat.install failed before bridge load: " + thM432exceptionOrNullimpl.getMessage());
        }
        try {
            Object objNewInstance = Class.forName(aXYSYCVY).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type net.one97.paytm.calling.CallingSdkBridge");
            LksRT6 lksRT6 = (LksRT6) objNewInstance;
            RkdvoZ.eszJ2B0a.aXYSYCVY(lksRT6);
            zDWsfFRp = true;
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingSdkBridgeRegistrar", "real SDK bridge registered - " + lksRT6.getClass().getSimpleName());
        } catch (ClassCastException e10) {
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingSdkBridgeRegistrar", aXYSYCVY + " does not implement this CallingSdkBridge: " + e10.getMessage());
        } catch (Throwable th3) {
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingSdkBridgeRegistrar", aXYSYCVY + " is unreachable (" + th3.getClass().getSimpleName() + ": " + th3.getMessage() + ") - keeping " + RkdvoZ.eszJ2B0a.eszJ2B0a().getClass().getSimpleName());
        }
    }
}
