package Z9;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.HarmfulAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BlLMP4ep extends SuspendLambda implements Function2 {
    public final /* synthetic */ MwFCYRl ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlLMP4ep(Rule rule, MwFCYRl mwFCYRl, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = mwFCYRl;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BlLMP4ep(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MwFCYRl mwFCYRl = this.ihueSqAL;
        return new BlLMP4ep(this.zhrt, mwFCYRl, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (this.ihueSqAL.eszJ2B0a != null && (this.zhrt.getRuleid() <= 1000 || !Intrinsics.areEqual(this.zhrt.getRuleaction(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue()))) {
                HashMap<Integer, Response> map = N5ObrQe.vSq6IVW;
                if (!map.containsKey(Boxing.boxInt(this.zhrt.getRuleid())) && !N5ObrQe.vBdd.contains(Boxing.boxInt(this.zhrt.getRuleid()))) {
                    Response responseIhueSqAL = NVYHbAY.ihueSqAL(this.zhrt.getRuleid());
                    if (responseIhueSqAL != null) {
                        responseIhueSqAL.setNavigationIntent(tf9n8a5.ZKBAd.eszJ2B0a(this.zhrt.getRuleid(), NVYHbAY.yDLVZ()));
                        ArrayList<HarmfulAppInfo> listOfAppPkgName = responseIhueSqAL.getListOfAppPkgName();
                        if (listOfAppPkgName != null) {
                            Rule rule = this.zhrt;
                            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                            responseIhueSqAL.setListOfAppPkgName(Ncz6mJ.uYRSwDm(rule.getRuleid(), listOfAppPkgName));
                        }
                        map.put(Boxing.boxInt(this.zhrt.getRuleid()), responseIhueSqAL);
                    }
                    LogUtil logUtil = LogUtil.INSTANCE;
                    this.zhrt.getTitle();
                    this.zhrt.getRuleaction();
                    logUtil.getClass();
                    AppProtecttInteractorContract.SdkCallBacks sdkCallBacks = this.ihueSqAL.eszJ2B0a;
                    if (sdkCallBacks != null) {
                        sdkCallBacks.vulnerable(map);
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            MwFCYRl mwFCYRl = this.ihueSqAL;
            HashMap map2 = MwFCYRl.aXYSYCVY;
            mwFCYRl.getClass();
            LogUtil.error$default(logUtil2, "DataHelper", "error in sending data to baseapp " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
