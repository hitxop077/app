package kotlinx.datetime.internal.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements Jg4Z0Io9 {
    public final Function1 aXYSYCVY;
    public final Object eszJ2B0a;

    public W7Cnq5(Object obj, Function1 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.eszJ2B0a = obj;
        this.aXYSYCVY = getter;
    }

    @Override // kotlinx.datetime.internal.format.Jg4Z0Io9
    public boolean test(Object obj) {
        return Intrinsics.areEqual(this.aXYSYCVY.invoke(obj), this.eszJ2B0a);
    }
}
