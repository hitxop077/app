package Bu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class YcaGN extends Lambda implements Function1 {
    public static final YcaGN ihueSqAL = new YcaGN();

    public YcaGN() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rule r10 = (Rule) obj;
        Intrinsics.checkNotNullParameter(r10, "r");
        return Integer.valueOf(r10.getRuleid());
    }
}
