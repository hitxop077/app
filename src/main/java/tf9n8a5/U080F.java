package tf9n8a5;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends Lambda implements Function1 {
    public final /* synthetic */ boolean ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(boolean z10) {
        super(1);
        this.ihueSqAL = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bu.CWlPQz9u it2 = (Bu.CWlPQz9u) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        ((N5ObrQe) it2).zhrt(this.ihueSqAL);
        return Unit.INSTANCE;
    }
}
