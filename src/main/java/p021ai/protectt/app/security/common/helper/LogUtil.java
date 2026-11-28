package p021ai.protectt.app.security.common.helper;

import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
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
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;
import p133ea.RFQ3AA8;
import p497q7.SFMiYa;
import tf9n8a5.B7egvu;
import tf9n8a5.D4KLUvX;
import tf9n8a5.FjpcyPCD;
import tf9n8a5.HUx1xD;
import tf9n8a5.MCUSO;
import tf9n8a5.MHwrO;
import tf9n8a5.O4Wup9pT;
import tf9n8a5.QLaNltKD;
import tf9n8a5.TYys0Y;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\tJ!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\n\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00072\n\u0010\u0011\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)R\u001a\u0010.\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lai/protectt/app/security/common/helper/LogUtil;", "", "<init>", "()V", "", "Tag", "message", "", SFMiYa.KEY_SEATS_INFO, "(Ljava/lang/String;Ljava/lang/String;)V", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", AddMoneyConstants.THIRD_PARTY_ERROR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "errorRootBeer", "exception", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Lcom/android/volley/VolleyError;", "printVolleyError", "(Lcom/android/volley/VolleyError;)V", SFMiYa.PARAM_TYPE_OBJECT, "printObject", "(Ljava/lang/Object;)V", "printException", "(Ljava/lang/Exception;)V", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "activity", "doLogging", "(Landroid/content/Context;Landroid/app/Activity;)V", "isDebugger", "(Landroid/app/Activity;Landroid/content/Context;)V", "", "propCheck", "()Z", "appVerification", "(Landroid/content/Context;)Z", "isSoFileExit", "(Landroid/content/Context;)V", "ihueSqAL", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LogUtil {
    public static final LogUtil INSTANCE = new LogUtil();

    /* JADX INFO: renamed from: ihueSqAL, reason: from kotlin metadata */
    public static final String TAG = "LogUtil";

    private LogUtil() {
    }

    public static final void access$appDebugging(LogUtil logUtil, Context context, Activity activity) {
        logUtil.getClass();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new QLaNltKD(activity, context, null), 2, null);
    }

    public static final /* synthetic */ void access$errorAlert(LogUtil logUtil, String str, String str2) {
        logUtil.getClass();
        ihueSqAL(str, str2);
    }

    public static final void access$loggingLogUtils(LogUtil logUtil, Context context, Activity activity) {
        logUtil.getClass();
        OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new tf9n8a5.Q5YIo(activity, context, null), 2, null);
        if (AppProtecttInteractor.INSTANCE.getTriggerCheck()) {
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new FjpcyPCD(null), 2, null);
            return;
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        NVYHbAY.ihueSqAL((Application) applicationContext, null);
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new HUx1xD(activity, context, null), 2, null);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        logUtil.ihueSqAL(applicationContext2);
    }

    public static final void access$verifyApplication(LogUtil logUtil) {
        logUtil.getClass();
        if (ANa7XE.rE2D9ww().length() > 0) {
            logUtil.ihueSqAL(ANa7XE.rE2D9ww());
        }
    }

    public static /* synthetic */ void error$default(LogUtil logUtil, String str, String str2, Exception exc, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            exc = null;
        }
        logUtil.error(str, str2, exc);
    }

    public static final void zhrt(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        LogUtil logUtil = INSTANCE;
        String strValueOf = String.valueOf(i10.getTitle());
        String strValueOf2 = String.valueOf(i10.getMsg());
        logUtil.getClass();
        ihueSqAL(strValueOf, strValueOf2);
    }

    public final boolean appVerification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Ncz6mJ.oFBLnx7(context)) {
                return true;
            }
            List listOsx7Pl0E = O4Wup9pT.eszJ2B0a.osx7Pl0E(context);
            int size = listOsx7Pl0E.size();
            for (int i10 = 0; i10 < size; i10++) {
                PackageInfo packageInfo = (PackageInfo) listOsx7Pl0E.get(i10);
                for (String str : NativeInteractor.INSTANCE.knownUnsecuredAppsPackages()) {
                    if (Intrinsics.areEqual(str, packageInfo.packageName)) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            error$default(this, TAG, e10.toString(), null, 4, null);
        }
        return false;
    }

    public final void doLogging(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        N5ObrQe.lDX89 = context;
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new TYys0Y(activity, context, null), 2, null);
    }

    public final void error(String Tag, String e10, Exception ex) {
        Intrinsics.checkNotNullParameter(Tag, "Tag");
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    public final void errorRootBeer(String Tag, String e10) {
        Intrinsics.checkNotNullParameter(Tag, "Tag");
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    public final void exception(String Tag, Exception e10) {
        Intrinsics.checkNotNullParameter(Tag, "Tag");
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    public final String getTAG() {
        return TAG;
    }

    public final void ihueSqAL(Context context) {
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
                    if (ANa7XE.rE2D9ww().length() > 0) {
                        ihueSqAL(ANa7XE.rE2D9ww());
                    }
                    List<Rule> ruleList = rulesConfigResponse.getRuleList();
                    Intrinsics.checkNotNull(ruleList);
                    for (final Rule rule : ruleList) {
                        int ruleid = rule.getRuleid();
                        if (ruleid == 47) {
                            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new D4KLUvX(rule, context, null), 2, null);
                        } else if (ruleid == 250) {
                            NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                            if (!Intrinsics.areEqual(nativeInteractor3.getDetectIsFridaRunning(), nativeInteractor3.getStrF1())) {
                                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity);
                                currentActivity.runOnUiThread(new Runnable() { // from class: djbmyn.AAnYcst
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LogUtil.ihueSqAL(rule);
                                    }
                                });
                            }
                        } else if (ruleid == 1036 && !Intrinsics.areEqual(NativeInteractor.INSTANCE.sessionVerify(), "failed")) {
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: djbmyn.MY3jR
                                @Override // java.lang.Runnable
                                public final void run() {
                                    LogUtil.zhrt(rule);
                                }
                            });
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

    public final void info(String Tag, String message) {
        Intrinsics.checkNotNullParameter(Tag, "Tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final void isDebugger(Activity activity, Context context) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MCUSO(activity, context, null), 2, null);
    }

    public final void isSoFileExit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        B7egvu.eszJ2B0a();
    }

    public final void printException(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        exception.toString();
    }

    public final void printVolleyError(VolleyError e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        error(TAG, "Exception :: " + e10.getMessage(), e10);
    }

    public final boolean propCheck() {
        return ANa7XE.eLbhX59K();
    }

    public final void printObject(Object object) {
    }

    public static final void ihueSqAL(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        LogUtil logUtil = INSTANCE;
        String strValueOf = String.valueOf(i10.getTitle());
        String strValueOf2 = String.valueOf(i10.getMsg());
        logUtil.getClass();
        ihueSqAL(strValueOf, strValueOf2);
    }

    public static void ihueSqAL(String str, String str2) {
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(companion.getCurrentActivity()).create();
        alertDialogCreate.setTitle(str);
        alertDialogCreate.setMessage(str2);
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setButton(-1, NativeInteractor.INSTANCE.str2(), new DialogInterface.OnClickListener() { // from class: djbmyn.RFQ3AA8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LogUtil.ihueSqAL(dialogInterface, i10);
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

    public final void ihueSqAL(String str) {
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Object objStr498 = nativeInteractor.str498(NVYHbAY.yDLVZ(), nativeInteractor.ps(15));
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
                nativeInteractor2.doStr497(NVYHbAY.yDLVZ(), nativeInteractor2.ps(16));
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
                    nativeInteractor3.doStr497(NVYHbAY.yDLVZ(), nativeInteractor3.ps(17));
                }
            }
        } catch (Exception e10) {
            error$default(this, TAG, "Exception :: " + e10.getMessage(), null, 4, null);
        }
    }
}
