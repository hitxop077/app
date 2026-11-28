package Z9;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ extends Lambda implements Function2 {
    public static final GMtmhHQ ihueSqAL = new GMtmhHQ();

    public GMtmhHQ() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Rule rule = (Rule) obj;
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(message, "message");
        Ncz6mJ.q1ORKN = true;
        Ncz6mJ.xAepMXB(rule, message);
        return Unit.INSTANCE;
    }
}
