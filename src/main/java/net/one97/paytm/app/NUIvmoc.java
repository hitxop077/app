package net.one97.paytm.app;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(NUIvmoc.eLbhX59K());
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public MY3jR(Object obj) {
            super(2, obj, GTMLoader.class, "getInteger", "getInteger(Ljava/lang/String;I)I", 0);
        }

        public final Integer invoke(String str, int i10) {
            return Integer.valueOf(((GTMLoader) this.receiver).pIeOLUO0(str, i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((String) obj, ((Number) obj2).intValue());
        }
    }

    public static final int aXYSYCVY() {
        return ((Number) eszJ2B0a.getValue()).intValue();
    }

    public static final int eLbhX59K() {
        return ivfTYNl();
    }

    public static final int ivfTYNl() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(osx7Pl0E(new MY3jR(GTMLoader.pGHyP()))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = 1;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    public static final int osx7Pl0E(Function2 readInt) {
        Intrinsics.checkNotNullParameter(readInt, "readInt");
        return RangesKt.coerceIn(((Number) readInt.invoke("glideDiskCacheThreads", 1)).intValue(), 1, 8);
    }

    public static final boolean zDWsfFRp(int i10) {
        return i10 > 1;
    }
}
