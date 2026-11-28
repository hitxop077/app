package p104db;

import V9.CuakH3s9;
import V9.D4KLUvX;
import Z9.ANa7XE;
import Z9.Ic4QO;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.DismissAlert;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p497q7.SFMiYa;
import xu.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;
    public final /* synthetic */ ItX6BnZf jy5Wq;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(String str, Rule rule, String str2, ItX6BnZf itX6BnZf, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
        this.zhrt = rule;
        this.yDLVZ = str2;
        this.jy5Wq = itX6BnZf;
    }

    public static final void ihueSqAL(Response response) {
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        ic4QO.d3penA(response);
    }

    public static final void jy5Wq(Response response) {
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.ax4dV(response);
    }

    public static final void yDLVZ(Response response) {
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.f4bPf(response);
    }

    public static final void zhrt(Response response) {
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.pv6OM(response);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bv3FS(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bv3FS) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AlertDialog vulnerabilityAlert;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (ANa7XE.sVizei().contains(this.ihueSqAL)) {
                Integer numBoxInt = Boxing.boxInt(this.zhrt.getRuleid());
                String title = this.zhrt.getTitle();
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                String strBJd1xA = Ncz6mJ.bJd1xA(contextYDLVZ, nativeInteractor.str9());
                String msg = this.zhrt.getMsg();
                String ruleaction = this.zhrt.getRuleaction();
                String str = this.ihueSqAL;
                String shortdescription = this.zhrt.getShortdescription();
                String recommendation = this.zhrt.getRecommendation();
                String redirecturl = this.zhrt.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl);
                final Response response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, str, shortdescription, recommendation, redirecturl, this.zhrt.getForceCloseTime(), this.zhrt.getClearDataFlag(), null, this.zhrt.getRuleMessage());
                if (ANa7XE.pGHyP()) {
                    if (Intrinsics.areEqual(this.yDLVZ, "SecondScreen") && Intrinsics.areEqual(this.zhrt.getRuleaction(), nativeInteractor.str36())) {
                        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity);
                        currentActivity.runOnUiThread(new Runnable() { // from class: db.XbU7b
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bv3FS.zhrt(response);
                            }
                        });
                    } else if (Intrinsics.areEqual(this.yDLVZ, "SecondScreen") && Intrinsics.areEqual(this.zhrt.getRuleaction(), nativeInteractor.str37())) {
                        Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity2);
                        currentActivity2.runOnUiThread(new Runnable() { // from class: db.W7Cnq5
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bv3FS.yDLVZ(response);
                            }
                        });
                    } else if (Intrinsics.areEqual(this.yDLVZ, "SecondScreen") && Intrinsics.areEqual(this.zhrt.getRuleaction(), nativeInteractor.str308())) {
                        Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity3);
                        currentActivity3.runOnUiThread(new Runnable() { // from class: db.GU39Hcg
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bv3FS.jy5Wq(response);
                            }
                        });
                    }
                } else if (Intrinsics.areEqual(this.yDLVZ, "SecondScreen") && !ItX6BnZf.osx7Pl0E) {
                    ItX6BnZf.osx7Pl0E = true;
                    Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity4);
                    currentActivity4.runOnUiThread(new Runnable() { // from class: db.N1vNRFSd
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bv3FS.ihueSqAL(response);
                        }
                    });
                }
                ItX6BnZf itX6BnZf = this.jy5Wq;
                Rule rule = this.zhrt;
                String str2 = this.ihueSqAL;
                ItX6BnZf itX6BnZf2 = ItX6BnZf.zDWsfFRp;
                itX6BnZf.ivfTYNl(rule, str2);
            } else if (ANa7XE.pGHyP()) {
                N1vNRFSd n1vNRFSd = CuakH3s9.akPTh9t;
                Intrinsics.checkNotNull(n1vNRFSd);
                ArrayList arrayList = n1vNRFSd.fdmP9GD;
                if (arrayList.contains(this.ihueSqAL)) {
                    arrayList.remove(this.ihueSqAL);
                    AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                    Activity currentActivity5 = companion.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity5);
                    currentActivity5.runOnUiThread(new Runnable() { // from class: db.JQAVH
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bv3FS.zhrt();
                        }
                    });
                    if (arrayList.isEmpty()) {
                        Integer numBoxInt2 = Boxing.boxInt(this.zhrt.getRuleid());
                        String title2 = this.zhrt.getTitle();
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        String strBJd1xA2 = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
                        String msg2 = this.zhrt.getMsg();
                        String ruleaction2 = this.zhrt.getRuleaction();
                        String str3 = this.ihueSqAL;
                        String shortdescription2 = this.zhrt.getShortdescription();
                        String recommendation2 = this.zhrt.getRecommendation();
                        String redirecturl2 = this.zhrt.getRedirecturl();
                        Intrinsics.checkNotNull(redirecturl2);
                        Response response2 = new Response(numBoxInt2, title2, strBJd1xA2, msg2, ruleaction2, str3, shortdescription2, recommendation2, redirecturl2, this.zhrt.getForceCloseTime(), this.zhrt.getClearDataFlag(), null, this.zhrt.getRuleMessage());
                        Activity currentActivity6 = companion.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity6);
                        final Rule rule2 = this.zhrt;
                        currentActivity6.runOnUiThread(new Runnable() { // from class: db.Lx1jI
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bv3FS.ihueSqAL(rule2);
                            }
                        });
                        Ic4QO ic4QO = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO);
                        ic4QO.getClass();
                        Ic4QO.jdF33N(response2);
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                    }
                }
            } else {
                Ic4QO ic4QO2 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO2);
                N1vNRFSd n1vNRFSd2 = ic4QO2.oZ7qYn;
                Intrinsics.checkNotNull(n1vNRFSd2);
                ArrayList arrayList2 = n1vNRFSd2.fdmP9GD;
                if (arrayList2.contains(this.ihueSqAL)) {
                    arrayList2.remove(this.ihueSqAL);
                    Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity7);
                    currentActivity7.runOnUiThread(new Runnable() { // from class: db.HicDZW
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bv3FS.ihueSqAL();
                        }
                    });
                    if (arrayList2.isEmpty()) {
                        Ic4QO ic4QO3 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO3);
                        if (ic4QO3.zDWsfFRp != null) {
                            Ic4QO ic4QO4 = N5ObrQe.b21f;
                            Intrinsics.checkNotNull(ic4QO4);
                            if (ic4QO4.zDWsfFRp.containsKey(Boxing.boxInt(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY))) {
                                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                                if (copyOnWriteArrayList.contains(Boxing.boxInt(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY))) {
                                    copyOnWriteArrayList.remove(Boxing.boxInt(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY));
                                }
                                N5ObrQe.qrcgs--;
                                Ic4QO ic4QO5 = N5ObrQe.b21f;
                                Intrinsics.checkNotNull(ic4QO5);
                                DismissAlert dismissAlert = (DismissAlert) ic4QO5.zDWsfFRp.get(Boxing.boxInt(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY));
                                if (dismissAlert != null && (vulnerabilityAlert = dismissAlert.getVulnerabilityAlert()) != null) {
                                    vulnerabilityAlert.dismiss();
                                }
                                Ic4QO ic4QO6 = N5ObrQe.b21f;
                                Intrinsics.checkNotNull(ic4QO6);
                                ic4QO6.zDWsfFRp.remove(Boxing.boxInt(SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY));
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL() {
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        N1vNRFSd n1vNRFSd = ic4QO.oZ7qYn;
        Intrinsics.checkNotNull(n1vNRFSd);
        n1vNRFSd.notifyDataSetChanged();
    }

    public static final void zhrt() {
        N1vNRFSd n1vNRFSd = CuakH3s9.akPTh9t;
        Intrinsics.checkNotNull(n1vNRFSd);
        n1vNRFSd.notifyDataSetChanged();
    }

    public static final void ihueSqAL(Rule rule) {
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = CuakH3s9.eLbhX59K;
            D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }
}
