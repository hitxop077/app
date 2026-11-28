package P4;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final /* synthetic */ AAnYcst eszJ2B0a(String key, Function1 fallbackProvider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallbackProvider, "fallbackProvider");
        return new AAnYcst(key, fallbackProvider);
    }
}
