package V9;

import klo.yui.bnm.NativeInteractor;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends Lambda implements Function0 {
    public static final RFQ3AA8 ihueSqAL = new RFQ3AA8();

    public RFQ3AA8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ArraysKt.toSet(NativeInteractor.INSTANCE.expectedRuleIds());
    }
}
