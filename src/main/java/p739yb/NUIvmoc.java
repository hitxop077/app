package p739yb;

import Cb.Db8eU7XV;
import Cb.TPlO3;
import Cb.Wg91SLQ;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class NUIvmoc {
    public static final AAnYcst aXYSYCVY(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        AAnYcst aAnYcstAXYSYCVY = Db8eU7XV.aXYSYCVY(kClass);
        return aAnYcstAXYSYCVY == null ? Wg91SLQ.aXYSYCVY(kClass) : aAnYcstAXYSYCVY;
    }

    public static final AAnYcst eszJ2B0a(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        AAnYcst aAnYcstAXYSYCVY = Gyx10a.aXYSYCVY(kClass);
        if (aAnYcstAXYSYCVY != null) {
            return aAnYcstAXYSYCVY;
        }
        TPlO3.ivfTYNl(kClass);
        throw new KotlinNothingValueException();
    }
}
