package Z9;

import android.app.Activity;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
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
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QwG7ExJ extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QwG7ExJ(Rule rule, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = str;
    }

    public static final void ihueSqAL(String str, Response response) {
        if (ANa7XE.pGHyP()) {
            xu.N1vNRFSd n1vNRFSd = V9.CuakH3s9.htsFy;
            if (n1vNRFSd == null) {
                ANa7XE.osx7Pl0E.add(str);
                return;
            }
            Intrinsics.checkNotNull(n1vNRFSd);
            ArrayList arrayList = n1vNRFSd.fdmP9GD;
            arrayList.clear();
            Gson gson = new Gson();
            String blockListApp = response.getBlockListApp();
            Intrinsics.checkNotNull(blockListApp);
            for (String str2 : ((HashMap) gson.fromJson(blockListApp, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                if (!arrayList.contains(str2)) {
                    xu.N1vNRFSd n1vNRFSd2 = V9.CuakH3s9.htsFy;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str2);
                    xu.N1vNRFSd n1vNRFSd3 = V9.CuakH3s9.htsFy;
                    Intrinsics.checkNotNull(n1vNRFSd3);
                    n1vNRFSd3.notifyDataSetChanged();
                }
            }
            return;
        }
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        if (ic4QO.zPJpxWz == null) {
            return;
        }
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        xu.N1vNRFSd n1vNRFSd4 = ic4QO2.zPJpxWz;
        Intrinsics.checkNotNull(n1vNRFSd4);
        ArrayList arrayList2 = n1vNRFSd4.fdmP9GD;
        arrayList2.clear();
        Gson gson2 = new Gson();
        String blockListApp2 = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp2);
        for (String str3 : ((HashMap) gson2.fromJson(blockListApp2, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
            if (!arrayList2.contains(str3)) {
                Ic4QO ic4QO3 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO3);
                xu.N1vNRFSd n1vNRFSd5 = ic4QO3.zPJpxWz;
                Intrinsics.checkNotNull(n1vNRFSd5);
                n1vNRFSd5.fdmP9GD.add(str3);
                Ic4QO ic4QO4 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO4);
                xu.N1vNRFSd n1vNRFSd6 = ic4QO4.zPJpxWz;
                Intrinsics.checkNotNull(n1vNRFSd6);
                n1vNRFSd6.notifyDataSetChanged();
            }
        }
    }

    public static final void zhrt(String str, Response response) {
        if (ANa7XE.pGHyP()) {
            xu.N1vNRFSd n1vNRFSd = V9.CuakH3s9.dhljW;
            if (n1vNRFSd == null) {
                ANa7XE.ivfTYNl.add(str);
                return;
            }
            Intrinsics.checkNotNull(n1vNRFSd);
            ArrayList arrayList = n1vNRFSd.fdmP9GD;
            arrayList.clear();
            Gson gson = new Gson();
            String blockListApp = response.getBlockListApp();
            Intrinsics.checkNotNull(blockListApp);
            for (String str2 : ((HashMap) gson.fromJson(blockListApp, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                if (!arrayList.contains(str2)) {
                    xu.N1vNRFSd n1vNRFSd2 = V9.CuakH3s9.dhljW;
                    Intrinsics.checkNotNull(n1vNRFSd2);
                    n1vNRFSd2.fdmP9GD.add(str2);
                    xu.N1vNRFSd n1vNRFSd3 = V9.CuakH3s9.dhljW;
                    Intrinsics.checkNotNull(n1vNRFSd3);
                    n1vNRFSd3.notifyDataSetChanged();
                }
            }
            return;
        }
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        if (ic4QO.qLLw0g == null) {
            return;
        }
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        xu.N1vNRFSd n1vNRFSd4 = ic4QO2.qLLw0g;
        Intrinsics.checkNotNull(n1vNRFSd4);
        ArrayList arrayList2 = n1vNRFSd4.fdmP9GD;
        arrayList2.clear();
        Gson gson2 = new Gson();
        String blockListApp2 = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp2);
        for (String str3 : ((HashMap) gson2.fromJson(blockListApp2, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
            if (!arrayList2.contains(str3)) {
                Ic4QO ic4QO3 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO3);
                xu.N1vNRFSd n1vNRFSd5 = ic4QO3.qLLw0g;
                Intrinsics.checkNotNull(n1vNRFSd5);
                n1vNRFSd5.fdmP9GD.add(str3);
                Ic4QO ic4QO4 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO4);
                xu.N1vNRFSd n1vNRFSd6 = ic4QO4.qLLw0g;
                Intrinsics.checkNotNull(n1vNRFSd6);
                n1vNRFSd6.notifyDataSetChanged();
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QwG7ExJ(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new QwG7ExJ(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            this.ihueSqAL.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            this.ihueSqAL.setThreatDateAndTime(Ncz6mJ.aNB31q());
            this.ihueSqAL.setThreatDetectedFlag(vu.U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
            this.ihueSqAL.setResult(this.zhrt);
            Integer numBoxInt = Boxing.boxInt(this.ihueSqAL.getRuleid());
            String title = this.ihueSqAL.getTitle();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
            String msg = this.ihueSqAL.getMsg();
            String ruleaction = this.ihueSqAL.getRuleaction();
            String str = this.zhrt;
            String shortdescription = this.ihueSqAL.getShortdescription();
            String recommendation = this.ihueSqAL.getRecommendation();
            String redirecturl = this.ihueSqAL.getRedirecturl();
            Intrinsics.checkNotNull(redirecturl);
            final Response response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, str, shortdescription, recommendation, redirecturl, this.ihueSqAL.getForceCloseTime(), this.ihueSqAL.getClearDataFlag(), null, this.ihueSqAL.getRuleMessage());
            String ruleaction2 = this.ihueSqAL.getRuleaction();
            Lazy lazy = tf9n8a5.KPH7ZX6.ivfTYNl;
            if (!Intrinsics.areEqual(ruleaction2, (String) lazy.getValue()) && !CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode()) && !CollectionsKt.contains(N5ObrQe.jN7PT, response.getVulnerabilityCode())) {
                HashMap map = MwFCYRl.aXYSYCVY;
                WK4bFH.eszJ2B0a().eLbhX59K(this.ihueSqAL);
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.xqdx76rP(response);
                }
            } else if (Intrinsics.areEqual(this.ihueSqAL.getRuleaction(), (String) lazy.getValue())) {
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                vulnerabilityCode.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                if (!copyOnWriteArrayList.contains(vulnerabilityCode)) {
                    copyOnWriteArrayList.add(vulnerabilityCode);
                }
                HashMap map2 = MwFCYRl.aXYSYCVY;
                WK4bFH.eszJ2B0a().eLbhX59K(this.ihueSqAL);
            } else if (!CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode()) && CollectionsKt.contains(N5ObrQe.jN7PT, response.getVulnerabilityCode())) {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 44) {
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    final String str2 = this.zhrt;
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.CkUmZ9
                        @Override // java.lang.Runnable
                        public final void run() {
                            QwG7ExJ.ihueSqAL(str2, response);
                        }
                    });
                } else if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 35) {
                    Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity2);
                    final String str3 = this.zhrt;
                    currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.Kb9URZ
                        @Override // java.lang.Runnable
                        public final void run() {
                            QwG7ExJ.zhrt(str3, response);
                        }
                    });
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            logUtil.error("ScanCore", ">>>>>>>>>>>> isFridaServerRunning: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
