package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LV4CzgpJ extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LV4CzgpJ(Rule rule, int i10, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LV4CzgpJ(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new LV4CzgpJ(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Rule ruleGA0EO = this.ihueSqAL;
            if (ruleGA0EO == null) {
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                int i10 = this.zhrt;
                ic4QO.getClass();
                ruleGA0EO = Ic4QO.gA0EO(i10);
            }
            if (ruleGA0EO != null) {
                Integer numBoxInt = Boxing.boxInt(ruleGA0EO.getRuleid());
                String title = ruleGA0EO.getTitle();
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str3());
                String msg = ruleGA0EO.getMsg();
                String ruleaction = ruleGA0EO.getRuleaction();
                String shortdescription = ruleGA0EO.getShortdescription();
                Intrinsics.checkNotNull(shortdescription);
                String recommendation = ruleGA0EO.getRecommendation();
                Intrinsics.checkNotNull(recommendation);
                String redirecturl = ruleGA0EO.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl);
                Response response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, ruleGA0EO.getForceCloseTime(), ruleGA0EO.getClearDataFlag(), null, ruleGA0EO.getRuleMessage());
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.g7XfShe(response);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", String.valueOf(e10.getMessage()), e10);
        }
        return Unit.INSTANCE;
    }
}
