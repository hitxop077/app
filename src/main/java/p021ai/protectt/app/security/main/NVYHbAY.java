package p021ai.protectt.app.security.main;

import Bu.BgOcqi;
import Bu.RNKsLmd;
import Z9.ANa7XE;
import Z9.Ic4QO;
import Z9.Ncz6mJ;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.DismissAlert;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p043ba.XbU7b;
import tf9n8a5.AliKj1I;
import tf9n8a5.HicDZW;
import tf9n8a5.O5Z56VT6;
import tf9n8a5.SFMiYa;
import tf9n8a5.ZQB7k;
import vu.MY3jR;
import vu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NVYHbAY {
    public static Ic4QO jy5Wq() {
        return N5ObrQe.b21f;
    }

    public static void qrcgs() {
        QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.osx7Pl0E(ZQB7k.ihueSqAL);
        try {
            Ncz6mJ.e13FQ6();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "unregisterAllCallBacks", e10.toString(), null, 4, null);
        }
        try {
            Context context = yDLVZ();
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            AtomicBoolean atomicBoolean = ANa7XE.aXYSYCVY;
            if (atomicBoolean.get()) {
                try {
                    context.unregisterReceiver(ANa7XE.eTQUrp);
                    atomicBoolean.set(false);
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e11.toString(), null, 4, null);
                }
            }
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            HicDZW.ivfTYNl(context, Ncz6mJ.mTWLV, HicDZW.eLbhX59K);
            Intrinsics.checkNotNullParameter(context, "context");
            HicDZW.ivfTYNl(context, Ncz6mJ.yxejkub, HicDZW.zDWsfFRp);
            Intrinsics.checkNotNullParameter(context, "context");
            HicDZW.ivfTYNl(context, XbU7b.aXYSYCVY, HicDZW.aXYSYCVY);
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "unregisterAllCallBacks", e12.toString(), null, 4, null);
        }
    }

    public static boolean xqdx76rP() {
        return N5ObrQe.zTQU;
    }

    public static Context yDLVZ() {
        Context context = N5ObrQe.lDX89;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
        return null;
    }

    public static YEvqLi zhrt() {
        return N5ObrQe.fih7CMk;
    }

    public final synchronized String ihueSqAL(String input, Context context, String flavor, boolean z10) {
        try {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flavor, "flavor");
            try {
                if (AliKj1I.eszJ2B0a == null) {
                    AliKj1I.eszJ2B0a = new AliKj1I();
                }
                AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
                Intrinsics.checkNotNull(aliKj1I);
                String strIvfTYNl = aliKj1I.ivfTYNl(input, context, flavor);
                if (strIvfTYNl.length() == 0) {
                    if (z10) {
                        return "e-001";
                    }
                    return ihueSqAL(input, context, flavor, true);
                }
                AliKj1I aliKj1I2 = AliKj1I.eszJ2B0a;
                Intrinsics.checkNotNull(aliKj1I2);
                aliKj1I2.getClass();
                String strMTWLV = AliKj1I.mTWLV(strIvfTYNl);
                if (((CharSequence) StringsKt.split$default((CharSequence) strMTWLV, new String[]{"|"}, false, 0, 6, (Object) null).get(1)).length() != 0) {
                    return strMTWLV;
                }
                if (z10) {
                    return "e-002";
                }
                return ihueSqAL(input, context, flavor, true);
            } catch (Exception unused) {
                return "e-003";
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void zhrt(int i10) {
        CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.vBdd;
        if (copyOnWriteArrayList.contains(Integer.valueOf(i10))) {
            return;
        }
        copyOnWriteArrayList.add(Integer.valueOf(i10));
        Rule rule = new Rule();
        rule.setRuleid(i10);
        rule.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        String str = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        rule.setSkipTimeStamp(str);
        ArrayList skipAlertResponse = N5ObrQe.wOqb;
        skipAlertResponse.add(rule);
        if (!skipAlertResponse.isEmpty()) {
            Intrinsics.checkNotNullParameter(skipAlertResponse, "skipAlertResponse");
            if (N5ObrQe.ewJcJR && N5ObrQe.fih7CMk != null) {
                Intrinsics.checkNotNullParameter(skipAlertResponse, "skipAlertResponse");
                MY3jR.ivfTYNl(skipAlertResponse);
            }
        }
        if (copyOnWriteArrayList.containsAll(N5ObrQe.weTnm)) {
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            ic4QO.fk0tr();
        }
    }

    public static void ihueSqAL() {
        try {
            Iterator it2 = N5ObrQe.jN7PT.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                DismissAlert dismissAlert = (DismissAlert) ic4QO.zDWsfFRp.get(Integer.valueOf(iIntValue));
                if (dismissAlert != null) {
                    AlertDialog vulnerabilityAlert = dismissAlert.getVulnerabilityAlert();
                    Intrinsics.checkNotNull(vulnerabilityAlert);
                    if (vulnerabilityAlert.isShowing()) {
                        AlertDialog vulnerabilityAlert2 = dismissAlert.getVulnerabilityAlert();
                        Intrinsics.checkNotNull(vulnerabilityAlert2);
                        vulnerabilityAlert2.dismiss();
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DismissAlertDialog", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    public static Response ihueSqAL(int i10) {
        Object next;
        Rule ruleGA0EO;
        try {
            if (N5ObrQe.ewJcJR) {
                if (N5ObrQe.b21f != null) {
                    ruleGA0EO = Ic4QO.gA0EO(i10);
                } else {
                    ruleGA0EO = null;
                }
            } else {
                List list = N5ObrQe.jSq7;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((Rule) next).getRuleid() != i10);
                    ruleGA0EO = (Rule) next;
                } else {
                    ruleGA0EO = null;
                }
            }
            if (ruleGA0EO == null || N5ObrQe.b21f == null) {
                return null;
            }
            return Ic4QO.aXYSYCVY(ruleGA0EO);
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        }
        return null;
    }

    public static void ihueSqAL(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            N5ObrQe.wIiYl++;
            ihueSqAL();
            qrcgs();
            try {
                IDClkQ0 iDClkQ0 = ANa7XE.eLbhX59K;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                NativeInteractor.INSTANCE.getthrdContl(1);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            }
            application.unregisterActivityLifecycleCallbacks(N5ObrQe.ex9atC);
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "unRegisterCallbackActivities", e11.toString(), null, 4, null);
        }
    }

    public static String ihueSqAL(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            String strAXYSYCVY = U9.MY3jR.aXYSYCVY(input + SFMiYa.dUI84());
            Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "getSha256Hash(...)");
            return strAXYSYCVY;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "getHashValueOfInpStr", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static void ihueSqAL(Application application, Context context) {
        if (application == null) {
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application == null) {
                throw new IllegalArgumentException("Either application or context must be provided");
            }
        }
        application.registerActivityLifecycleCallbacks(N5ObrQe.ex9atC);
        if (Build.VERSION.SDK_INT >= 29) {
            application.registerActivityLifecycleCallbacks(new BgOcqi(Fo9J.ihueSqAL, O3Ed.ihueSqAL, AppProtecttInteractor.INSTANCE.getAddRunningActivity()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ihueSqAL(ContinuationImpl continuationImpl) {
        RNKsLmd rNKsLmd;
        NVYHbAY nVYHbAY;
        AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack;
        if (continuationImpl instanceof RNKsLmd) {
            rNKsLmd = (RNKsLmd) continuationImpl;
            int i10 = rNKsLmd.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rNKsLmd.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                rNKsLmd = new RNKsLmd(this, continuationImpl);
            }
        } else {
            rNKsLmd = new RNKsLmd(this, continuationImpl);
        }
        Object obj = rNKsLmd.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rNKsLmd.jy5Wq;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                rNKsLmd.ihueSqAL = this;
                rNKsLmd.jy5Wq = 1;
                if (VX4rr.aXYSYCVY(2000L, rNKsLmd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nVYHbAY = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nVYHbAY = rNKsLmd.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            nVYHbAY.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            if (!copyOnWriteArrayList.isEmpty() && (vulnerabilityCallBack = N5ObrQe.geak) != null) {
                vulnerabilityCallBack.onVulnerabilityReceive(copyOnWriteArrayList);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PreScanError", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
