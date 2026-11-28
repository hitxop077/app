package tf9n8a5;

import Z9.Ic4QO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FgkUs1 extends Lambda implements Function1 {
    public final /* synthetic */ EmRtIy ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FgkUs1(EmRtIy emRtIy) {
        super(1);
        this.ihueSqAL = emRtIy;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bu.CWlPQz9u it2 = (Bu.CWlPQz9u) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        EmRtIy networkEvent = this.ihueSqAL;
        ((N5ObrQe) it2).getClass();
        Intrinsics.checkNotNullParameter(networkEvent, "networkEvent");
        try {
            Rule ruleGA0EO = N5ObrQe.b21f != null ? Ic4QO.gA0EO(236) : null;
            if (ruleGA0EO != null) {
                Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
                Z9.Ncz6mJ.xAepMXB(ruleGA0EO, networkEvent.toString());
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
