package p021ai.protectt.app.security.main;

import V9.AjKBk;
import V9.U080F;
import V9.ZIAa4n;
import Z9.KeEzd6Yp;
import android.app.Activity;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AdaptiveConfigResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RJVOmM0 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ N5ObrQe yDLVZ;
    public final /* synthetic */ Response zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RJVOmM0(Response response, N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.zhrt = response;
        this.yDLVZ = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RJVOmM0(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RJVOmM0(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEszJ2B0a;
        AjKBk ajKBk;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Response response = this.zhrt;
                String cachedB1 = NativeInteractor.INSTANCE.getCachedB1();
                this.ihueSqAL = 1;
                ZIAa4n zIAa4n = ZIAa4n.eLbhX59K;
                if (zIAa4n == null || (ajKBk = zIAa4n.eszJ2B0a) == null || (objEszJ2B0a = U080F.eszJ2B0a(ajKBk, response, cachedB1, this)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEszJ2B0a = Unit.INSTANCE;
                }
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.yDLVZ;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            this.zhrt.getVulnerabilityCode();
            this.zhrt.getVulnerabilityMessage();
            logUtil.getClass();
            this.yDLVZ.getClass();
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            companion.getCurrentActivity();
            Objects.toString(currentActivity);
            if (vu.U080F.eLbhX59K(String.valueOf(this.zhrt.getVulnerabilityCode())).length() > 0) {
                Integer vulnerabilityCode = this.zhrt.getVulnerabilityCode();
                if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 215) {
                    String strELbhX59K = vu.U080F.eLbhX59K("harmful_app_list");
                    String blockListApp = this.zhrt.getBlockListApp();
                    Intrinsics.checkNotNull(blockListApp);
                    if (!StringsKt.contains$default((CharSequence) strELbhX59K, (CharSequence) blockListApp, false, 2, (Object) null)) {
                        this.yDLVZ.getClass();
                        this.zhrt.getBlockListApp();
                        N5ObrQe n5ObrQe2 = this.yDLVZ;
                        Response response2 = this.zhrt;
                        n5ObrQe2.getClass();
                        N5ObrQe.ihueSqAL(response2);
                    }
                }
                long j10 = Long.parseLong(vu.U080F.eLbhX59K(String.valueOf(this.zhrt.getVulnerabilityCode())));
                long jCurrentTimeMillis = System.currentTimeMillis();
                TimeUnit timeUnit = TimeUnit.DAYS;
                AdaptiveConfigResponse adaptiveConfigResponse = (AdaptiveConfigResponse) KeEzd6Yp.ivfTYNl.get(this.zhrt.getVulnerabilityCode());
                Integer timeperiod = adaptiveConfigResponse != null ? adaptiveConfigResponse.getTimeperiod() : null;
                Intrinsics.checkNotNull(timeperiod);
                if (jCurrentTimeMillis - j10 >= timeUnit.toMillis(timeperiod.intValue())) {
                    N5ObrQe n5ObrQe3 = this.yDLVZ;
                    Response response3 = this.zhrt;
                    n5ObrQe3.getClass();
                    N5ObrQe.ihueSqAL(response3);
                }
            } else {
                N5ObrQe n5ObrQe4 = this.yDLVZ;
                Response response4 = this.zhrt;
                n5ObrQe4.getClass();
                N5ObrQe.ihueSqAL(response4);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe5 = this.yDLVZ;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe5.getClass();
            logUtil2.error("AppProtecttInteractor", "Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
