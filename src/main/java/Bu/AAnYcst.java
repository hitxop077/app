package Bu;

import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends Lambda implements Function1 {
    public static final AAnYcst ihueSqAL = new AAnYcst();

    public AAnYcst() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10;
        Rule r10 = (Rule) obj;
        Intrinsics.checkNotNullParameter(r10, "r");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        String ruleaction = r10.getRuleaction();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(ruleaction, nativeInteractor.str308())) {
            i10 = 0;
        } else if (Intrinsics.areEqual(ruleaction, nativeInteractor.str36())) {
            i10 = 1;
        } else {
            i10 = Intrinsics.areEqual(ruleaction, nativeInteractor.str37()) ? 2 : 3;
        }
        return Integer.valueOf(i10);
    }
}
