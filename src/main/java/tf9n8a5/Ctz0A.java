package tf9n8a5;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.Signature;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Ctz0A {
    public static void aXYSYCVY(InputStream myInputStream) {
        Intrinsics.checkNotNullParameter(myInputStream, "myInputStream");
        try {
            int i10 = Bu.RFQ3AA8.eszJ2B0a;
            RulesConfigResponse rulesConfigResponseAXYSYCVY = ZIAa4n.aXYSYCVY(myInputStream);
            if (rulesConfigResponseAXYSYCVY == null) {
                LogUtil.error$default(LogUtil.INSTANCE, "JsonFileLoader", "Decrypt failed", null, 4, null);
                return;
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            List<Rule> ruleList = rulesConfigResponseAXYSYCVY.getRuleList();
            if (ruleList != null) {
                ruleList.size();
            }
            logUtil.getClass();
            if (rulesConfigResponseAXYSYCVY.getChannelDtls() != null) {
                List<Rule> ruleList2 = rulesConfigResponseAXYSYCVY.getRuleList();
                Intrinsics.checkNotNull(ruleList2);
                if (ruleList2.isEmpty()) {
                    return;
                }
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                N5ObrQe.sf5h = rulesConfigResponseAXYSYCVY.getChannelDtls();
                List<Rule> ruleList3 = rulesConfigResponseAXYSYCVY.getRuleList();
                Intrinsics.checkNotNull(ruleList3);
                N5ObrQe.jSq7 = ruleList3;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Wl27nX2(rulesConfigResponseAXYSYCVY, null), 2, null);
                ChannelDetails channelDtls = rulesConfigResponseAXYSYCVY.getChannelDtls();
                String environment = channelDtls != null ? channelDtls.getEnvironment() : null;
                AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                if (!Intrinsics.areEqual(environment, companion.getBaseAppFlavors())) {
                    companion.getBaseAppFlavors();
                    ChannelDetails channelDtls2 = rulesConfigResponseAXYSYCVY.getChannelDtls();
                    if (channelDtls2 != null) {
                        channelDtls2.getEnvironment();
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
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    nativeInteractor.dotoast496(NVYHbAY.yDLVZ(), nativeInteractor.ps(0));
                }
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    ChannelDetails channelDtls3 = rulesConfigResponseAXYSYCVY.getChannelDtls();
                    Intrinsics.checkNotNull(channelDtls3);
                    n5ObrQe.ihueSqAL(channelDtls3);
                }
                ChannelDetails channelDtls4 = rulesConfigResponseAXYSYCVY.getChannelDtls();
                Intrinsics.checkNotNull(channelDtls4);
                String cloudprojectnum = channelDtls4.getCloudprojectnum();
                Intrinsics.checkNotNullParameter(cloudprojectnum, "<set-?>");
                N5ObrQe.uNh1 = cloudprojectnum;
                kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new HTDmd(null), 2, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new PUGL0nwi(rulesConfigResponseAXYSYCVY, null), 2, null);
                LogUtil logUtil2 = LogUtil.INSTANCE;
                new Gson().toJson(rulesConfigResponseAXYSYCVY.getChannelDtls());
                logUtil2.getClass();
            }
        } catch (IOException e10) {
            LogUtil.INSTANCE.error("JsonFileLoader", "Exception :: " + e10.getMessage(), e10);
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            File file = new File(NVYHbAY.yDLVZ().getDir("dex", 0), "features.json");
            if (file.exists()) {
                file.delete();
                if (!file.canRead()) {
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.HOME");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setFlags(67108864);
                    AppProtecttInteractor.Companion companion2 = AppProtecttInteractor.INSTANCE;
                    Activity currentActivity = companion2.getCurrentActivity();
                    if (currentActivity != null) {
                        currentActivity.startActivity(intent);
                    }
                    Iterator<Activity> it2 = companion2.getAddRunningActivity().iterator();
                    while (it2.hasNext()) {
                        it2.next().finish();
                    }
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                }
            }
            new T9.AAnYcst().eLbhX59K(NVYHbAY.yDLVZ(), Z9.KeEzd6Yp.zPJpxWz);
        }
    }

    public static void eLbhX59K(String str) {
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object objStr498 = nativeInteractor.str498(NVYHbAY.yDLVZ(), nativeInteractor.ps(1));
            if (objStr498.toString().length() == 0) {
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
                NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                nativeInteractor2.dotoast496(NVYHbAY.yDLVZ(), nativeInteractor2.ps(2));
                nativeInteractor2.getDD44();
            } else {
                Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
                Intrinsics.checkNotNull(objStr498, "null cannot be cast to non-null type android.content.pm.Signature");
                String strQ1ORKN = Z9.Ncz6mJ.q1ORKN((Signature) objStr498);
                Intrinsics.checkNotNull(strQ1ORKN);
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) strQ1ORKN, false, 2, (Object) null)) {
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
                    NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                    nativeInteractor3.doStr497(NVYHbAY.yDLVZ(), nativeInteractor3.ps(3));
                    nativeInteractor3.getDD44();
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("JsonFileLoader", "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static void eszJ2B0a() {
        try {
            LogUtil.error$default(LogUtil.INSTANCE, "JsonFileLoader", "createKeys :: ", null, 4, null);
            String strEszJ2B0a = p164fa.AAnYcst.eszJ2B0a();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            nativeInteractor.setIntegrityAESKey(strEszJ2B0a);
            ChannelDetails channelDetails = N5ObrQe.sf5h;
            nativeInteractor.setIntegrityRsaKey(p164fa.AAnYcst.eLbhX59K(strEszJ2B0a, p164fa.AAnYcst.osx7Pl0E(channelDetails != null ? channelDetails.getPublickey() : null)));
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("JsonFileLoader", "Exception :: " + e10.getMessage(), e10);
        }
    }
}
