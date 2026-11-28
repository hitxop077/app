package p021ai.protectt.app.security.common.helper;

import V9.LzHtV;
import Z9.ANa7XE;
import Z9.KeEzd6Yp;
import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import com.google.gson.Gson;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import klo.yui.bnm.NativeInteractor;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.Logger;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;
import p133ea.RFQ3AA8;
import tf9n8a5.B7egvu;
import tf9n8a5.B7jyquGm;
import tf9n8a5.Bv3FS;
import tf9n8a5.CuakH3s9;
import tf9n8a5.Kuh1mAB7;
import tf9n8a5.MHwrO;
import tf9n8a5.RNKsLmd;
import tf9n8a5.SUkpKn2;
import tf9n8a5.WK4bFH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0003J%\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0013¨\u0006&"}, d2 = {"Lai/protectt/app/security/common/helper/Logger;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "activity", "", "doLogging", "(Landroid/content/Context;Landroid/app/Activity;)V", "", "dialogTitle", "dialogMessage", "errorAlert", "(Ljava/lang/String;Ljava/lang/String;)V", "appDebugging", "aName", "flagClass", "(Ljava/lang/String;)V", "", "loggerProc", "()Z", "BB", "application", "flavor", "getBaseUrl", "(Landroid/content/Context;Landroid/app/Activity;Ljava/lang/String;)Ljava/lang/String;", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "rule", "openAllActivity", "(Landroid/content/Context;Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;)V", "zhrt", "Ljava/lang/String;", "getExcludeActivity", "()Ljava/lang/String;", "setExcludeActivity", "excludeActivity", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Logger {
    public static final Logger INSTANCE = new Logger();
    public static final String ihueSqAL = "Logger";

    /* JADX INFO: renamed from: zhrt, reason: from kotlin metadata */
    public static String excludeActivity = "";

    private Logger() {
    }

    public static final void access$isDebugger(Logger logger, Activity activity, Context context) {
        logger.getClass();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new WK4bFH(activity, context, null), 2, null);
    }

    public static final void access$loggingLogger(Logger logger, Context context, Activity activity) {
        logger.getClass();
        OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new RNKsLmd(activity, context, null), 2, null);
        if (AppProtecttInteractor.INSTANCE.getTriggerCheck()) {
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new Bv3FS(null), 2, null);
            return;
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        NVYHbAY.ihueSqAL((Application) applicationContext, null);
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new SUkpKn2(activity, context, null), 2, null);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        ihueSqAL(applicationContext2, true);
    }

    public static final void access$verifyApplication(Logger logger) {
        logger.getClass();
        if (ANa7XE.rE2D9ww().length() > 0) {
            zhrt(ANa7XE.rE2D9ww());
        }
    }

    public static void ihueSqAL(Context context, boolean z10) {
        int identifier;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        N5ObrQe.lDX89 = context;
        File file = new File(context.getDir("dex", 0), "features.json");
        try {
            try {
                AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                if (StringsKt.equals(companion.getBaseAppFlavors(), "nonprod", true)) {
                    Resources resources = context.getResources();
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    identifier = resources.getIdentifier(nativeInteractor.str22(), nativeInteractor.str27(), context.getPackageName());
                } else if (StringsKt.equals(companion.getBaseAppFlavors(), "prod", true)) {
                    Resources resources2 = context.getResources();
                    NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                    identifier = resources2.getIdentifier(nativeInteractor2.str25(), nativeInteractor2.str27(), context.getPackageName());
                } else {
                    identifier = 0;
                }
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(identifier);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(MHwrO.eLbhX59K(MHwrO.aXYSYCVY(inputStreamOpenRawResource))));
                bufferedInputStream.available();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                }
                bufferedOutputStream.close();
                bufferedInputStream.close();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    RulesConfigResponse rulesConfigResponse = (RulesConfigResponse) new Gson().fromJson(text, RulesConfigResponse.class);
                    if (rulesConfigResponse.getChannelDtls() != null) {
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        N5ObrQe.sf5h = rulesConfigResponse.getChannelDtls();
                    }
                    if (z10) {
                        if (ANa7XE.rE2D9ww().length() > 0) {
                            zhrt(ANa7XE.rE2D9ww());
                        }
                        List<Rule> ruleList = rulesConfigResponse.getRuleList();
                        Intrinsics.checkNotNull(ruleList);
                        for (final Rule rule : ruleList) {
                            int ruleid = rule.getRuleid();
                            if (ruleid == 47) {
                                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new B7jyquGm(rule, context, null), 2, null);
                            } else if (ruleid == 250) {
                                NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                                if (!Intrinsics.areEqual(nativeInteractor3.getDetectIsFridaRunning(), nativeInteractor3.getStrF1())) {
                                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                    Intrinsics.checkNotNull(currentActivity);
                                    currentActivity.runOnUiThread(new Runnable() { // from class: djbmyn.N1vNRFSd
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Logger.ihueSqAL(rule);
                                        }
                                    });
                                }
                            } else if (ruleid == 1036 && !Intrinsics.areEqual(NativeInteractor.INSTANCE.sessionVerify(), "failed")) {
                                Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity2);
                                currentActivity2.runOnUiThread(new Runnable() { // from class: djbmyn.LNd998w
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Logger.zhrt(rule);
                                    }
                                });
                            }
                        }
                    }
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                if (StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "NotFoundException: File res/raw/feature", true) || StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "NotFoundException: Resource ID #0x0", true)) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    B7egvu.eszJ2B0a();
                }
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (Throwable th4) {
            if (!file.exists()) {
                throw th4;
            }
            file.delete();
            throw th4;
        }
    }

    public static /* synthetic */ void openAllActivity$default(Logger logger, Context context, Rule rule, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            rule = null;
        }
        logger.openAllActivity(context, rule);
    }

    public static final void zhrt(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        INSTANCE.errorAlert(String.valueOf(i10.getTitle()), String.valueOf(i10.getMsg()));
    }

    public final void BB() {
        if (KeEzd6Yp.eszJ2B0a) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context context = NVYHbAY.yDLVZ();
            Intrinsics.checkNotNullParameter(context, "context");
            B7egvu.eszJ2B0a();
        }
    }

    public final void appDebugging(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new CuakH3s9(activity, context, null), 2, null);
    }

    public final void doLogging(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        N5ObrQe.lDX89 = context;
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Kuh1mAB7(activity, context, null), 2, null);
    }

    public final void errorAlert(String dialogTitle, String dialogMessage) {
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogMessage, "dialogMessage");
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(companion.getCurrentActivity()).create();
        alertDialogCreate.setTitle(dialogTitle);
        alertDialogCreate.setMessage(dialogMessage);
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setButton(-1, NativeInteractor.INSTANCE.str2(), new DialogInterface.OnClickListener() { // from class: djbmyn.XbU7b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Logger.ihueSqAL(dialogInterface, i10);
            }
        });
        Activity currentActivity = companion.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (currentActivity.isFinishing()) {
            return;
        }
        Intrinsics.checkNotNull(alertDialogCreate);
        alertDialogCreate.show();
    }

    public final void flagClass(String aName) {
        Intrinsics.checkNotNullParameter(aName, "aName");
        excludeActivity = aName;
    }

    public final String getBaseUrl(Context application, Activity activity, String flavor) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(flavor, "flavor");
        AppProtecttInteractor.INSTANCE.setBaseAppFlavors(flavor);
        try {
            ChannelDetails channelDetails = N5ObrQe.sf5h;
            if (channelDetails != null) {
                String customerbaseurl = channelDetails.getCustomerbaseurl();
                Intrinsics.checkNotNull(customerbaseurl);
                return customerbaseurl;
            }
            ihueSqAL(application, false);
            ChannelDetails channelDetails2 = N5ObrQe.sf5h;
            String customerbaseurl2 = channelDetails2 != null ? channelDetails2.getCustomerbaseurl() : null;
            Intrinsics.checkNotNull(customerbaseurl2);
            return customerbaseurl2;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, ihueSqAL, e10.toString(), null, 4, null);
            return "";
        }
    }

    public final String getExcludeActivity() {
        return excludeActivity;
    }

    public final boolean loggerProc() {
        try {
            return ANa7XE.osx7Pl0E().length() > 0 || ANa7XE.rD35B().length() > 0;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, ihueSqAL, e10.toString(), null, 4, null);
            return false;
        }
    }

    public final void openAllActivity(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0).applicationInfo;
            Intrinsics.checkNotNull(applicationInfo);
            String str = applicationInfo.sourceDir;
            String str2 = context.getApplicationContext().getApplicationInfo().sourceDir;
            Intrinsics.checkNotNull(str);
            ArrayList arrayListIhueSqAL = ihueSqAL(str);
            Intrinsics.checkNotNull(str2);
            ArrayList arrayListIhueSqAL2 = ihueSqAL(str2);
            if (rule == null) {
                NativeInteractor.INSTANCE.gett23(context, arrayListIhueSqAL.size(), arrayListIhueSqAL2.size());
                return;
            }
            HashMap map = MwFCYRl.aXYSYCVY;
            Z9.WK4bFH.aXYSYCVY(rule.getRuleid());
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            boolean z10 = nativeInteractor.getisSIPrt();
            boolean z11 = nativeInteractor.getisSApp(context);
            boolean zXtDvlagA = ANa7XE.xtDvlagA(context);
            if (Intrinsics.areEqual(str, str2) && arrayListIhueSqAL.size() == arrayListIhueSqAL2.size() && !z10 && !z11 && !zXtDvlagA) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                return;
            }
            String resultInfo = str + "|" + str2 + "|" + arrayListIhueSqAL.size() + "|" + arrayListIhueSqAL2.size() + "|" + z10 + "|" + z11 + "|" + zXtDvlagA + "|" + ANa7XE.asrpyB(context);
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LzHtV(rule, resultInfo, null), 2, null);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, ihueSqAL, e10.toString(), null, 4, null);
        }
    }

    public final void setExcludeActivity(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        excludeActivity = str;
    }

    public static void zhrt(String str) {
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object objStr498 = nativeInteractor.str498(NVYHbAY.yDLVZ(), nativeInteractor.ps(4));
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
                    ThreadsKt.thread$default(false, true, null, null, 0, RFQ3AA8.ihueSqAL, 29, null);
                } catch (Throwable unused) {
                }
                NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                nativeInteractor2.doStr497(NVYHbAY.yDLVZ(), nativeInteractor2.ps(5));
            } else {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Intrinsics.checkNotNull(objStr498, "null cannot be cast to non-null type android.content.pm.Signature");
                String strQ1ORKN = Ncz6mJ.q1ORKN((Signature) objStr498);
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
                        ThreadsKt.thread$default(false, true, null, null, 0, RFQ3AA8.ihueSqAL, 29, null);
                    } catch (Throwable unused2) {
                    }
                    NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                    nativeInteractor3.doStr497(NVYHbAY.yDLVZ(), nativeInteractor3.ps(6));
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(ihueSqAL, "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static final void ihueSqAL(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        INSTANCE.errorAlert(String.valueOf(i10.getTitle()), String.valueOf(i10.getMsg()));
    }

    public static final void ihueSqAL(DialogInterface dialogInterface, int i10) {
        List<ActivityManager.AppTask> appTasks;
        dialogInterface.dismiss();
        Iterator<Activity> it2 = AppProtecttInteractor.INSTANCE.getAddRunningActivity().iterator();
        while (it2.hasNext()) {
            it2.next().finish();
        }
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.finish();
        }
        Activity currentActivity2 = companion.getCurrentActivity();
        Object systemService = currentActivity2 != null ? currentActivity2.getSystemService("activity") : null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            Iterator<T> it3 = appTasks.iterator();
            while (it3.hasNext()) {
                ((ActivityManager.AppTask) it3.next()).finishAndRemoveTask();
            }
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.zip.ZipFile] */
    public static ArrayList ihueSqAL(String str) throws Throwable {
        Throwable th2;
        ?? r10;
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (file.exists() && file.length() != 0) {
            Object obj = null;
            ZipFile zipFile = null;
            ZipFile zipFile2 = null;
            try {
                try {
                    ZipFile zipFile3 = new ZipFile(file);
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile3.entries();
                        while (enumerationEntries.hasMoreElements()) {
                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                            if (!zipEntryNextElement.isDirectory()) {
                                String name = zipEntryNextElement.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt.startsWith$default(name, StringsKt.reversed((CharSequence) "/stessa").toString(), false, 2, (Object) null)) {
                                    Intrinsics.checkNotNull(zipEntryNextElement);
                                    arrayList.add(zipEntryNextElement);
                                } else {
                                    continue;
                                }
                            }
                        }
                        try {
                            zipFile3.close();
                            return arrayList;
                        } catch (IOException e10) {
                            LogUtil logUtil = LogUtil.INSTANCE;
                            String message = e10.getMessage();
                            LogUtil.error$default(logUtil, "Logger", "Error closing ZIP file: " + message, null, 4, null);
                            obj = message;
                            return arrayList;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        zipFile = zipFile3;
                        LogUtil.error$default(LogUtil.INSTANCE, "Logger", "Failed to parse ZIP: " + e.getMessage(), null, 4, null);
                        obj = zipFile;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                                obj = zipFile;
                            } catch (IOException e12) {
                                LogUtil logUtil2 = LogUtil.INSTANCE;
                                String message2 = e12.getMessage();
                                LogUtil.error$default(logUtil2, "Logger", "Error closing ZIP file: " + message2, null, 4, null);
                                obj = message2;
                            }
                        }
                        return arrayList;
                    } catch (Exception e13) {
                        e = e13;
                        zipFile2 = zipFile3;
                        LogUtil.error$default(LogUtil.INSTANCE, "Logger", "Unexpected ZIP error: " + e.getMessage(), null, 4, null);
                        obj = zipFile2;
                        if (zipFile2 != null) {
                            try {
                                zipFile2.close();
                                obj = zipFile2;
                            } catch (IOException e14) {
                                LogUtil logUtil3 = LogUtil.INSTANCE;
                                String message3 = e14.getMessage();
                                LogUtil.error$default(logUtil3, "Logger", "Error closing ZIP file: " + message3, null, 4, null);
                                obj = message3;
                            }
                        }
                        return arrayList;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r10 = zipFile3;
                        if (r10 == 0) {
                            throw th2;
                        }
                        try {
                            r10.close();
                            throw th2;
                        } catch (IOException e15) {
                            LogUtil.error$default(LogUtil.INSTANCE, "Logger", "Error closing ZIP file: " + e15.getMessage(), null, 4, null);
                            throw th2;
                        }
                    }
                } catch (IOException e16) {
                    e = e16;
                } catch (Exception e17) {
                    e = e17;
                }
            } catch (Throwable th4) {
                Object obj2 = obj;
                th2 = th4;
                r10 = obj2;
            }
        } else {
            LogUtil.error$default(LogUtil.INSTANCE, "Logger", "APK file missing or empty: " + str, null, 4, null);
            return arrayList;
        }
    }
}
