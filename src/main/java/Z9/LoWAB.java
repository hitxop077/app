package Z9;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
public final class LoWAB extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoWAB(Rule rule, String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
        this.yDLVZ = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoWAB(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new LoWAB(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEszJ2B0a;
        V9.AjKBk ajKBk;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.zhrt.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
                this.zhrt.setThreatDateAndTime(Ncz6mJ.aNB31q());
                this.zhrt.setThreatDetectedFlag(vu.U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
                this.zhrt.setResult(this.yDLVZ);
                Integer numBoxInt = Boxing.boxInt(this.zhrt.getRuleid());
                String title = this.zhrt.getTitle();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                String strBJd1xA = Ncz6mJ.bJd1xA(contextYDLVZ, nativeInteractor.str9());
                String msg = this.zhrt.getMsg();
                String ruleaction = this.zhrt.getRuleaction();
                String shortdescription = this.zhrt.getShortdescription();
                Intrinsics.checkNotNull(shortdescription);
                String recommendation = this.zhrt.getRecommendation();
                Intrinsics.checkNotNull(recommendation);
                String redirecturl = this.zhrt.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl);
                Response response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, this.zhrt.getForceCloseTime(), this.zhrt.getClearDataFlag(), null, this.zhrt.getRuleMessage());
                String ruleaction2 = this.zhrt.getRuleaction();
                Lazy lazy = tf9n8a5.KPH7ZX6.ivfTYNl;
                if (Intrinsics.areEqual(ruleaction2, (String) lazy.getValue()) || CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode()) || CollectionsKt.contains(N5ObrQe.jN7PT, response.getVulnerabilityCode())) {
                    if (Intrinsics.areEqual(this.zhrt.getRuleaction(), (String) lazy.getValue())) {
                        Integer vulnerabilityCode = response.getVulnerabilityCode();
                        Intrinsics.checkNotNull(vulnerabilityCode);
                        vulnerabilityCode.getClass();
                        CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                        if (!copyOnWriteArrayList.contains(vulnerabilityCode)) {
                            copyOnWriteArrayList.add(vulnerabilityCode);
                        }
                        Ncz6mJ.rjljd6i.eLbhX59K(this.zhrt);
                    }
                    String cachedB1 = nativeInteractor.getCachedB1();
                    this.ihueSqAL = 1;
                    V9.ZIAa4n zIAa4n = V9.ZIAa4n.eLbhX59K;
                    if (zIAa4n == null || (ajKBk = zIAa4n.eszJ2B0a) == null || (objEszJ2B0a = V9.U080F.eszJ2B0a(ajKBk, response, cachedB1, this)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objEszJ2B0a = Unit.INSTANCE;
                    }
                    if (objEszJ2B0a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Ncz6mJ.rjljd6i.eLbhX59K(this.zhrt);
                    N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                    if (n5ObrQe != null) {
                        n5ObrQe.xqdx76rP(response);
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> isFridaServerRunning: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
