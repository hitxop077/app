package Z9;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Process;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.DismissAlert;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ic4QO {
    public final Integer aXYSYCVY;
    public xu.N1vNRFSd bsO5Vo;
    public boolean dUI84;
    public final Integer eszJ2B0a;
    public xu.N1vNRFSd jAM6dcNA;
    public xu.N1vNRFSd mTWLV;
    public xu.N1vNRFSd n84TFkA9;
    public xu.N1vNRFSd oZ7qYn;
    public xu.N1vNRFSd oyaOvpOs;
    public xu.N1vNRFSd q1ORKN;
    public xu.N1vNRFSd qLLw0g;
    public xu.N1vNRFSd rJCQt16;
    public xu.N1vNRFSd rjljd6i;
    public xu.N1vNRFSd rtsRj;
    public xu.N1vNRFSd sMxPLer;
    public xu.N1vNRFSd uTIfLNK0;
    public xu.N1vNRFSd uYRSwDm;
    public xu.N1vNRFSd yxejkub;
    public xu.N1vNRFSd zPJpxWz;
    public final ArrayList eLbhX59K = new ArrayList();
    public final HashMap zDWsfFRp = new HashMap();
    public final HashMap ivfTYNl = new HashMap();
    public final HashMap osx7Pl0E = new HashMap();
    public final Set c1pvtY = SetsKt.setOf((Object[]) new Integer[]{30, 25, 24, 41, 44, 233, 31, 35, 43, 204, 223, 11, 46, 6, Integer.valueOf(CJRConstants.KEY_ENTER_PASSCODE_FOR_SAVING_ACCOUNT), 1033, 1076, 1032, 1075, 1031, 1074, 10, 1037, 1077, 1038, 1039, 1040, 1041, 1061, 1103});

    public Ic4QO(int i10, int i11) {
        this.eszJ2B0a = Integer.valueOf(i10);
        this.aXYSYCVY = Integer.valueOf(i11);
    }

    public static Response aXYSYCVY(Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        Integer numValueOf = Integer.valueOf(ruleObject.getRuleid());
        String title = ruleObject.getTitle();
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
        String msg = ruleObject.getMsg();
        String ruleaction = ruleObject.getRuleaction();
        String shortdescription = ruleObject.getShortdescription();
        Intrinsics.checkNotNull(shortdescription);
        String recommendation = ruleObject.getRecommendation();
        Intrinsics.checkNotNull(recommendation);
        String redirecturl = ruleObject.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl);
        return new Response(numValueOf, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, ruleObject.getForceCloseTime(), ruleObject.getClearDataFlag(), null, ruleObject.getRuleMessage());
    }

    public static final void bsO5Vo(CheckBox checkBoxForceAccept, Response response, AlertDialog mBuilder, View view) {
        Intrinsics.checkNotNullParameter(checkBoxForceAccept, "$checkBoxForceAccept");
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(mBuilder, "$mBuilder");
        if (checkBoxForceAccept.getVisibility() == 0 && !checkBoxForceAccept.isChecked()) {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (companion.getCurrentActivity() != null) {
                Activity currentActivity = companion.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                final String str = "Please accept the risk to continue";
                currentActivity.runOnUiThread(new Runnable() { // from class: Z9.Xz7dCg
                    @Override // java.lang.Runnable
                    public final void run() {
                        Ic4QO.f4bPf(str);
                    }
                });
                return;
            }
            return;
        }
        AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
        if (eventNotified != null) {
            eventNotified.userActionForEvent("SKIPPED", response);
        }
        N5ObrQe.qrcgs--;
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        NVYHbAY.zhrt(vulnerabilityCode.intValue());
        mBuilder.dismiss();
    }

    public static void dUI84(Ic4QO ic4QO, int i10) {
        ic4QO.getClass();
        try {
            if (tf9n8a5.O5Z56VT6.zPJpxWz().zhrt) {
                try {
                    String strEszJ2B0a = p164fa.AAnYcst.eszJ2B0a();
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    nativeInteractor.setCloseRuleResultAESKey(strEszJ2B0a);
                    ChannelDetails channelDetails = N5ObrQe.sf5h;
                    nativeInteractor.setCloseRuleResultRsaKey(p164fa.AAnYcst.eLbhX59K(strEszJ2B0a, p164fa.AAnYcst.osx7Pl0E(channelDetails != null ? channelDetails.getPublickey() : null)));
                    zu.AL02fFI aL02fFI = N5ObrQe.hVQe;
                    if (aL02fFI != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new zu.LNd998w(null, i10, aL02fFI, null), 2, null);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
                    return;
                }
                LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e.toString(), null, 4, null);
            }
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e11.toString(), null, 4, null);
        }
    }

    public static final androidx.core.view.HTDmd eLbhX59K(View view, androidx.core.view.HTDmd hTDmd) {
        view.setPadding(0, 0, 0, hTDmd.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn()).zDWsfFRp);
        return hTDmd;
    }

    public static final void eTQUrp() {
        BottomSheetDialog bottomSheetDialog = V9.CuakH3s9.ivfTYNl;
        if (bottomSheetDialog != null) {
            Intrinsics.checkNotNull(bottomSheetDialog);
            if (bottomSheetDialog.isShowing()) {
                BottomSheetDialog bottomSheetDialog2 = V9.CuakH3s9.ivfTYNl;
                Intrinsics.checkNotNull(bottomSheetDialog2);
                bottomSheetDialog2.cancel();
            }
        }
    }

    public static final void egsKh() {
        V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.qCP0O();
    }

    public static Response eszJ2B0a(int i10) {
        Rule ruleGA0EO = gA0EO(i10);
        Intrinsics.checkNotNull(ruleGA0EO);
        Integer numValueOf = Integer.valueOf(ruleGA0EO.getRuleid());
        String title = ruleGA0EO.getTitle();
        String msg = ruleGA0EO.getMsg();
        String ruleaction = ruleGA0EO.getRuleaction();
        String shortdescription = ruleGA0EO.getShortdescription();
        Intrinsics.checkNotNull(shortdescription);
        String recommendation = ruleGA0EO.getRecommendation();
        Intrinsics.checkNotNull(recommendation);
        String redirecturl = ruleGA0EO.getRedirecturl();
        Intrinsics.checkNotNull(redirecturl);
        return new Response(numValueOf, title, "UNSAFE", msg, ruleaction, shortdescription, recommendation, redirecturl, ruleGA0EO.getForceCloseTime(), ruleGA0EO.getClearDataFlag(), null, ruleGA0EO.getRuleMessage());
    }

    public static final void f4bPf(String msg) {
        Intrinsics.checkNotNullParameter(msg, "$msg");
        Toast.makeText(AppProtecttInteractor.INSTANCE.getCurrentActivity(), msg, 0).show();
    }

    public static Rule gA0EO(int i10) {
        Rule rule;
        Object next;
        Object next2;
        int i11 = 0;
        try {
            if (pu.MY3jR.eLbhX59K == null) {
                pu.MY3jR.eLbhX59K = new pu.MY3jR();
            }
            pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.getClass();
            try {
                if (mY3jR.eszJ2B0a.isEmpty()) {
                    mY3jR.aXYSYCVY();
                }
                rule = (Rule) mY3jR.eszJ2B0a.get(Integer.valueOf(i10));
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "SharePrefSingleton", e10.toString(), null, 4, null);
                rule = null;
            }
            if (rule != null) {
                return rule;
            }
            LogUtil.INSTANCE.getClass();
            if (i10 == 39) {
                List list = N5ObrQe.jSq7;
                if (list == null) {
                    return null;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    if (((Rule) next).getRuleid() == i10) {
                        return (Rule) next;
                    }
                }
                next = null;
                return (Rule) next;
            }
            if (i10 == 1010) {
                List list2 = N5ObrQe.jSq7;
                if (list2 == null) {
                    return null;
                }
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    next2 = it3.next();
                    if (((Rule) next2).getRuleid() == 1010) {
                        return (Rule) next2;
                    }
                }
                next2 = null;
                return (Rule) next2;
            }
            if (i10 != 10 && i10 != 17 && i10 != 47 && i10 != 207 && i10 != 219 && i10 != 235 && i10 != 250) {
                return null;
            }
            ArrayList arrayList = L6ItbIS.aXYSYCVY;
            if (arrayList.isEmpty()) {
                return null;
            }
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                Rule rule2 = (Rule) obj;
                if (rule2.getRuleid() == i10) {
                    return rule2;
                }
            }
            return null;
        } catch (Exception e11) {
            LogUtil.INSTANCE.error("ScanAlerts", i10 + ">>>>>>>>>>>> getSingleRuleFormDB: Error: " + e11, e11);
            if (i10 != 10 && i10 != 17 && i10 != 47 && i10 != 207 && i10 != 219 && i10 != 235 && i10 != 250) {
                return null;
            }
            ArrayList arrayList2 = L6ItbIS.aXYSYCVY;
            if (arrayList2.isEmpty()) {
                return null;
            }
            int size2 = arrayList2.size();
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                Rule rule3 = (Rule) obj2;
                if (rule3.getRuleid() == i10) {
                    return rule3;
                }
            }
            return null;
        }
    }

    public static final void jAM6dcNA(Button btnBlock, int i10, Response response, Ic4QO this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(btnBlock, "$btnBlock");
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new Mxizm49z(btnBlock, btnBlock.getText(), response, this$0, i10).start();
    }

    public static void jdF33N(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            ArrayList arrayList = V9.CuakH3s9.pGHyP;
            if (CollectionsKt.contains(arrayList, response.getVulnerabilityCode())) {
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                arrayList.remove(vulnerabilityCode);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            if (CollectionsKt.contains(copyOnWriteArrayList, response.getVulnerabilityCode())) {
                TypeIntrinsics.asMutableCollection(copyOnWriteArrayList).remove(response.getVulnerabilityCode());
                HashMap map = KeEzd6Yp.ivfTYNl;
                if (!map.containsKey(response.getVulnerabilityCode())) {
                    V9.IDClkQ0.eszJ2B0a(response, V9.CuakH3s9.zPJpxWz);
                }
                if (map.containsKey(response.getVulnerabilityCode()) && Intrinsics.areEqual(response.getVulnerabilityActionRequired(), NativeInteractor.INSTANCE.str37())) {
                    V9.IDClkQ0.eszJ2B0a(response, V9.CuakH3s9.zPJpxWz);
                }
                ArrayList arrayList2 = V9.CuakH3s9.qLLw0g;
                if (CollectionsKt.contains(arrayList2, response.getVulnerabilityCode())) {
                    TypeIntrinsics.asMutableCollection(arrayList2).remove(response.getVulnerabilityCode());
                }
                ArrayList arrayList3 = N5ObrQe.gDixC;
                if (CollectionsKt.contains(arrayList3, response.getVulnerabilityCode())) {
                    TypeIntrinsics.asMutableCollection(arrayList3).remove(response.getVulnerabilityCode());
                    V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
                    Intrinsics.checkNotNull(cuakH3s9);
                    cuakH3s9.gOqrBax(response);
                }
            }
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Integer vulnerabilityCode2 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode2);
            Ncz6mJ.rtsRj(vulnerabilityCode2.intValue());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public static final boolean mK94T(Ref.BooleanRef isRealTouchActive, Ic4QO this$0, AlertDialog mBuilder, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(isRealTouchActive, "$isRealTouchActive");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(mBuilder, "$mBuilder");
        boolean z10 = motionEvent.getToolType(0) != 0;
        int action = motionEvent.getAction();
        if (action == 0) {
            isRealTouchActive.element = z10;
        } else if (action == 1 || action == 3) {
            isRealTouchActive.element = false;
        }
        if (z10) {
            return false;
        }
        this$0.getClass();
        rJCQt16(mBuilder);
        return true;
    }

    public static void mTWLV(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.runOnUiThread(new Runnable() { // from class: Z9.O4dWSEah
            @Override // java.lang.Runnable
            public final void run() {
                Ic4QO.eTQUrp();
            }
        });
    }

    public static final void n84TFkA9(Button btnIgnore, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(btnIgnore, "$btnIgnore");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        if (z10) {
            androidx.core.view.B7egvu.asrpyB(btnIgnore, ColorStateList.valueOf(Color.parseColor("#074cab")));
        } else {
            androidx.core.view.B7egvu.asrpyB(btnIgnore, ColorStateList.valueOf(Color.parseColor("#e8f6ff")));
        }
    }

    public static void nyeBEo(int i10) {
        if (i10 == 228) {
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.finish();
            Process.killProcess(Process.myPid());
        }
    }

    public static final void oZ7qYn(Ic4QO this$0, Response response, AlertDialog mBuilder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(mBuilder, "$mBuilder");
        LogUtil logUtil = LogUtil.INSTANCE;
        this$0.getClass();
        response.getVulnerabilityCode();
        response.getClearDataFlag();
        logUtil.getClass();
        AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
        if (eventNotified != null) {
            eventNotified.userActionForEvent("BLOCKED", response);
        }
        if (!response.getClearDataFlag()) {
            rJCQt16(mBuilder);
            return;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
    }

    public static void osx7Pl0E(int i10, Response response, Rule rule) {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            response.getVulnerabilityActionRequired();
            rule.getRuleaction();
            logUtil.getClass();
            V9.CuakH3s9.zgyCN88q = null;
            BottomSheetDialog bottomSheetDialog = V9.CuakH3s9.dUI84;
            if (bottomSheetDialog != null) {
                Intrinsics.checkNotNull(bottomSheetDialog);
                if (bottomSheetDialog.isShowing()) {
                    BottomSheetDialog bottomSheetDialog2 = V9.CuakH3s9.dUI84;
                    Intrinsics.checkNotNull(bottomSheetDialog2);
                    bottomSheetDialog2.dismiss();
                    Integer vulnerabilityCode = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode);
                    vulnerabilityCode.getClass();
                    ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
                    if (arrayList.contains(vulnerabilityCode)) {
                        arrayList.remove(vulnerabilityCode);
                    }
                }
            }
            if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str36())) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                int ruleid = rule.getRuleid();
                ArrayList arrayList2 = N5ObrQe.gDixC;
                if (!arrayList2.contains(Integer.valueOf(ruleid))) {
                    arrayList2.add(Integer.valueOf(ruleid));
                }
            } else {
                zDWsfFRp();
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.runOnUiThread(new Runnable() { // from class: Z9.SSStvurU
                @Override // java.lang.Runnable
                public final void run() {
                    Ic4QO.egsKh();
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public static final void q1ORKN(Response response, Ic4QO this$0, View view) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        nativeInteractor.doStr497(NVYHbAY.yDLVZ(), nativeInteractor.ps(19) + response.getVulnerabilityCode());
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        int iIntValue = vulnerabilityCode.intValue();
        this$0.getClass();
        nyeBEo(iIntValue);
    }

    public static final void qLLw0g(Response response, Ic4QO this$0) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!ANa7XE.pGHyP()) {
            Ic4QO ic4QO = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO);
            if (ic4QO.oZ7qYn == null) {
                return;
            }
            Ic4QO ic4QO2 = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO2);
            xu.N1vNRFSd n1vNRFSd = ic4QO2.oZ7qYn;
            Intrinsics.checkNotNull(n1vNRFSd);
            if (CollectionsKt.contains(n1vNRFSd.fdmP9GD, response.getBlockListApp())) {
                return;
            }
            String blockListApp = response.getBlockListApp();
            Intrinsics.checkNotNull(blockListApp);
            this$0.eImdmIyv(blockListApp);
            Ic4QO ic4QO3 = N5ObrQe.b21f;
            Intrinsics.checkNotNull(ic4QO3);
            xu.N1vNRFSd n1vNRFSd2 = ic4QO3.oZ7qYn;
            Intrinsics.checkNotNull(n1vNRFSd2);
            n1vNRFSd2.notifyDataSetChanged();
            return;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        response.getBlockListApp();
        logUtil.getClass();
        xu.N1vNRFSd n1vNRFSd3 = V9.CuakH3s9.akPTh9t;
        if (n1vNRFSd3 == null) {
            ArrayList arrayList = V9.CuakH3s9.rCZ0V;
            Objects.toString(arrayList);
            if (CollectionsKt.contains(arrayList, response.getBlockListApp())) {
                return;
            }
            String blockListApp2 = response.getBlockListApp();
            Intrinsics.checkNotNull(blockListApp2);
            arrayList.add(blockListApp2);
            return;
        }
        Intrinsics.checkNotNull(n1vNRFSd3);
        ArrayList arrayList2 = n1vNRFSd3.fdmP9GD;
        if (CollectionsKt.contains(arrayList2, response.getBlockListApp())) {
            return;
        }
        Objects.toString(arrayList2);
        String blockListApp3 = response.getBlockListApp();
        Intrinsics.checkNotNull(blockListApp3);
        V9.D4KLUvX.aXYSYCVY(blockListApp3);
        xu.N1vNRFSd n1vNRFSd4 = V9.CuakH3s9.akPTh9t;
        Intrinsics.checkNotNull(n1vNRFSd4);
        n1vNRFSd4.notifyDataSetChanged();
    }

    public static void rJCQt16(AlertDialog alertDialog) {
        List<ActivityManager.AppTask> appTasks;
        try {
            N5ObrQe.qrcgs--;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            Iterator<Activity> it2 = AppProtecttInteractor.INSTANCE.getAddRunningActivity().iterator();
            while (it2.hasNext()) {
                it2.next().finish();
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Object systemService = currentActivity != null ? currentActivity.getSystemService("activity") : null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                Iterator<T> it3 = appTasks.iterator();
                while (it3.hasNext()) {
                    ((ActivityManager.AppTask) it3.next()).finishAndRemoveTask();
                }
            }
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public static final void rjljd6i(Ic4QO this$0, Response response, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "$response");
        try {
            StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
            if (stackTraceElement != null) {
                stackTraceElement.getClassName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getMethodName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getFileName();
            }
            if (stackTraceElement != null) {
                stackTraceElement.getLineNumber();
            }
            ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
        } catch (Throwable unused) {
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        nativeInteractor.dotoast496(NVYHbAY.yDLVZ(), nativeInteractor.ps(53));
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        int iIntValue = vulnerabilityCode.intValue();
        this$0.getClass();
        nyeBEo(iIntValue);
    }

    public static void sMxPLer(TextView textView, String str) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier(str, "string", NVYHbAY.yDLVZ().getPackageName());
        if (identifier != 0) {
            textView.setText(textView.getContext().getString(identifier));
        }
    }

    public static final void uTIfLNK0(Response response, AlertDialog mBuilder, Ic4QO this$0) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(mBuilder, "$mBuilder");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 215) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(mBuilder);
            logUtil.getClass();
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        Activity currentActivity2 = companion.getCurrentActivity();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(currentActivity2);
        LogUtil.error$default(logUtil2, "AlertActivity", sb2.toString(), null, 4, null);
        mBuilder.show();
        if (mBuilder.isShowing()) {
            return;
        }
        this$0.getClass();
        rJCQt16(mBuilder);
    }

    public static final void uYRSwDm(Response response, View view, View view2) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(view, "$view");
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        int iIntValue = vulnerabilityCode != null ? vulnerabilityCode.intValue() : -1;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intent intentEszJ2B0a = tf9n8a5.ZKBAd.eszJ2B0a(iIntValue, NVYHbAY.yDLVZ());
        if (intentEszJ2B0a == null) {
            intentEszJ2B0a = new Intent();
        }
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (intentEszJ2B0a.resolveActivity(currentActivity.getPackageManager()) == null) {
            LogUtil.INSTANCE.getClass();
            view.setVisibility(8);
        } else {
            Activity currentActivity2 = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity2);
            currentActivity2.startActivity(intentEszJ2B0a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00a7 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:2:0x0000, B:7:0x000f, B:12:0x001e, B:17:0x002d, B:22:0x003c, B:27:0x004b, B:32:0x005a, B:37:0x0069, B:42:0x0077, B:47:0x0086, B:53:0x0096, B:55:0x00b6, B:50:0x008d, B:54:0x00a7, B:45:0x007e, B:40:0x0070, B:35:0x0061, B:30:0x0052, B:25:0x0043, B:20:0x0034, B:15:0x0025, B:10:0x0016, B:5:0x0007), top: B:60:0x0000 }] */
    public static void yxejkub(final Response response, final TextView textView) {
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 30) {
                LogUtil logUtil = LogUtil.INSTANCE;
                response.getVulnerabilityCode();
                response.getVulnerabilityTitle();
                logUtil.getClass();
                textView.setVisibility(0);
            } else {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 44) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    response.getVulnerabilityCode();
                    response.getVulnerabilityTitle();
                    logUtil2.getClass();
                    textView.setVisibility(0);
                } else {
                    Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                    if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 25) {
                        LogUtil logUtil3 = LogUtil.INSTANCE;
                        response.getVulnerabilityCode();
                        response.getVulnerabilityTitle();
                        logUtil3.getClass();
                        textView.setVisibility(0);
                    } else {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 41) {
                            LogUtil logUtil4 = LogUtil.INSTANCE;
                            response.getVulnerabilityCode();
                            response.getVulnerabilityTitle();
                            logUtil4.getClass();
                            textView.setVisibility(0);
                        } else {
                            Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                            if (vulnerabilityCode5 != null && vulnerabilityCode5.intValue() == 31) {
                                LogUtil logUtil5 = LogUtil.INSTANCE;
                                response.getVulnerabilityCode();
                                response.getVulnerabilityTitle();
                                logUtil5.getClass();
                                textView.setVisibility(0);
                            } else {
                                Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                if (vulnerabilityCode6 != null && vulnerabilityCode6.intValue() == 24) {
                                    LogUtil logUtil6 = LogUtil.INSTANCE;
                                    response.getVulnerabilityCode();
                                    response.getVulnerabilityTitle();
                                    logUtil6.getClass();
                                    textView.setVisibility(0);
                                } else {
                                    Integer vulnerabilityCode7 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode7 != null && vulnerabilityCode7.intValue() == 35) {
                                        LogUtil logUtil7 = LogUtil.INSTANCE;
                                        response.getVulnerabilityCode();
                                        response.getVulnerabilityTitle();
                                        logUtil7.getClass();
                                        textView.setVisibility(0);
                                    } else {
                                        Integer vulnerabilityCode8 = response.getVulnerabilityCode();
                                        if (vulnerabilityCode8 != null && vulnerabilityCode8.intValue() == 5) {
                                            LogUtil logUtil8 = LogUtil.INSTANCE;
                                            response.getVulnerabilityCode();
                                            response.getVulnerabilityTitle();
                                            logUtil8.getClass();
                                            textView.setVisibility(0);
                                        } else {
                                            Integer vulnerabilityCode9 = response.getVulnerabilityCode();
                                            if (vulnerabilityCode9 != null && vulnerabilityCode9.intValue() == 217) {
                                                LogUtil logUtil9 = LogUtil.INSTANCE;
                                                response.getVulnerabilityCode();
                                                response.getVulnerabilityTitle();
                                                logUtil9.getClass();
                                                textView.setVisibility(0);
                                            } else {
                                                Integer vulnerabilityCode10 = response.getVulnerabilityCode();
                                                if (vulnerabilityCode10 != null && vulnerabilityCode10.intValue() == 11) {
                                                    LogUtil logUtil10 = LogUtil.INSTANCE;
                                                    response.getVulnerabilityCode();
                                                    response.getVulnerabilityTitle();
                                                    logUtil10.getClass();
                                                    textView.setVisibility(0);
                                                } else {
                                                    LogUtil logUtil11 = LogUtil.INSTANCE;
                                                    response.getVulnerabilityCode();
                                                    response.getVulnerabilityTitle();
                                                    logUtil11.getClass();
                                                    textView.setVisibility(8);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: Z9.Kzoay5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ic4QO.uYRSwDm(response, textView, view);
                }
            });
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanAlerts", "ERROR" + e10, e10);
        }
    }

    public static void zDWsfFRp() {
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            Objects.toString(copyOnWriteArrayList);
            logUtil.getClass();
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                List list = N5ObrQe.wPAy;
                Rule rule = null;
                Object obj = null;
                if (list != null) {
                    for (Object obj2 : list) {
                        if (((Rule) obj2).getRuleid() == iIntValue) {
                            obj = obj2;
                            break;
                        }
                    }
                    rule = (Rule) obj;
                }
                if (rule != null && Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
                    ArrayList arrayList = V9.CuakH3s9.pGHyP;
                    if (!arrayList.contains(Integer.valueOf(rule.getRuleid()))) {
                        arrayList.add(Integer.valueOf(rule.getRuleid()));
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public static void zPJpxWz(Response response) {
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            Rule ruleGA0EO = gA0EO(vulnerabilityCode.intValue());
            String ruleaction = ruleGA0EO != null ? ruleGA0EO.getRuleaction() : null;
            if (ruleaction == null || Intrinsics.areEqual(response.getVulnerabilityActionRequired(), ruleaction)) {
                return;
            }
            response.getVulnerabilityCode();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context context = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(context, "context");
            tf9n8a5.B7egvu.eszJ2B0a();
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanAlerts", e10.toString(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:243:0x077a A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:2:0x0000, B:11:0x003e, B:16:0x004d, B:22:0x005e, B:34:0x00d1, B:46:0x0144, B:57:0x019d, B:68:0x01f6, B:80:0x0255, B:92:0x02b4, B:103:0x030b, B:114:0x0364, B:125:0x03bd, B:136:0x0416, B:147:0x046f, B:158:0x04c8, B:169:0x0521, B:180:0x057a, B:192:0x05d7, B:204:0x0634, B:216:0x0691, B:227:0x06e8, B:245:0x07a2, B:230:0x06f0, B:232:0x06f8, B:234:0x0713, B:235:0x0723, B:237:0x0729, B:239:0x0740, B:240:0x074d, B:219:0x0698, B:221:0x06a0, B:223:0x06af, B:225:0x06c6, B:226:0x06d3, B:207:0x063b, B:209:0x0643, B:210:0x0654, B:212:0x065a, B:214:0x066f, B:215:0x067c, B:195:0x05de, B:197:0x05e6, B:198:0x05f7, B:200:0x05fd, B:202:0x0612, B:203:0x061f, B:183:0x0581, B:185:0x0589, B:186:0x059a, B:188:0x05a0, B:190:0x05b5, B:191:0x05c2, B:172:0x0528, B:174:0x0530, B:176:0x0541, B:178:0x0558, B:179:0x0565, B:161:0x04cf, B:163:0x04d7, B:165:0x04e8, B:167:0x04ff, B:168:0x050c, B:150:0x0476, B:152:0x047e, B:154:0x048f, B:156:0x04a6, B:157:0x04b3, B:139:0x041d, B:141:0x0425, B:143:0x0436, B:145:0x044d, B:146:0x045a, B:128:0x03c4, B:130:0x03cc, B:132:0x03dd, B:134:0x03f4, B:135:0x0401, B:117:0x036b, B:119:0x0373, B:121:0x0384, B:123:0x039b, B:124:0x03a8, B:106:0x0312, B:108:0x031a, B:110:0x032b, B:112:0x0342, B:113:0x034f, B:95:0x02bb, B:97:0x02c3, B:99:0x02d2, B:101:0x02e9, B:102:0x02f6, B:83:0x025c, B:85:0x0264, B:86:0x0277, B:88:0x027d, B:90:0x0292, B:91:0x029f, B:71:0x01fd, B:73:0x0205, B:74:0x0218, B:76:0x021e, B:78:0x0233, B:79:0x0240, B:60:0x01a4, B:62:0x01ac, B:64:0x01bd, B:66:0x01d4, B:67:0x01e1, B:49:0x014c, B:51:0x0153, B:53:0x0164, B:55:0x017b, B:56:0x0188, B:37:0x00d8, B:39:0x00e0, B:40:0x0107, B:42:0x010d, B:44:0x0122, B:45:0x012f, B:25:0x0065, B:27:0x006d, B:28:0x0094, B:30:0x009a, B:32:0x00af, B:33:0x00bc, B:19:0x0054, B:241:0x0762, B:243:0x077a, B:244:0x078d, B:14:0x0045, B:5:0x0007, B:7:0x000f), top: B:249:0x0000 }] */
    public final void c1pvtY(RecyclerView recyclerView, Response response, AlertDialog alertDialog, Button button, Button button2, CheckBox checkBox) {
        xu.N1vNRFSd n1vNRFSd;
        try {
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 215) {
                this.oZ7qYn = new xu.N1vNRFSd(response);
                String blockListApp = response.getBlockListApp();
                Intrinsics.checkNotNull(blockListApp);
                eImdmIyv(blockListApp);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                recyclerView.setAdapter(this.oZ7qYn);
            } else {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                if (vulnerabilityCode2 != null && vulnerabilityCode2.intValue() == 12) {
                    n1vNRFSd = new xu.N1vNRFSd(response);
                    this.rjljd6i = n1vNRFSd;
                    Intrinsics.checkNotNull(n1vNRFSd);
                    if (!CollectionsKt.contains(n1vNRFSd.rjljd6i(), response.getBlockListApp())) {
                        xu.N1vNRFSd n1vNRFSd2 = this.rjljd6i;
                        Intrinsics.checkNotNull(n1vNRFSd2);
                        ArrayList arrayListRjljd6i = n1vNRFSd2.rjljd6i();
                        String blockListApp2 = response.getBlockListApp();
                        Intrinsics.checkNotNull(blockListApp2);
                        arrayListRjljd6i.add(blockListApp2);
                    }
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                    recyclerView.setAdapter(this.rjljd6i);
                } else {
                    Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                    if (vulnerabilityCode3 != null && vulnerabilityCode3.intValue() == 1089) {
                        n1vNRFSd = new xu.N1vNRFSd(response);
                        this.rjljd6i = n1vNRFSd;
                        Intrinsics.checkNotNull(n1vNRFSd);
                        if (!CollectionsKt.contains(n1vNRFSd.rjljd6i(), response.getBlockListApp())) {
                            xu.N1vNRFSd n1vNRFSd3 = this.rjljd6i;
                            Intrinsics.checkNotNull(n1vNRFSd3);
                            ArrayList arrayListRjljd6i2 = n1vNRFSd3.rjljd6i();
                            String blockListApp3 = response.getBlockListApp();
                            Intrinsics.checkNotNull(blockListApp3);
                            arrayListRjljd6i2.add(blockListApp3);
                        }
                        NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                        recyclerView.setAdapter(this.rjljd6i);
                    } else {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        if (vulnerabilityCode4 != null && vulnerabilityCode4.intValue() == 44) {
                            this.zPJpxWz = new xu.N1vNRFSd(response);
                            Gson gson = new Gson();
                            String blockListApp4 = response.getBlockListApp();
                            Intrinsics.checkNotNull(blockListApp4);
                            for (String str : ((HashMap) gson.fromJson(blockListApp4, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                                xu.N1vNRFSd n1vNRFSd4 = this.zPJpxWz;
                                Intrinsics.checkNotNull(n1vNRFSd4);
                                if (!n1vNRFSd4.rjljd6i().contains(str)) {
                                    xu.N1vNRFSd n1vNRFSd5 = this.zPJpxWz;
                                    Intrinsics.checkNotNull(n1vNRFSd5);
                                    n1vNRFSd5.rjljd6i().add(str);
                                }
                            }
                            NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
                            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                            recyclerView.setAdapter(this.zPJpxWz);
                        } else {
                            Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                            if (vulnerabilityCode5 != null && vulnerabilityCode5.intValue() == 35) {
                                this.qLLw0g = new xu.N1vNRFSd(response);
                                Gson gson2 = new Gson();
                                String blockListApp5 = response.getBlockListApp();
                                Intrinsics.checkNotNull(blockListApp5);
                                for (String str2 : ((HashMap) gson2.fromJson(blockListApp5, NativeInteractor.INSTANCE.getCommonTypeObj())).keySet()) {
                                    xu.N1vNRFSd n1vNRFSd6 = this.qLLw0g;
                                    Intrinsics.checkNotNull(n1vNRFSd6);
                                    if (!n1vNRFSd6.rjljd6i().contains(str2)) {
                                        xu.N1vNRFSd n1vNRFSd7 = this.qLLw0g;
                                        Intrinsics.checkNotNull(n1vNRFSd7);
                                        n1vNRFSd7.rjljd6i().add(str2);
                                    }
                                }
                                NVYHbAY nVYHbAY5 = N5ObrQe.zhrt;
                                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                recyclerView.setAdapter(this.qLLw0g);
                            } else {
                                Integer vulnerabilityCode6 = response.getVulnerabilityCode();
                                int i10 = 0;
                                if (vulnerabilityCode6 != null && vulnerabilityCode6.intValue() == 6) {
                                    this.q1ORKN = new xu.N1vNRFSd(response);
                                    ArrayList arrayListZgyCN88q = ANa7XE.zgyCN88q();
                                    int size = arrayListZgyCN88q.size();
                                    while (i10 < size) {
                                        Object obj = arrayListZgyCN88q.get(i10);
                                        i10++;
                                        String str3 = (String) obj;
                                        xu.N1vNRFSd n1vNRFSd8 = this.q1ORKN;
                                        Intrinsics.checkNotNull(n1vNRFSd8);
                                        if (!n1vNRFSd8.rjljd6i().contains(str3)) {
                                            xu.N1vNRFSd n1vNRFSd9 = this.q1ORKN;
                                            Intrinsics.checkNotNull(n1vNRFSd9);
                                            n1vNRFSd9.rjljd6i().add(str3);
                                        }
                                    }
                                    NVYHbAY nVYHbAY6 = N5ObrQe.zhrt;
                                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                    recyclerView.setAdapter(this.q1ORKN);
                                } else {
                                    Integer vulnerabilityCode7 = response.getVulnerabilityCode();
                                    if (vulnerabilityCode7 != null && vulnerabilityCode7.intValue() == 1025) {
                                        this.q1ORKN = new xu.N1vNRFSd(response);
                                        ArrayList arrayListZgyCN88q2 = ANa7XE.zgyCN88q();
                                        int size2 = arrayListZgyCN88q2.size();
                                        while (i10 < size2) {
                                            Object obj2 = arrayListZgyCN88q2.get(i10);
                                            i10++;
                                            String str4 = (String) obj2;
                                            xu.N1vNRFSd n1vNRFSd10 = this.q1ORKN;
                                            Intrinsics.checkNotNull(n1vNRFSd10);
                                            if (!n1vNRFSd10.rjljd6i().contains(str4)) {
                                                xu.N1vNRFSd n1vNRFSd11 = this.q1ORKN;
                                                Intrinsics.checkNotNull(n1vNRFSd11);
                                                n1vNRFSd11.rjljd6i().add(str4);
                                            }
                                        }
                                        NVYHbAY nVYHbAY7 = N5ObrQe.zhrt;
                                        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                        recyclerView.setAdapter(this.q1ORKN);
                                    } else {
                                        Integer vulnerabilityCode8 = response.getVulnerabilityCode();
                                        if (vulnerabilityCode8 != null && vulnerabilityCode8.intValue() == 1037) {
                                            this.rJCQt16 = new xu.N1vNRFSd(response);
                                            for (String str5 : ANa7XE.aB0u11().keySet()) {
                                                xu.N1vNRFSd n1vNRFSd12 = this.rJCQt16;
                                                Intrinsics.checkNotNull(n1vNRFSd12);
                                                if (!n1vNRFSd12.rjljd6i().contains(str5)) {
                                                    xu.N1vNRFSd n1vNRFSd13 = this.rJCQt16;
                                                    Intrinsics.checkNotNull(n1vNRFSd13);
                                                    n1vNRFSd13.rjljd6i().add(str5);
                                                }
                                            }
                                            NVYHbAY nVYHbAY8 = N5ObrQe.zhrt;
                                            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                            recyclerView.setAdapter(this.rJCQt16);
                                        } else {
                                            Integer vulnerabilityCode9 = response.getVulnerabilityCode();
                                            if (vulnerabilityCode9 != null && vulnerabilityCode9.intValue() == 1077) {
                                                this.rJCQt16 = new xu.N1vNRFSd(response);
                                                for (String str6 : ANa7XE.aB0u11().keySet()) {
                                                    xu.N1vNRFSd n1vNRFSd14 = this.rJCQt16;
                                                    Intrinsics.checkNotNull(n1vNRFSd14);
                                                    if (!n1vNRFSd14.rjljd6i().contains(str6)) {
                                                        xu.N1vNRFSd n1vNRFSd15 = this.rJCQt16;
                                                        Intrinsics.checkNotNull(n1vNRFSd15);
                                                        n1vNRFSd15.rjljd6i().add(str6);
                                                    }
                                                }
                                                NVYHbAY nVYHbAY9 = N5ObrQe.zhrt;
                                                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                recyclerView.setAdapter(this.rJCQt16);
                                            } else {
                                                Integer vulnerabilityCode10 = response.getVulnerabilityCode();
                                                if (vulnerabilityCode10 != null && vulnerabilityCode10.intValue() == 1038) {
                                                    this.jAM6dcNA = new xu.N1vNRFSd(response);
                                                    ArrayList arrayList = ANa7XE.zPJpxWz;
                                                    int size3 = arrayList.size();
                                                    while (i10 < size3) {
                                                        Object obj3 = arrayList.get(i10);
                                                        i10++;
                                                        String str7 = (String) obj3;
                                                        xu.N1vNRFSd n1vNRFSd16 = this.jAM6dcNA;
                                                        Intrinsics.checkNotNull(n1vNRFSd16);
                                                        if (!n1vNRFSd16.rjljd6i().contains(str7)) {
                                                            xu.N1vNRFSd n1vNRFSd17 = this.jAM6dcNA;
                                                            Intrinsics.checkNotNull(n1vNRFSd17);
                                                            n1vNRFSd17.rjljd6i().add(str7);
                                                        }
                                                    }
                                                    NVYHbAY nVYHbAY10 = N5ObrQe.zhrt;
                                                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                    recyclerView.setAdapter(this.jAM6dcNA);
                                                } else {
                                                    Integer vulnerabilityCode11 = response.getVulnerabilityCode();
                                                    if (vulnerabilityCode11 != null && vulnerabilityCode11.intValue() == 1061) {
                                                        this.rtsRj = new xu.N1vNRFSd(response);
                                                        ArrayList arrayListE13FQ6 = ANa7XE.e13FQ6();
                                                        int size4 = arrayListE13FQ6.size();
                                                        while (i10 < size4) {
                                                            Object obj4 = arrayListE13FQ6.get(i10);
                                                            i10++;
                                                            String str8 = (String) obj4;
                                                            xu.N1vNRFSd n1vNRFSd18 = this.rtsRj;
                                                            Intrinsics.checkNotNull(n1vNRFSd18);
                                                            if (!n1vNRFSd18.rjljd6i().contains(str8)) {
                                                                xu.N1vNRFSd n1vNRFSd19 = this.rtsRj;
                                                                Intrinsics.checkNotNull(n1vNRFSd19);
                                                                n1vNRFSd19.rjljd6i().add(str8);
                                                            }
                                                        }
                                                        NVYHbAY nVYHbAY11 = N5ObrQe.zhrt;
                                                        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                        recyclerView.setAdapter(this.rtsRj);
                                                    } else {
                                                        Integer vulnerabilityCode12 = response.getVulnerabilityCode();
                                                        if (vulnerabilityCode12 != null && vulnerabilityCode12.intValue() == 1032) {
                                                            this.uYRSwDm = new xu.N1vNRFSd(response);
                                                            ArrayList arrayListYRhi0ouT = ANa7XE.yRhi0ouT();
                                                            int size5 = arrayListYRhi0ouT.size();
                                                            while (i10 < size5) {
                                                                Object obj5 = arrayListYRhi0ouT.get(i10);
                                                                i10++;
                                                                String str9 = (String) obj5;
                                                                xu.N1vNRFSd n1vNRFSd20 = this.uYRSwDm;
                                                                Intrinsics.checkNotNull(n1vNRFSd20);
                                                                if (!n1vNRFSd20.rjljd6i().contains(str9)) {
                                                                    xu.N1vNRFSd n1vNRFSd21 = this.uYRSwDm;
                                                                    Intrinsics.checkNotNull(n1vNRFSd21);
                                                                    n1vNRFSd21.rjljd6i().add(str9);
                                                                }
                                                            }
                                                            NVYHbAY nVYHbAY12 = N5ObrQe.zhrt;
                                                            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                            recyclerView.setAdapter(this.uYRSwDm);
                                                        } else {
                                                            Integer vulnerabilityCode13 = response.getVulnerabilityCode();
                                                            if (vulnerabilityCode13 != null && vulnerabilityCode13.intValue() == 1075) {
                                                                this.uYRSwDm = new xu.N1vNRFSd(response);
                                                                ArrayList arrayListYRhi0ouT2 = ANa7XE.yRhi0ouT();
                                                                int size6 = arrayListYRhi0ouT2.size();
                                                                while (i10 < size6) {
                                                                    Object obj6 = arrayListYRhi0ouT2.get(i10);
                                                                    i10++;
                                                                    String str10 = (String) obj6;
                                                                    xu.N1vNRFSd n1vNRFSd22 = this.uYRSwDm;
                                                                    Intrinsics.checkNotNull(n1vNRFSd22);
                                                                    if (!n1vNRFSd22.rjljd6i().contains(str10)) {
                                                                        xu.N1vNRFSd n1vNRFSd23 = this.uYRSwDm;
                                                                        Intrinsics.checkNotNull(n1vNRFSd23);
                                                                        n1vNRFSd23.rjljd6i().add(str10);
                                                                    }
                                                                }
                                                                NVYHbAY nVYHbAY13 = N5ObrQe.zhrt;
                                                                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                recyclerView.setAdapter(this.uYRSwDm);
                                                            } else {
                                                                Integer vulnerabilityCode14 = response.getVulnerabilityCode();
                                                                if (vulnerabilityCode14 != null && vulnerabilityCode14.intValue() == 1033) {
                                                                    this.yxejkub = new xu.N1vNRFSd(response);
                                                                    ArrayList arrayListPv6OM = ANa7XE.pv6OM();
                                                                    int size7 = arrayListPv6OM.size();
                                                                    while (i10 < size7) {
                                                                        Object obj7 = arrayListPv6OM.get(i10);
                                                                        i10++;
                                                                        String str11 = (String) obj7;
                                                                        xu.N1vNRFSd n1vNRFSd24 = this.yxejkub;
                                                                        Intrinsics.checkNotNull(n1vNRFSd24);
                                                                        if (!n1vNRFSd24.rjljd6i().contains(str11)) {
                                                                            xu.N1vNRFSd n1vNRFSd25 = this.yxejkub;
                                                                            Intrinsics.checkNotNull(n1vNRFSd25);
                                                                            n1vNRFSd25.rjljd6i().add(str11);
                                                                        }
                                                                    }
                                                                    NVYHbAY nVYHbAY14 = N5ObrQe.zhrt;
                                                                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                    recyclerView.setAdapter(this.yxejkub);
                                                                } else {
                                                                    Integer vulnerabilityCode15 = response.getVulnerabilityCode();
                                                                    if (vulnerabilityCode15 != null && vulnerabilityCode15.intValue() == 1076) {
                                                                        this.yxejkub = new xu.N1vNRFSd(response);
                                                                        ArrayList arrayListPv6OM2 = ANa7XE.pv6OM();
                                                                        int size8 = arrayListPv6OM2.size();
                                                                        while (i10 < size8) {
                                                                            Object obj8 = arrayListPv6OM2.get(i10);
                                                                            i10++;
                                                                            String str12 = (String) obj8;
                                                                            xu.N1vNRFSd n1vNRFSd26 = this.yxejkub;
                                                                            Intrinsics.checkNotNull(n1vNRFSd26);
                                                                            if (!n1vNRFSd26.rjljd6i().contains(str12)) {
                                                                                xu.N1vNRFSd n1vNRFSd27 = this.yxejkub;
                                                                                Intrinsics.checkNotNull(n1vNRFSd27);
                                                                                n1vNRFSd27.rjljd6i().add(str12);
                                                                            }
                                                                        }
                                                                        NVYHbAY nVYHbAY15 = N5ObrQe.zhrt;
                                                                        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                        recyclerView.setAdapter(this.yxejkub);
                                                                    } else {
                                                                        Integer vulnerabilityCode16 = response.getVulnerabilityCode();
                                                                        if (vulnerabilityCode16 != null && vulnerabilityCode16.intValue() == 1031) {
                                                                            this.mTWLV = new xu.N1vNRFSd(response);
                                                                            ArrayList arrayListNCkWf = ANa7XE.nCkWf();
                                                                            int size9 = arrayListNCkWf.size();
                                                                            while (i10 < size9) {
                                                                                Object obj9 = arrayListNCkWf.get(i10);
                                                                                i10++;
                                                                                String str13 = (String) obj9;
                                                                                xu.N1vNRFSd n1vNRFSd28 = this.mTWLV;
                                                                                Intrinsics.checkNotNull(n1vNRFSd28);
                                                                                if (!n1vNRFSd28.rjljd6i().contains(str13)) {
                                                                                    xu.N1vNRFSd n1vNRFSd29 = this.mTWLV;
                                                                                    Intrinsics.checkNotNull(n1vNRFSd29);
                                                                                    n1vNRFSd29.rjljd6i().add(str13);
                                                                                }
                                                                            }
                                                                            NVYHbAY nVYHbAY16 = N5ObrQe.zhrt;
                                                                            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                            recyclerView.setAdapter(this.mTWLV);
                                                                        } else {
                                                                            Integer vulnerabilityCode17 = response.getVulnerabilityCode();
                                                                            if (vulnerabilityCode17 != null && vulnerabilityCode17.intValue() == 1074) {
                                                                                this.mTWLV = new xu.N1vNRFSd(response);
                                                                                ArrayList arrayListNCkWf2 = ANa7XE.nCkWf();
                                                                                int size10 = arrayListNCkWf2.size();
                                                                                while (i10 < size10) {
                                                                                    Object obj10 = arrayListNCkWf2.get(i10);
                                                                                    i10++;
                                                                                    String str14 = (String) obj10;
                                                                                    xu.N1vNRFSd n1vNRFSd30 = this.mTWLV;
                                                                                    Intrinsics.checkNotNull(n1vNRFSd30);
                                                                                    if (!n1vNRFSd30.rjljd6i().contains(str14)) {
                                                                                        xu.N1vNRFSd n1vNRFSd31 = this.mTWLV;
                                                                                        Intrinsics.checkNotNull(n1vNRFSd31);
                                                                                        n1vNRFSd31.rjljd6i().add(str14);
                                                                                    }
                                                                                }
                                                                                NVYHbAY nVYHbAY17 = N5ObrQe.zhrt;
                                                                                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                recyclerView.setAdapter(this.mTWLV);
                                                                            } else {
                                                                                Integer vulnerabilityCode18 = response.getVulnerabilityCode();
                                                                                if (vulnerabilityCode18 != null && vulnerabilityCode18.intValue() == 1040) {
                                                                                    this.oyaOvpOs = new xu.N1vNRFSd(response);
                                                                                    for (String str15 : ANa7XE.uTIfLNK0.keySet()) {
                                                                                        xu.N1vNRFSd n1vNRFSd32 = this.oyaOvpOs;
                                                                                        Intrinsics.checkNotNull(n1vNRFSd32);
                                                                                        if (!n1vNRFSd32.rjljd6i().contains(str15)) {
                                                                                            xu.N1vNRFSd n1vNRFSd33 = this.oyaOvpOs;
                                                                                            Intrinsics.checkNotNull(n1vNRFSd33);
                                                                                            n1vNRFSd33.rjljd6i().add(str15);
                                                                                        }
                                                                                    }
                                                                                    NVYHbAY nVYHbAY18 = N5ObrQe.zhrt;
                                                                                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                    recyclerView.setAdapter(this.oyaOvpOs);
                                                                                } else {
                                                                                    Integer vulnerabilityCode19 = response.getVulnerabilityCode();
                                                                                    if (vulnerabilityCode19 != null && vulnerabilityCode19.intValue() == 1041) {
                                                                                        this.bsO5Vo = new xu.N1vNRFSd(response);
                                                                                        for (String str16 : ANa7XE.yxejkub.keySet()) {
                                                                                            xu.N1vNRFSd n1vNRFSd34 = this.bsO5Vo;
                                                                                            Intrinsics.checkNotNull(n1vNRFSd34);
                                                                                            if (!n1vNRFSd34.rjljd6i().contains(str16)) {
                                                                                                xu.N1vNRFSd n1vNRFSd35 = this.bsO5Vo;
                                                                                                Intrinsics.checkNotNull(n1vNRFSd35);
                                                                                                n1vNRFSd35.rjljd6i().add(str16);
                                                                                            }
                                                                                        }
                                                                                        NVYHbAY nVYHbAY19 = N5ObrQe.zhrt;
                                                                                        recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                        recyclerView.setAdapter(this.bsO5Vo);
                                                                                    } else {
                                                                                        Integer vulnerabilityCode20 = response.getVulnerabilityCode();
                                                                                        if (vulnerabilityCode20 != null && vulnerabilityCode20.intValue() == 1039) {
                                                                                            this.n84TFkA9 = new xu.N1vNRFSd(response);
                                                                                            for (String str17 : ANa7XE.uYRSwDm.keySet()) {
                                                                                                xu.N1vNRFSd n1vNRFSd36 = this.n84TFkA9;
                                                                                                Intrinsics.checkNotNull(n1vNRFSd36);
                                                                                                if (!n1vNRFSd36.rjljd6i().contains(str17)) {
                                                                                                    xu.N1vNRFSd n1vNRFSd37 = this.n84TFkA9;
                                                                                                    Intrinsics.checkNotNull(n1vNRFSd37);
                                                                                                    n1vNRFSd37.rjljd6i().add(str17);
                                                                                                }
                                                                                            }
                                                                                            NVYHbAY nVYHbAY20 = N5ObrQe.zhrt;
                                                                                            recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                            recyclerView.setAdapter(this.n84TFkA9);
                                                                                        } else {
                                                                                            Integer vulnerabilityCode21 = response.getVulnerabilityCode();
                                                                                            if (vulnerabilityCode21 != null && vulnerabilityCode21.intValue() == 1084) {
                                                                                                this.uTIfLNK0 = new xu.N1vNRFSd(response);
                                                                                                ArrayList arrayList2 = ANa7XE.n84TFkA9;
                                                                                                int size11 = arrayList2.size();
                                                                                                while (i10 < size11) {
                                                                                                    Object obj11 = arrayList2.get(i10);
                                                                                                    i10++;
                                                                                                    String str18 = (String) obj11;
                                                                                                    xu.N1vNRFSd n1vNRFSd38 = this.uTIfLNK0;
                                                                                                    Intrinsics.checkNotNull(n1vNRFSd38);
                                                                                                    if (!n1vNRFSd38.rjljd6i().contains(str18)) {
                                                                                                        xu.N1vNRFSd n1vNRFSd39 = this.uTIfLNK0;
                                                                                                        Intrinsics.checkNotNull(n1vNRFSd39);
                                                                                                        n1vNRFSd39.rjljd6i().add(str18);
                                                                                                    }
                                                                                                }
                                                                                                NVYHbAY nVYHbAY21 = N5ObrQe.zhrt;
                                                                                                recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                                recyclerView.setAdapter(this.uTIfLNK0);
                                                                                            } else {
                                                                                                Integer vulnerabilityCode22 = response.getVulnerabilityCode();
                                                                                                if (vulnerabilityCode22 != null && vulnerabilityCode22.intValue() == 1103) {
                                                                                                    this.sMxPLer = new xu.N1vNRFSd(response);
                                                                                                    ArrayList arrayList3 = ANa7XE.q1ORKN;
                                                                                                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                                                                                                    int size12 = arrayList3.size();
                                                                                                    int i11 = 0;
                                                                                                    while (i11 < size12) {
                                                                                                        Object obj12 = arrayList3.get(i11);
                                                                                                        i11++;
                                                                                                        arrayList4.add(((InstalledAppMetaData) obj12).getPackageName());
                                                                                                    }
                                                                                                    int size13 = arrayList4.size();
                                                                                                    while (i10 < size13) {
                                                                                                        Object obj13 = arrayList4.get(i10);
                                                                                                        i10++;
                                                                                                        String str19 = (String) obj13;
                                                                                                        xu.N1vNRFSd n1vNRFSd40 = this.sMxPLer;
                                                                                                        Intrinsics.checkNotNull(n1vNRFSd40);
                                                                                                        if (!n1vNRFSd40.rjljd6i().contains(str19)) {
                                                                                                            xu.N1vNRFSd n1vNRFSd41 = this.sMxPLer;
                                                                                                            Intrinsics.checkNotNull(n1vNRFSd41);
                                                                                                            n1vNRFSd41.rjljd6i().add(str19);
                                                                                                        }
                                                                                                    }
                                                                                                    NVYHbAY nVYHbAY22 = N5ObrQe.zhrt;
                                                                                                    recyclerView.setLayoutManager(new LinearLayoutManager(NVYHbAY.yDLVZ()));
                                                                                                    recyclerView.setAdapter(this.sMxPLer);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            rtsRj(button, alertDialog, button2, response, checkBox);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public final void ceTXybVl(int i10) {
        AlertDialog vulnerabilityAlert;
        try {
            HashMap map = this.zDWsfFRp;
            if (map == null || map.size() <= 0) {
                return;
            }
            if (this.zDWsfFRp.containsKey(Integer.valueOf(i10))) {
                N5ObrQe.qrcgs--;
                DismissAlert dismissAlert = (DismissAlert) this.zDWsfFRp.get(Integer.valueOf(i10));
                if (dismissAlert != null && (vulnerabilityAlert = dismissAlert.getVulnerabilityAlert()) != null) {
                    vulnerabilityAlert.dismiss();
                }
                LogUtil.INSTANCE.getClass();
                this.zDWsfFRp.remove(Integer.valueOf(i10));
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x02ba A[Catch: Exception -> 0x0048, TryCatch #3 {Exception -> 0x0048, blocks: (B:8:0x0017, B:10:0x0038, B:16:0x004c, B:19:0x0052, B:22:0x0077, B:25:0x009c, B:27:0x00a0, B:28:0x00a6, B:30:0x00b6, B:31:0x00c0, B:39:0x00e7, B:53:0x0223, B:55:0x024b, B:58:0x0268, B:63:0x0273, B:61:0x026d, B:64:0x027f, B:70:0x029d, B:75:0x02ac, B:81:0x02c2, B:87:0x02d9, B:98:0x0317, B:101:0x0321, B:236:0x063f, B:237:0x064e, B:230:0x061b, B:232:0x0623, B:234:0x0628, B:223:0x05f6, B:225:0x05fe, B:227:0x0603, B:216:0x05d0, B:218:0x05d8, B:220:0x05dd, B:209:0x05aa, B:211:0x05b2, B:213:0x05b7, B:202:0x0584, B:204:0x058c, B:206:0x0591, B:195:0x055e, B:197:0x0566, B:199:0x056b, B:188:0x0538, B:190:0x0540, B:192:0x0545, B:181:0x0512, B:183:0x051a, B:185:0x051f, B:174:0x04ec, B:176:0x04f4, B:178:0x04f9, B:167:0x04c6, B:169:0x04ce, B:171:0x04d3, B:160:0x04a0, B:162:0x04a8, B:164:0x04ad, B:153:0x047a, B:155:0x0482, B:157:0x0487, B:146:0x0454, B:148:0x045c, B:150:0x0461, B:139:0x042e, B:141:0x0436, B:143:0x043b, B:132:0x0408, B:134:0x0410, B:136:0x0415, B:125:0x03e3, B:127:0x03ea, B:129:0x03ef, B:115:0x0387, B:117:0x038f, B:119:0x0395, B:121:0x039a, B:122:0x03bc, B:110:0x037b, B:104:0x0349, B:107:0x0353, B:90:0x02ef, B:93:0x02f9, B:84:0x02c9, B:86:0x02d1, B:78:0x02b3, B:80:0x02ba, B:73:0x02a4, B:67:0x028d, B:69:0x0295, B:56:0x025b, B:42:0x01d3, B:52:0x021b, B:38:0x00d9, B:24:0x008b, B:49:0x01ff, B:47:0x01eb, B:44:0x01d9, B:33:0x00ca, B:35:0x00d0), top: B:247:0x0017, inners: #0, #2 }] */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x038d, code lost:
    
        if (r0.intValue() != 12) goto L123;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d3penA(p021ai.protectt.app.security.shouldnotobfuscated.dto.Response r22) {
        /*
            Method dump skipped, instruction units count: 1646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.Ic4QO.d3penA(ai.protectt.app.security.shouldnotobfuscated.dto.Response):void");
    }

    public final void eImdmIyv(String blockListApp) {
        String appHashOne;
        String appHashTwo;
        String appHashThree;
        Intrinsics.checkNotNullParameter(blockListApp, "blockListApp");
        try {
            if (p104db.ItX6BnZf.rjljd6i.contains(blockListApp)) {
                xu.N1vNRFSd n1vNRFSd = this.oZ7qYn;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (n1vNRFSd.fdmP9GD.contains(blockListApp)) {
                    return;
                }
                xu.N1vNRFSd n1vNRFSd2 = this.oZ7qYn;
                Intrinsics.checkNotNull(n1vNRFSd2);
                n1vNRFSd2.fdmP9GD.add(blockListApp);
                return;
            }
            if (pu.MY3jR.eLbhX59K == null) {
                pu.MY3jR.eLbhX59K = new pu.MY3jR();
            }
            pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.getClass();
            BlackListAppInfo blackListAppInfoEszJ2B0a = pu.MY3jR.eszJ2B0a(blockListApp);
            if (blackListAppInfoEszJ2B0a != null && (appHashOne = blackListAppInfoEszJ2B0a.getAppHashOne()) != null && appHashOne.length() != 0 && (appHashTwo = blackListAppInfoEszJ2B0a.getAppHashTwo()) != null && appHashTwo.length() != 0 && (appHashThree = blackListAppInfoEszJ2B0a.getAppHashThree()) != null && appHashThree.length() != 0) {
                if (CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashOne()) || CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashTwo()) || CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashThree())) {
                    xu.N1vNRFSd n1vNRFSd3 = this.oZ7qYn;
                    Intrinsics.checkNotNull(n1vNRFSd3);
                    if (n1vNRFSd3.fdmP9GD.contains(blockListApp)) {
                        return;
                    }
                    xu.N1vNRFSd n1vNRFSd4 = this.oZ7qYn;
                    Intrinsics.checkNotNull(n1vNRFSd4);
                    n1vNRFSd4.fdmP9GD.add(blockListApp);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        }
    }

    public final void fk0tr() {
        String strZPJpxWz;
        String aESKey;
        try {
            if (!Ncz6mJ.ivfTYNl && tf9n8a5.O5Z56VT6.zPJpxWz().zhrt && (strZPJpxWz = vu.U080F.zPJpxWz()) != null && strZPJpxWz.length() != 0) {
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (nativeInteractor.getSessionToken().length() > 0 && (aESKey = nativeInteractor.getAESKey()) != null && aESKey.length() != 0 && N5ObrQe.ewJcJR) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new UhFXwfhx(this, null), 2, null);
                    return;
                }
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            boolean z10 = tf9n8a5.O5Z56VT6.zPJpxWz().zhrt;
            String strZPJpxWz2 = vu.U080F.zPJpxWz();
            if (strZPJpxWz2 != null) {
                strZPJpxWz2.length();
            }
            NativeInteractor.INSTANCE.getSessionToken().length();
            logUtil.getClass();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public final void ivfTYNl(int i10, Response response) {
        Rule rule;
        Object next;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (CollectionsKt.contains(this.eLbhX59K, response.getVulnerabilityCode())) {
                return;
            }
            ArrayList arrayList = this.eLbhX59K;
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            arrayList.add(vulnerabilityCode);
            String str = N5ObrQe.r4NySYz7;
            if (str != null && str.length() != 0) {
                if (!Intrinsics.areEqual(N5ObrQe.r4NySYz7, "online")) {
                    try {
                        StackTraceElement[] stackTrace = new Throwable("sx-caller-trace").getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
                        if (stackTraceElement != null) {
                            stackTraceElement.getClassName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getMethodName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getFileName();
                        }
                        if (stackTraceElement != null) {
                            stackTraceElement.getLineNumber();
                        }
                        ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
                    } catch (Throwable unused) {
                    }
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode2);
                    nyeBEo(vulnerabilityCode2.intValue());
                    return;
                }
                List list = N5ObrQe.wPAy;
                if (list != null && !list.isEmpty()) {
                    List list2 = N5ObrQe.wPAy;
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            int ruleid = ((Rule) next).getRuleid();
                            Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                            if (vulnerabilityCode3 != null && ruleid == vulnerabilityCode3.intValue()) {
                                break;
                            }
                        }
                        rule = (Rule) next;
                    } else {
                        rule = null;
                    }
                    if (rule == null) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        response.getVulnerabilityCode();
                        logUtil.getClass();
                        return;
                    }
                    if (!Intrinsics.areEqual(rule.getRuleaction(), response.getVulnerabilityActionRequired())) {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        rule.getRuleid();
                        logUtil2.getClass();
                        if (i10 != 1) {
                            osx7Pl0E(i10, response, rule);
                            return;
                        }
                        this.dUI84 = false;
                        ceTXybVl(rule.getRuleid());
                        if (Ncz6mJ.oZ7qYn) {
                            Ncz6mJ.oZ7qYn = false;
                        }
                        if (this.ivfTYNl.keySet().contains(Integer.valueOf(rule.getRuleid()))) {
                            this.ivfTYNl.remove(Integer.valueOf(rule.getRuleid()));
                        }
                        Set setKeySet = this.ivfTYNl.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        List list3 = CollectionsKt.toMutableList((Collection) setKeySet);
                        try {
                            Intrinsics.checkNotNullParameter(list3, "list");
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new DrXCNOo9(list3, null), 2, null);
                            return;
                        } catch (Exception e10) {
                            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
                            return;
                        }
                    }
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    logUtil3.getClass();
                    try {
                        StackTraceElement[] stackTrace2 = new Throwable("sx-caller-trace").getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
                        StackTraceElement stackTraceElement2 = (StackTraceElement) ArraysKt.firstOrNull(stackTrace2);
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getClassName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getMethodName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getFileName();
                        }
                        if (stackTraceElement2 != null) {
                            stackTraceElement2.getLineNumber();
                        }
                        ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
                    } catch (Throwable unused2) {
                    }
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
                    Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode4);
                    nyeBEo(vulnerabilityCode4.intValue());
                    return;
                }
                LogUtil logUtil4 = LogUtil.INSTANCE;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                logUtil4.getClass();
                try {
                    StackTraceElement[] stackTrace3 = new Throwable("sx-caller-trace").getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace3, "getStackTrace(...)");
                    StackTraceElement stackTraceElement3 = (StackTraceElement) ArraysKt.firstOrNull(stackTrace3);
                    if (stackTraceElement3 != null) {
                        stackTraceElement3.getClassName();
                    }
                    if (stackTraceElement3 != null) {
                        stackTraceElement3.getMethodName();
                    }
                    if (stackTraceElement3 != null) {
                        stackTraceElement3.getFileName();
                    }
                    if (stackTraceElement3 != null) {
                        stackTraceElement3.getLineNumber();
                    }
                    ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
                } catch (Throwable unused3) {
                }
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
                Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode5);
                nyeBEo(vulnerabilityCode5.intValue());
                return;
            }
            try {
                StackTraceElement[] stackTrace4 = new Throwable("sx-caller-trace").getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace4, "getStackTrace(...)");
                StackTraceElement stackTraceElement4 = (StackTraceElement) ArraysKt.firstOrNull(stackTrace4);
                if (stackTraceElement4 != null) {
                    stackTraceElement4.getClassName();
                }
                if (stackTraceElement4 != null) {
                    stackTraceElement4.getMethodName();
                }
                if (stackTraceElement4 != null) {
                    stackTraceElement4.getFileName();
                }
                if (stackTraceElement4 != null) {
                    stackTraceElement4.getLineNumber();
                }
                ThreadsKt.thread$default(false, true, null, null, 0, p133ea.RFQ3AA8.ihueSqAL, 29, null);
            } catch (Throwable unused4) {
            }
            Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.gA0EO(NativeInteractor.INSTANCE.ps(19) + response.getVulnerabilityCode());
            Integer vulnerabilityCode6 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode6);
            nyeBEo(vulnerabilityCode6.intValue());
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e11.toString(), null, 4, null);
        }
    }

    public final void oyaOvpOs(final Button button, Button btn, final Response response, AlertDialog alertDialog) {
        try {
            button.setVisibility(0);
            btn.setVisibility(8);
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            Intrinsics.checkNotNullParameter(btn, "btn");
            if (btn.getVisibility() == 0) {
                NativeInteractor.INSTANCE.getDD44();
                tf9n8a5.B7egvu.eszJ2B0a();
            }
            btn.setOnClickListener(new View.OnClickListener() { // from class: Z9.RVhqXS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ic4QO.rjljd6i(this.njNibPNp, response, view);
                }
            });
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new IMpOqqn(response, this, null), 2, null);
            final int forceCloseTime = response.getForceCloseTime();
            alertDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Z9.XlD7V
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Ic4QO.jAM6dcNA(button, forceCloseTime, response, this, dialogInterface);
                }
            });
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public final void rtsRj(Button button, final AlertDialog alertDialog, final Button btn, final Response response, final CheckBox checkBox) {
        try {
            button.setOnClickListener(new View.OnClickListener() { // from class: Z9.H2DWl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ic4QO.oZ7qYn(this.njNibPNp, response, alertDialog, view);
                }
            });
            btn.setOnClickListener(new View.OnClickListener() { // from class: Z9.JjvEnYw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ic4QO.bsO5Vo(checkBox, response, alertDialog, view);
                }
            });
            String vulnerabilityActionRequired = response.getVulnerabilityActionRequired();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context contextYDLVZ = NVYHbAY.yDLVZ();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (Intrinsics.areEqual(vulnerabilityActionRequired, Ncz6mJ.bJd1xA(contextYDLVZ, nativeInteractor.str12()))) {
                button.setVisibility(0);
                btn.setVisibility(8);
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Intrinsics.checkNotNullParameter(btn, "btn");
                if (btn.getVisibility() == 0) {
                    nativeInteractor.getDD44();
                    tf9n8a5.B7egvu.eszJ2B0a();
                }
                btn.setOnClickListener(new View.OnClickListener() { // from class: Z9.BB13E1gA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Ic4QO.q1ORKN(response, this, view);
                    }
                });
            } else if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), nativeInteractor.str10()))) {
                button.setVisibility(0);
                btn.setVisibility(0);
                LogUtil logUtil = LogUtil.INSTANCE;
                response.getVulnerabilityCode();
                HashMap map = KeEzd6Yp.osx7Pl0E;
                Objects.toString(map.keySet());
                logUtil.getClass();
                Set setKeySet = map.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                if (CollectionsKt.contains(setKeySet, response.getVulnerabilityCode())) {
                    checkBox.setVisibility(0);
                    checkBox.setChecked(false);
                    androidx.core.view.B7egvu.asrpyB(btn, ColorStateList.valueOf(Color.parseColor("#e8f6ff")));
                    sMxPLer(checkBox, "ap_accept_risk_proceed_text");
                    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Z9.DVb0tc
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                            Ic4QO.n84TFkA9(btn, compoundButton, z10);
                        }
                    });
                }
            } else if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), nativeInteractor.str307()))) {
                this.dUI84 = true;
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode);
                dUI84(this, vulnerabilityCode.intValue());
                LogUtil logUtil2 = LogUtil.INSTANCE;
                response.getVulnerabilityCode();
                response.getRedirecturl();
                logUtil2.getClass();
                oyaOvpOs(button, btn, response, alertDialog);
            } else if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), nativeInteractor.str400())) {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode2);
                dUI84(this, vulnerabilityCode2.intValue());
                String strStr46 = nativeInteractor.str46();
                String redirecturl = response.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl);
                if (StringsKt.contains$default((CharSequence) redirecturl, (CharSequence) strStr46, false, 2, (Object) null)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new M9pTPo(response, null), 2, null);
                }
            }
            HashMap map2 = this.zDWsfFRp;
            Integer vulnerabilityCode3 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode3);
            map2.put(vulnerabilityCode3, new DismissAlert(response.getVulnerabilityCode(), alertDialog));
            HashMap map3 = this.ivfTYNl;
            Integer vulnerabilityCode4 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode4);
            map3.put(vulnerabilityCode4, response);
            HashMap map4 = this.osx7Pl0E;
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            ArrayList arrayList = (ArrayList) map4.get(String.valueOf(currentActivity != null ? currentActivity.getLocalClassName() : null));
            if (arrayList == null || !(!arrayList.isEmpty())) {
                HashMap map5 = this.osx7Pl0E;
                Activity currentActivity2 = companion.getCurrentActivity();
                String localClassName = currentActivity2 != null ? currentActivity2.getLocalClassName() : null;
                Intrinsics.checkNotNull(localClassName);
                map5.put(localClassName.toString(), new ArrayList());
                HashMap map6 = this.osx7Pl0E;
                Activity currentActivity3 = companion.getCurrentActivity();
                ArrayList arrayList2 = (ArrayList) map6.get(String.valueOf(currentActivity3 != null ? currentActivity3.getLocalClassName() : null));
                if (arrayList2 != null) {
                    arrayList2.add(new DismissAlert(response.getVulnerabilityCode(), alertDialog));
                }
                LogUtil logUtil3 = LogUtil.INSTANCE;
                HashMap map7 = this.osx7Pl0E;
                Activity currentActivity4 = companion.getCurrentActivity();
                String localClassName2 = currentActivity4 != null ? currentActivity4.getLocalClassName() : null;
                Intrinsics.checkNotNull(localClassName2);
                String.valueOf(map7.get(localClassName2.toString()));
                logUtil3.getClass();
            } else {
                HashMap map8 = this.osx7Pl0E;
                Activity currentActivity5 = companion.getCurrentActivity();
                ArrayList arrayList3 = (ArrayList) map8.get(String.valueOf(currentActivity5 != null ? currentActivity5.getLocalClassName() : null));
                if (arrayList3 != null) {
                    arrayList3.add(new DismissAlert(response.getVulnerabilityCode(), alertDialog));
                }
            }
            Activity currentActivity6 = companion.getCurrentActivity();
            if (currentActivity6 != null) {
                currentActivity6.runOnUiThread(new Runnable() { // from class: Z9.ZCSXESq
                    @Override // java.lang.Runnable
                    public final void run() {
                        Ic4QO.uTIfLNK0(response, alertDialog, this);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanAlerts", e10.toString(), null, 4, null);
        }
    }

    public final void wtGiK9b(final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityTitle();
            response.getVulnerabilityResponse();
            logUtil.getClass();
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 0) {
                return;
            }
            if (response.getVulnerabilityMessage() != null && response.getVulnerabilityTitle() != null && response.getVulnerabilityActionRequired() != null && response.getVulnerabilityResponse() != null) {
                String vulnerabilityResponse = response.getVulnerabilityResponse();
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (!Intrinsics.areEqual(vulnerabilityResponse, Ncz6mJ.bJd1xA(contextYDLVZ, nativeInteractor.str9()))) {
                    if (Intrinsics.areEqual(response.getVulnerabilityResponse(), Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), nativeInteractor.str3()))) {
                        response.getVulnerabilityCode();
                        response.getVulnerabilityTitle();
                        if (ANa7XE.pGHyP()) {
                            jdF33N(response);
                            return;
                        } else {
                            if (CollectionsKt.contains(this.c1pvtY, response.getVulnerabilityCode())) {
                                z3luKc(response);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.vBdd;
                CopyOnWriteArrayList copyOnWriteArrayList2 = N5ObrQe.jN7PT;
                response.getVulnerabilityCode();
                response.getVulnerabilityTitle();
                Objects.toString(copyOnWriteArrayList);
                Objects.toString(copyOnWriteArrayList2);
                if (CollectionsKt.contains(copyOnWriteArrayList, response.getVulnerabilityCode()) || CollectionsKt.contains(copyOnWriteArrayList2, response.getVulnerabilityCode())) {
                    Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                    if (vulnerabilityCode2 == null || vulnerabilityCode2.intValue() != 215 || Intrinsics.areEqual(response.getVulnerabilityActionRequired(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue())) {
                        return;
                    }
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.Acgsei
                        @Override // java.lang.Runnable
                        public final void run() {
                            Ic4QO.qLLw0g(response, this);
                        }
                    });
                    return;
                }
                Objects.toString(copyOnWriteArrayList);
                Integer vulnerabilityCode3 = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode3);
                vulnerabilityCode3.getClass();
                if (!copyOnWriteArrayList2.contains(vulnerabilityCode3)) {
                    copyOnWriteArrayList2.add(vulnerabilityCode3);
                }
                if (ANa7XE.pGHyP()) {
                    V9.CuakH3s9 cuakH3s9 = V9.CuakH3s9.rjljd6i;
                    Intrinsics.checkNotNull(cuakH3s9);
                    cuakH3s9.gA0EO(response);
                    if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue())) {
                        return;
                    }
                    HashMap map = this.ivfTYNl;
                    Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode4);
                    map.put(vulnerabilityCode4, response);
                    return;
                }
                N5ObrQe.qrcgs++;
                d3penA(response);
                if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), nativeInteractor.str37())) {
                    Integer vulnerabilityCode5 = response.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode5);
                    vulnerabilityCode5.getClass();
                    ArrayList arrayList = N5ObrQe.weTnm;
                    if (arrayList.contains(vulnerabilityCode5)) {
                        return;
                    }
                    arrayList.add(vulnerabilityCode5);
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanAlerts", "handleCallbacksAlerts" + e10, e10);
        }
    }

    public final void z3luKc(Response response) {
        AlertDialog vulnerabilityAlert;
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNull(response);
            response.getVulnerabilityCode();
            response.getVulnerabilityTitle();
            logUtil.getClass();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            Ncz6mJ.rtsRj(vulnerabilityCode.intValue());
            HashMap map = this.zDWsfFRp;
            if (map == null || map.size() <= 0 || !this.zDWsfFRp.containsKey(response.getVulnerabilityCode())) {
                return;
            }
            N5ObrQe.qrcgs--;
            DismissAlert dismissAlert = (DismissAlert) this.zDWsfFRp.get(response.getVulnerabilityCode());
            if (dismissAlert != null && (vulnerabilityAlert = dismissAlert.getVulnerabilityAlert()) != null) {
                vulnerabilityAlert.dismiss();
            }
            TypeIntrinsics.asMutableMap(this.zDWsfFRp).remove(response.getVulnerabilityCode());
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            if (CollectionsKt.contains(copyOnWriteArrayList, response.getVulnerabilityCode())) {
                TypeIntrinsics.asMutableCollection(copyOnWriteArrayList).remove(response.getVulnerabilityCode());
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanAlerts", ">>>>>>>>>>>> dismissAnAlertByResponseCode: Error: " + e10, e10);
        }
    }
}
