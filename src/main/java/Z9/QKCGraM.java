package Z9;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QKCGraM extends Lambda implements Function2 {
    public static final QKCGraM ihueSqAL = new QKCGraM();

    public QKCGraM() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Rule rule = (Rule) obj;
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(message, "message");
        Ncz6mJ.xAepMXB(rule, message);
        return Unit.INSTANCE;
    }
}
