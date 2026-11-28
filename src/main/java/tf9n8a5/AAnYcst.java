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
public final class AAnYcst extends Lambda implements Function1 {
    public final /* synthetic */ RkdvoZ ihueSqAL;
    public final /* synthetic */ boolean jy5Wq;
    public final /* synthetic */ boolean yDLVZ;
    public final /* synthetic */ long zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(RkdvoZ rkdvoZ, long j10, boolean z10, boolean z11) {
        super(1);
        this.ihueSqAL = rkdvoZ;
        this.zhrt = j10;
        this.yDLVZ = z10;
        this.jy5Wq = z11;
    }

    public final void ihueSqAL(Bu.CWlPQz9u it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String evidence = JmXmcSi.zDWsfFRp(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq);
        LogUtil.INSTANCE.getClass();
        ((N5ObrQe) it2).getClass();
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        try {
            Rule ruleGA0EO = N5ObrQe.b21f != null ? Ic4QO.gA0EO(233) : null;
            if (ruleGA0EO != null) {
                Z9.Ncz6mJ.xAepMXB(ruleGA0EO, evidence);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppProtecttInteractor", e10.toString(), null, 4, null);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ihueSqAL((Bu.CWlPQz9u) obj);
        return Unit.INSTANCE;
    }
}
