package p021ai.protectt.app.security.common.helper;

import Au.Bv3FS;
import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.Signature;
import android.content.res.Resources;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.LoggingService;
import klo.yui.bnm.NativeInteractor;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LoggingServiceUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;
import p133ea.RFQ3AA8;
import tf9n8a5.B7egvu;
import tf9n8a5.FOuNY;
import tf9n8a5.Gyx10a;
import tf9n8a5.LzHtV;
import tf9n8a5.MHwrO;
import tf9n8a5.MNBnd;
import tf9n8a5.PI2oT3rO;
import tf9n8a5.XR9Xco;
import tf9n8a5.XaeRKn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010*\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lai/protectt/app/security/common/helper/LoggingServiceUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "activity", "", "printLog", "(Landroid/content/Context;Landroid/app/Activity;)V", "", "input", "", "partOneGenR", "(Ljava/lang/String;Landroid/content/Context;)Z", "Ljava/io/File;", "file", "algorithmString", "hashFile", "(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "doLogging", "ihueSqAL", "Landroid/content/Context;", "getMcontext", "()Landroid/content/Context;", "setMcontext", "(Landroid/content/Context;)V", "mcontext", "zhrt", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "setMActivity", "(Landroid/app/Activity;)V", "mActivity", "yDLVZ", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", RkpDetection.RKP_TAG, "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoggingServiceUtil {

    /* JADX INFO: renamed from: ihueSqAL, reason: from kotlin metadata */
    public static Context mcontext;

    /* JADX INFO: renamed from: zhrt, reason: from kotlin metadata */
    public static Activity mActivity;
    public static final LoggingServiceUtil INSTANCE = new LoggingServiceUtil();

    /* JADX INFO: renamed from: yDLVZ, reason: from kotlin metadata */
    public static String TAG = "LoggingServiceUtil";

    private LoggingServiceUtil() {
    }

    public static final void access$appDebugging(LoggingServiceUtil loggingServiceUtil, Context context, Activity activity) {
        loggingServiceUtil.getClass();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LzHtV(activity, context, null), 2, null);
    }

    public static final /* synthetic */ void access$errorAlert(LoggingServiceUtil loggingServiceUtil, String str, String str2) {
        loggingServiceUtil.getClass();
        ihueSqAL(str, str2);
    }

    public static final void access$isDebugger(LoggingServiceUtil loggingServiceUtil, Activity activity, Context context) {
        loggingServiceUtil.getClass();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new Gyx10a(activity, context, null), 2, null);
    }

    public static final void access$startLogging(LoggingServiceUtil loggingServiceUtil, Activity activity) {
        loggingServiceUtil.getClass();
        try {
            if (Bv3FS.eszJ2B0a(activity, "ai.protectt.app.runtime.module.iop")) {
                activity.startService(new Intent(activity, (Class<?>) LoggingService.class));
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("LoggingService", e10.toString(), e10);
        }
    }

    public static final void access$verifyApplication(LoggingServiceUtil loggingServiceUtil) {
        loggingServiceUtil.getClass();
        if (ANa7XE.rE2D9ww().length() > 0) {
            ihueSqAL(ANa7XE.rE2D9ww());
        }
    }

    public static void ihueSqAL(String str) {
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
            LogUtil.INSTANCE.error(TAG, "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static final void zhrt(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        LoggingServiceUtil loggingServiceUtil = INSTANCE;
        String strValueOf = String.valueOf(i10.getTitle());
        String strValueOf2 = String.valueOf(i10.getMsg());
        loggingServiceUtil.getClass();
        ihueSqAL(strValueOf, strValueOf2);
    }

    public final void doLogging(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        OhhnIqrf ohhnIqrf = OhhnIqrf.njNibPNp;
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new XaeRKn(activity, context, null), 2, null);
        if (AppProtecttInteractor.INSTANCE.getTriggerCheck()) {
            Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new PI2oT3rO(null), 2, null);
            return;
        }
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        NVYHbAY.ihueSqAL((Application) applicationContext, null);
        Lx1jI.zDWsfFRp(ohhnIqrf, Q5YIo.aXYSYCVY(), null, new FOuNY(activity, context, null), 2, null);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        ihueSqAL(applicationContext2);
    }

    public final Activity getMActivity() {
        return mActivity;
    }

    public final Context getMcontext() {
        return mcontext;
    }

    public final String getTAG() {
        return TAG;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:112), block:B:23:0x006f */
    public final String hashFile(File file, String algorithmString) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        Exception exc;
        FileInputStream fileInputStream2;
        int i10;
        Intrinsics.checkNotNullParameter(algorithmString, "algorithmString");
        FileInputStream fileInputStream3 = null;
        try {
            if (file == null) {
                return "";
            }
            try {
                if (!file.exists()) {
                    return "";
                }
                MessageDigest messageDigest = MessageDigest.getInstance(algorithmString);
                fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                    Ref.IntRef intRef = new Ref.IntRef();
                    while (true) {
                        int i11 = fileInputStream2.read(bArr);
                        intRef.element = i11;
                        if (i11 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i11);
                    }
                    fileInputStream2.close();
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b10 : bArrDigest) {
                        String string = Integer.toString(b10 + UByte.MIN_VALUE, 16);
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                    }
                    String string2 = sb2.toString();
                    fileInputStream2.close();
                    return string2;
                } catch (Exception e10) {
                    exc = e10;
                }
            } catch (Exception e11) {
                exc = e11;
                fileInputStream2 = null;
            } catch (Throwable th3) {
                th2 = th3;
                if (fileInputStream3 == null) {
                    throw th2;
                }
                fileInputStream3.close();
                throw th2;
            }
            LogUtil.error$default(LogUtil.INSTANCE, TAG, exc.toString(), null, 4, null);
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
            fileInputStream3 = fileInputStream;
        }
    }

    public final boolean partOneGenR(String input, Context context) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (StringsKt.contains$default((CharSequence) input, (CharSequence) "L1", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) input, (CharSequence) "L2", false, 2, (Object) null)) {
                return false;
            }
            try {
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (!nativeInteractor.isMagiskMountPathIdentify() && nativeInteractor.printServerLog().length() <= 0) {
                    if (!Logger.INSTANCE.loggerProc()) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        if (!logUtil.propCheck() && !logUtil.appVerification(context)) {
                            return false;
                        }
                    }
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e10.toString(), null, 4, null);
            }
            return true;
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e11.toString(), null, 4, null);
            return false;
        }
    }

    public final void printLog(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            N5ObrQe.lDX89 = context;
            mcontext = context;
            mActivity = activity;
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new XR9Xco(activity, null), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("LoggingService", e10.toString(), e10);
        }
    }

    public final void setMActivity(Activity activity) {
        mActivity = activity;
    }

    public final void setMcontext(Context context) {
        mcontext = context;
    }

    public final void setTAG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TAG = str;
    }

    public static void ihueSqAL(Context context) {
        int identifier;
        Activity currentActivity;
        Activity currentActivity2;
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
                            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MNBnd(rule, context, null), 2, null);
                        } else if (ruleid != 250) {
                            if (ruleid == 1036 && !Intrinsics.areEqual(NativeInteractor.INSTANCE.sessionVerify(), "failed") && (currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity()) != null) {
                                currentActivity.runOnUiThread(new Runnable() { // from class: djbmyn.W7Cnq5
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LoggingServiceUtil.zhrt(rule);
                                    }
                                });
                            }
                        } else {
                            NativeInteractor nativeInteractor3 = NativeInteractor.INSTANCE;
                            if (!Intrinsics.areEqual(nativeInteractor3.getDetectIsFridaRunning(), nativeInteractor3.getStrF1()) && (currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity()) != null) {
                                currentActivity2.runOnUiThread(new Runnable() { // from class: djbmyn.GU39Hcg
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LoggingServiceUtil.ihueSqAL(rule);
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

    public static final void ihueSqAL(Rule i10) {
        Intrinsics.checkNotNullParameter(i10, "$i");
        LoggingServiceUtil loggingServiceUtil = INSTANCE;
        String strValueOf = String.valueOf(i10.getTitle());
        String strValueOf2 = String.valueOf(i10.getMsg());
        loggingServiceUtil.getClass();
        ihueSqAL(strValueOf, strValueOf2);
    }

    public static void ihueSqAL(String str, String str2) {
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(companion.getCurrentActivity()).create();
        alertDialogCreate.setTitle(str);
        alertDialogCreate.setMessage(str2);
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setButton(-1, NativeInteractor.INSTANCE.str2(), new DialogInterface.OnClickListener() { // from class: djbmyn.HicDZW
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LoggingServiceUtil.ihueSqAL(dialogInterface, i10);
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
}
