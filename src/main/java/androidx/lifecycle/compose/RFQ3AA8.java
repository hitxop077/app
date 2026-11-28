package androidx.lifecycle.compose;

import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.lifecycle.RkdvoZ;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final HUx1xD eszJ2B0a;

    static {
        Object objM429constructorimpl;
        HUx1xD hUx1xD;
        try {
            Result.Companion companion = Result.INSTANCE;
            ClassLoader classLoader = RkdvoZ.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof HUx1xD) {
                        hUx1xD = (HUx1xD) objInvoke;
                        break;
                    }
                } else if (!(annotations[i10] instanceof Deprecated)) {
                    i10++;
                }
                hUx1xD = null;
                break;
            }
            objM429constructorimpl = Result.m429constructorimpl(hUx1xD);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        HUx1xD hUx1xDOsx7Pl0E = (HUx1xD) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        if (hUx1xDOsx7Pl0E == null) {
            hUx1xDOsx7Pl0E = LksRT6.osx7Pl0E(new Function0() { // from class: androidx.lifecycle.compose.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.aXYSYCVY();
                }
            });
        }
        eszJ2B0a = hUx1xDOsx7Pl0E;
    }

    public static final RkdvoZ aXYSYCVY() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static final HUx1xD eLbhX59K() {
        return eszJ2B0a;
    }
}
