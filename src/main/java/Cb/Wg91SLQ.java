package Cb;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Wg91SLQ {
    public static final Map eszJ2B0a = Db8eU7XV.rjljd6i();

    public static final p739yb.AAnYcst aXYSYCVY(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (p739yb.AAnYcst) eszJ2B0a.get(kClass);
    }

    public static final void eLbhX59K(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        for (p739yb.AAnYcst aAnYcst : eszJ2B0a.values()) {
            if (Intrinsics.areEqual(serialName, aAnYcst.getDescriptor().oZ7qYn())) {
                throw new IllegalArgumentException(StringsKt.trimIndent("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + serialName + " there already exists " + Reflection.getOrCreateKotlinClass(aAnYcst.getClass()).getSimpleName() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }

    public static final Ab.XbU7b eszJ2B0a(String serialName, Ab.N1vNRFSd kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        eLbhX59K(serialName);
        return new AjKBk(serialName, kind);
    }
}
