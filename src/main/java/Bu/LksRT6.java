package Bu;

import Z9.ANa7XE;
import Z9.KeEzd6Yp;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LksRT6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(N5ObrQe n5ObrQe, List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LksRT6(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.ihueSqAL;
        return new LksRT6(this.zhrt, list, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            int size = this.ihueSqAL.size();
            for (int i10 = 0; i10 < size; i10++) {
                int callbackFlag = ((Rule) this.ihueSqAL.get(i10)).getCallbackFlag();
                if (callbackFlag == 1) {
                    KeEzd6Yp.eLbhX59K.add(this.ihueSqAL.get(i10));
                } else if (callbackFlag == 2) {
                    KeEzd6Yp.zDWsfFRp.add(this.ihueSqAL.get(i10));
                    int ruleid = ((Rule) this.ihueSqAL.get(i10)).getRuleid();
                    if (ruleid == 243) {
                        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                        ANa7XE.mTWLV = (Rule) this.ihueSqAL.get(i10);
                    } else if (ruleid == 1101) {
                        ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                        ANa7XE.rJCQt16 = (Rule) this.ihueSqAL.get(i10);
                    }
                } else if (callbackFlag == 4) {
                    N5ObrQe.m3HE3A8F.add(this.ihueSqAL.get(i10));
                } else if (callbackFlag == 5) {
                    N5ObrQe.jVotww.add(this.ihueSqAL.get(i10));
                }
                if (Intrinsics.areEqual(((Rule) this.ihueSqAL.get(i10)).getAdaptiveFlag(), "Y")) {
                    HashMap map = KeEzd6Yp.ivfTYNl;
                    Integer numBoxInt = Boxing.boxInt(((Rule) this.ihueSqAL.get(i10)).getRuleid());
                    AdaptiveConfigResponse adaptiveConfig = ((Rule) this.ihueSqAL.get(i10)).getAdaptiveConfig();
                    Intrinsics.checkNotNull(adaptiveConfig);
                    map.put(numBoxInt, adaptiveConfig);
                }
                if (Intrinsics.areEqual(((Rule) this.ihueSqAL.get(i10)).getForceAccept(), "Y")) {
                    KeEzd6Yp.osx7Pl0E.put(Boxing.boxInt(((Rule) this.ihueSqAL.get(i10)).getRuleid()), ((Rule) this.ihueSqAL.get(i10)).getForceAccept());
                }
                if (((Rule) this.ihueSqAL.get(i10)).getRuleid() == 1029) {
                    KeEzd6Yp.rjljd6i = true;
                }
            }
            boolean z10 = KeEzd6Yp.eszJ2B0a;
            Intrinsics.checkNotNullParameter(BankPPSCTAAction.DONE_CTA_ACTION, "<set-?>");
            KeEzd6Yp.aXYSYCVY = BankPPSCTAAction.DONE_CTA_ACTION;
            N5ObrQe n5ObrQe = this.zhrt;
            List list = this.ihueSqAL;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AXWzg4r(n5ObrQe, list, null), 2, null);
            LogUtil logUtil = LogUtil.INSTANCE;
            this.zhrt.getClass();
            logUtil.getClass();
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe2 = this.zhrt;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe2.getClass();
            logUtil2.error("AppProtecttInteractor", ">>>>>>>>>>>> passForLifecycleBasedCategoryFilter Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
