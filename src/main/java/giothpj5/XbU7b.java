package giothpj5;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final Function1 aXYSYCVY;
    public final KClass eszJ2B0a;

    public XbU7b(KClass clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.eszJ2B0a = clazz;
        this.aXYSYCVY = initializer;
    }

    public final Function1 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final KClass eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
