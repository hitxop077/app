package Fq;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd extends Lambda implements Function1 {
    public static final N1vNRFSd ihueSqAL = new N1vNRFSd();

    public N1vNRFSd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it2 = (String) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.trim((CharSequence) it2).toString();
    }
}
