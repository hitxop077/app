package Bu;

import Z9.KeEzd6Yp;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AdaptiveConfigResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import zu.AL02fFI;
import zu.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AliKj1I extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(boolean z10, N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = z10;
        this.zhrt = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AliKj1I(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AliKj1I(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (N5ObrQe.wETBUi) {
                if (pu.MY3jR.eLbhX59K == null) {
                    pu.MY3jR.eLbhX59K = new pu.MY3jR();
                }
                pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
                Intrinsics.checkNotNull(mY3jR);
                mY3jR.eszJ2B0a.clear();
                List<Rule> list = N5ObrQe.jSq7;
                Intrinsics.checkNotNull(list);
                for (Rule rule : list) {
                    if (pu.MY3jR.eLbhX59K == null) {
                        pu.MY3jR.eLbhX59K = new pu.MY3jR();
                    }
                    pu.MY3jR mY3jR2 = pu.MY3jR.eLbhX59K;
                    Intrinsics.checkNotNull(mY3jR2);
                    mY3jR2.eszJ2B0a.put(Boxing.boxInt(rule.getRuleid()), rule);
                    if (Intrinsics.areEqual(rule.getAdaptiveFlag(), "Y")) {
                        HashMap map = KeEzd6Yp.ivfTYNl;
                        Integer numBoxInt = Boxing.boxInt(rule.getRuleid());
                        AdaptiveConfigResponse adaptiveConfig = rule.getAdaptiveConfig();
                        Intrinsics.checkNotNull(adaptiveConfig);
                        map.put(numBoxInt, adaptiveConfig);
                    }
                    if (Intrinsics.areEqual(rule.getForceAccept(), "Y")) {
                        KeEzd6Yp.osx7Pl0E.put(Boxing.boxInt(rule.getRuleid()), rule.getForceAccept());
                    }
                }
            }
            if (pu.MY3jR.eLbhX59K == null) {
                pu.MY3jR.eLbhX59K = new pu.MY3jR();
            }
            pu.MY3jR mY3jR3 = pu.MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR3);
            List rules = mY3jR3.aXYSYCVY();
            LogUtil logUtil = LogUtil.INSTANCE;
            rules.size();
            logUtil.getClass();
            if (!rules.isEmpty()) {
                rules.size();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Intrinsics.checkNotNullParameter(rules, "rules");
                List listSortedWith = CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(AAnYcst.ihueSqAL, YcaGN.ihueSqAL));
                listSortedWith.size();
                this.zhrt.yDLVZ(listSortedWith);
            } else if (this.ihueSqAL) {
                this.zhrt.getClass();
                logUtil.error("AppProtecttInteractor", "Data: ====>>> callJsonDecryption", new Exception("getRuleConfigDataFromLocalDB====>>> Error: ====>>> ruleSavedData is null"));
                this.zhrt.ihueSqAL(false, (Runnable) null);
            } else {
                this.zhrt.getClass();
                logUtil.error("AppProtecttInteractor", "Error: ====>>> ruleSavedData is null", new Exception("getRuleConfigDataFromLocalDB ====>>> Error: ====>>> ruleSavedData is null"));
                AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                aL02fFI.getClass();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new IDClkQ0(aL02fFI, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.zhrt;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            logUtil2.error("AppProtecttInteractor", ">>>>>>>>>>>>getRuleConfigDataFromLocalDB Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
