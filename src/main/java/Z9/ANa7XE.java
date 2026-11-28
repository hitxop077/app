package Z9;

import Jq.nWf.npHpAFFKC;
import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.res.AssetManager;
import android.icu.text.SimpleDateFormat;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.system.Os;
import android.util.Base64;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import ebfs.YHTVA;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AdaptiveConfigResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ANa7XE {
    public static kotlinx.coroutines.IDClkQ0 eLbhX59K;
    public static final kotlinx.coroutines.QLaNltKD jdF33N;
    public static Rule mTWLV;
    public static final Regex nyeBEo;
    public static Rule rJCQt16;
    public static long sMxPLer;
    public static SUkpKn2 wtGiK9b;
    public static boolean zDWsfFRp;
    public static final ANa7XE eszJ2B0a = new ANa7XE();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static final ArrayList ivfTYNl = new ArrayList();
    public static final ArrayList osx7Pl0E = new ArrayList();
    public static final ArrayList dUI84 = new ArrayList();
    public static final ArrayList oZ7qYn = new ArrayList();
    public static final HashMap rjljd6i = new HashMap();
    public static final ArrayList zPJpxWz = new ArrayList();
    public static final ArrayList qLLw0g = new ArrayList();
    public static final ArrayList q1ORKN = new ArrayList();
    public static final HashMap uTIfLNK0 = new HashMap();
    public static final HashMap uYRSwDm = new HashMap();
    public static final HashMap yxejkub = new HashMap();
    public static final ArrayList jAM6dcNA = new ArrayList();
    public static final ArrayList rtsRj = new ArrayList();
    public static final ArrayList oyaOvpOs = new ArrayList();
    public static final ArrayList n84TFkA9 = new ArrayList();
    public static boolean bsO5Vo = true;
    public static String c1pvtY = "";
    public static final FjpcyPCD eImdmIyv = new FjpcyPCD();
    public static final Lazy mK94T = LazyKt.lazy(V1NyTkH.ihueSqAL);
    public static final YHTVA eTQUrp = new YHTVA();

    static {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String upperCase = MODEL.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        nyeBEo = new Regex(Regex.INSTANCE.escape(StringsKt.removePrefix(upperCase, (CharSequence) "SM-")) + "KSU\\d", RegexOption.IGNORE_CASE);
        jdF33N = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null)));
    }

    public static HashMap aB0u11() {
        return rjljd6i;
    }

    public static boolean aNB31q(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        return Intrinsics.areEqual(rule.getBootCheckerFlag(), "Y");
    }

    public static void aXYSYCVY(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new M5kWDf(rule, null), 2, null);
    }

    public static void ajI4U(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GUko5pr(rule, null), 2, null);
    }

    public static final void akPTh9t(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static SUkpKn2 asrpyB(Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        SUkpKn2 sUkpKn2 = wtGiK9b;
        if (sUkpKn2 != null) {
            return sUkpKn2;
        }
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        int i10 = Build.VERSION.SDK_INT;
        String installingPackageName = i10 >= 30 ? packageManager.getInstallSourceInfo(context.getPackageName()).getInstallingPackageName() : packageManager.getInstallerPackageName(context.getPackageName());
        if (i10 >= 30) {
            InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(context.getPackageName());
            Intrinsics.checkNotNullExpressionValue(installSourceInfo, "getInstallSourceInfo(...)");
            String initiatingPackageName = installSourceInfo.getInitiatingPackageName();
            String originatingPackageName = installSourceInfo.getOriginatingPackageName();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            arrayList.add(String.valueOf(initiatingPackageName));
            arrayList.add(String.valueOf(originatingPackageName));
            String str = simpleDateFormat.format(new Date(packageInfo.firstInstallTime));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(str);
            String str2 = simpleDateFormat.format(new Date(packageInfo.lastUpdateTime));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            arrayList.add(str2);
        } else {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(context.getPackageName(), 0);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            String str3 = simpleDateFormat2.format(new Date(packageInfo2.firstInstallTime));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            arrayList.add(str3);
            String str4 = simpleDateFormat2.format(new Date(packageInfo2.lastUpdateTime));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            arrayList.add(str4);
        }
        wtGiK9b = new SUkpKn2(installingPackageName, arrayList);
        return new SUkpKn2(installingPackageName, arrayList);
    }

    public static void ax4dV(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            String str = NativeInteractor.INSTANCE.getcachedRMPM();
            LogUtil.INSTANCE.getClass();
            if (!Intrinsics.areEqual(str, "G")) {
                Ncz6mJ.xAepMXB(rule, str);
            } else {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static boolean bJd1xA() {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        Intrinsics.checkNotNull(attestationResponse);
        if (!Intrinsics.areEqual(attestationResponse.getAttestationResInfo(), NativeInteractor.INSTANCE.str305())) {
            LogUtil.INSTANCE.getClass();
            return true;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        f4bPf();
        ueK9oLv();
        logUtil.getClass();
        return f4bPf() || ueK9oLv() || AttestationHelper.INSTANCE.getCertificateException().length() > 0;
    }

    public static String bYzRfh(String str) {
        try {
            return NativeInteractor.INSTANCE.systemPropertyNative(str);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
            return "";
        }
    }

    public static void baBvqf(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(jdF33N, null, null, new D49PXsbM(rule, null), 3, null);
    }

    public static void bsO5Vo(int i10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new PmBelf((i10 & 2) == 0, (i10 & 1) == 0, null), 2, null);
    }

    public static String bzHsCEa(Context context) {
        try {
            Class<?> superclass = context.getApplicationContext().getClass();
            while (true) {
                if ((superclass != null ? superclass.getSuperclass() : null) == null) {
                    return "";
                }
                if (Intrinsics.areEqual(superclass.getSuperclass(), Application.class)) {
                    String name = superclass.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return name;
                }
                superclass = superclass.getSuperclass();
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static void c1pvtY(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Sk4GIh(rule, null), 2, null);
    }

    public static void cNOKsX(Context context, final Rule rule) {
        xu.N1vNRFSd n1vNRFSd;
        xu.N1vNRFSd n1vNRFSd2;
        xu.N1vNRFSd n1vNRFSd3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        zPJpxWz.clear();
        int i10 = 0;
        try {
            try {
                try {
                    ArrayList arrayListSxIF4R1 = sxIF4R1();
                    if (!arrayListSxIF4R1.isEmpty()) {
                        PackageManager packageManager = context.getPackageManager();
                        Intent intent = new Intent("android.intent.action.MAIN");
                        intent.addCategory("android.intent.category.INFO");
                        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 131072);
                        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                        Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
                        while (it2.hasNext()) {
                            String str = it2.next().activityInfo.packageName;
                            if (arrayListSxIF4R1.contains(str)) {
                                ArrayList arrayList = zPJpxWz;
                                if (arrayList.contains(str)) {
                                    continue;
                                } else {
                                    Intent intent2 = new Intent("android.intent.action.MAIN");
                                    intent2.addCategory("android.intent.category.LAUNCHER");
                                    intent2.setPackage(str);
                                    List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent2, 131072);
                                    Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
                                    if (listQueryIntentActivities2.isEmpty()) {
                                        Intrinsics.checkNotNull(str);
                                        arrayList.add(str);
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = zPJpxWz;
                    if (arrayList2.isEmpty()) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        LogUtil.INSTANCE.getClass();
                    } else {
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(rule, arrayList2.toString());
                        LogUtil logUtil = LogUtil.INSTANCE;
                        arrayList2.toString();
                        logUtil.getClass();
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2.clear();
                        if (pGHyP() && (n1vNRFSd3 = V9.CuakH3s9.cn2fu) != null && n1vNRFSd3.fdmP9GD.size() != 0) {
                            n1vNRFSd3.fdmP9GD.clear();
                            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity);
                            currentActivity.runOnUiThread(new Runnable() { // from class: Z9.OhhnIqrf
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ANa7XE.gOqrBax(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (pGHyP()) {
                        final xu.N1vNRFSd n1vNRFSd4 = V9.CuakH3s9.cn2fu;
                        if (n1vNRFSd4 != null && !arrayList2.isEmpty()) {
                            n1vNRFSd4.fdmP9GD.clear();
                            int size = arrayList2.size();
                            while (i10 < size) {
                                Object obj = arrayList2.get(i10);
                                i10++;
                                String str2 = (String) obj;
                                if (!n1vNRFSd4.fdmP9GD.contains(str2)) {
                                    n1vNRFSd4.fdmP9GD.add(str2);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.FjjWA4N
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ANa7XE.d3penA(n1vNRFSd4);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO);
                        final xu.N1vNRFSd n1vNRFSd5 = ic4QO.jAM6dcNA;
                        if (n1vNRFSd5 != null) {
                            n1vNRFSd5.fdmP9GD.clear();
                            int size2 = arrayList2.size();
                            while (i10 < size2) {
                                Object obj2 = arrayList2.get(i10);
                                i10++;
                                String str3 = (String) obj2;
                                if (!n1vNRFSd5.fdmP9GD.contains(str3)) {
                                    n1vNRFSd5.fdmP9GD.add(str3);
                                }
                            }
                            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity3 != null) {
                                currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.Ctz0A
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ANa7XE.n40GqHTQ(n1vNRFSd5);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Gson gson = new Gson();
                    ArrayList arrayList3 = zPJpxWz;
                    String json = gson.toJson(arrayList3);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json);
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    Objects.toString(arrayList3);
                    logUtil2.getClass();
                } catch (Throwable th2) {
                    try {
                        ArrayList arrayList4 = zPJpxWz;
                        if (arrayList4.isEmpty()) {
                            Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                            LogUtil.INSTANCE.getClass();
                        } else {
                            Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.xAepMXB(rule, arrayList4.toString());
                            LogUtil logUtil3 = LogUtil.INSTANCE;
                            arrayList4.toString();
                            logUtil3.getClass();
                        }
                        if (arrayList4.isEmpty()) {
                            arrayList4.clear();
                            if (pGHyP() && (n1vNRFSd = V9.CuakH3s9.cn2fu) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                                n1vNRFSd.fdmP9GD.clear();
                                Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity4);
                                currentActivity4.runOnUiThread(new Runnable() { // from class: Z9.OhhnIqrf
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ANa7XE.gOqrBax(rule);
                                    }
                                });
                            }
                            LogUtil.INSTANCE.getClass();
                            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                            throw th2;
                        }
                        if (pGHyP()) {
                            final xu.N1vNRFSd n1vNRFSd6 = V9.CuakH3s9.cn2fu;
                            if (n1vNRFSd6 != null && !arrayList4.isEmpty()) {
                                n1vNRFSd6.fdmP9GD.clear();
                                int size3 = arrayList4.size();
                                while (i10 < size3) {
                                    Object obj3 = arrayList4.get(i10);
                                    i10++;
                                    String str4 = (String) obj3;
                                    if (!n1vNRFSd6.fdmP9GD.contains(str4)) {
                                        n1vNRFSd6.fdmP9GD.add(str4);
                                    }
                                }
                                Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity5);
                                currentActivity5.runOnUiThread(new Runnable() { // from class: Z9.FjjWA4N
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ANa7XE.d3penA(n1vNRFSd6);
                                    }
                                });
                            }
                        } else {
                            Ic4QO ic4QO2 = N5ObrQe.b21f;
                            Intrinsics.checkNotNull(ic4QO2);
                            final xu.N1vNRFSd n1vNRFSd7 = ic4QO2.jAM6dcNA;
                            if (n1vNRFSd7 != null) {
                                n1vNRFSd7.fdmP9GD.clear();
                                int size4 = arrayList4.size();
                                while (i10 < size4) {
                                    Object obj4 = arrayList4.get(i10);
                                    i10++;
                                    String str5 = (String) obj4;
                                    if (!n1vNRFSd7.fdmP9GD.contains(str5)) {
                                        n1vNRFSd7.fdmP9GD.add(str5);
                                    }
                                }
                                Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                if (currentActivity6 != null) {
                                    currentActivity6.runOnUiThread(new Runnable() { // from class: Z9.Ctz0A
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ANa7XE.n40GqHTQ(n1vNRFSd7);
                                        }
                                    });
                                }
                            }
                        }
                        Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                        Gson gson2 = new Gson();
                        ArrayList arrayList5 = zPJpxWz;
                        String json2 = gson2.toJson(arrayList5);
                        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                        Ncz6mJ.xAepMXB(rule, json2);
                        LogUtil logUtil4 = LogUtil.INSTANCE;
                        Objects.toString(arrayList5);
                        logUtil4.getClass();
                        throw th2;
                    } catch (Exception e10) {
                        LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                LogUtil logUtil5 = LogUtil.INSTANCE;
                LogUtil.error$default(logUtil5, "ScanCore", String.valueOf(e11.getMessage()), null, 4, null);
                ArrayList arrayList6 = zPJpxWz;
                if (arrayList6.isEmpty()) {
                    Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                    logUtil5.getClass();
                } else {
                    Ncz6mJ ncz6mJ8 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(rule, arrayList6.toString());
                    arrayList6.toString();
                    logUtil5.getClass();
                }
                if (arrayList6.isEmpty()) {
                    arrayList6.clear();
                    if (pGHyP() && (n1vNRFSd2 = V9.CuakH3s9.cn2fu) != null && n1vNRFSd2.fdmP9GD.size() != 0) {
                        n1vNRFSd2.fdmP9GD.clear();
                        Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity7);
                        currentActivity7.runOnUiThread(new Runnable() { // from class: Z9.OhhnIqrf
                            @Override // java.lang.Runnable
                            public final void run() {
                                ANa7XE.gOqrBax(rule);
                            }
                        });
                    }
                    logUtil5.getClass();
                    Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                    return;
                }
                if (pGHyP()) {
                    final xu.N1vNRFSd n1vNRFSd8 = V9.CuakH3s9.cn2fu;
                    if (n1vNRFSd8 != null && !arrayList6.isEmpty()) {
                        n1vNRFSd8.fdmP9GD.clear();
                        int size5 = arrayList6.size();
                        while (i10 < size5) {
                            Object obj5 = arrayList6.get(i10);
                            i10++;
                            String str6 = (String) obj5;
                            if (!n1vNRFSd8.fdmP9GD.contains(str6)) {
                                n1vNRFSd8.fdmP9GD.add(str6);
                            }
                        }
                        Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity8);
                        currentActivity8.runOnUiThread(new Runnable() { // from class: Z9.FjjWA4N
                            @Override // java.lang.Runnable
                            public final void run() {
                                ANa7XE.d3penA(n1vNRFSd8);
                            }
                        });
                    }
                } else {
                    Ic4QO ic4QO3 = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO3);
                    final xu.N1vNRFSd n1vNRFSd9 = ic4QO3.jAM6dcNA;
                    if (n1vNRFSd9 != null) {
                        n1vNRFSd9.fdmP9GD.clear();
                        int size6 = arrayList6.size();
                        while (i10 < size6) {
                            Object obj6 = arrayList6.get(i10);
                            i10++;
                            String str7 = (String) obj6;
                            if (!n1vNRFSd9.fdmP9GD.contains(str7)) {
                                n1vNRFSd9.fdmP9GD.add(str7);
                            }
                        }
                        Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity9 != null) {
                            currentActivity9.runOnUiThread(new Runnable() { // from class: Z9.Ctz0A
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ANa7XE.n40GqHTQ(n1vNRFSd9);
                                }
                            });
                        }
                    }
                }
                Ncz6mJ ncz6mJ9 = Ncz6mJ.eszJ2B0a;
                Gson gson3 = new Gson();
                ArrayList arrayList7 = zPJpxWz;
                String json3 = gson3.toJson(arrayList7);
                Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                Ncz6mJ.xAepMXB(rule, json3);
                LogUtil logUtil6 = LogUtil.INSTANCE;
                Objects.toString(arrayList7);
                logUtil6.getClass();
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e12.toString(), null, 4, null);
        }
    }

    public static void cSo0B(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            HashMap map = new HashMap();
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            List<InputMethodInfo> enabledInputMethodList = ((InputMethodManager) systemService).getEnabledInputMethodList();
            Intrinsics.checkNotNullExpressionValue(enabledInputMethodList, "getEnabledInputMethodList(...)");
            for (InputMethodInfo inputMethodInfo : enabledInputMethodList) {
                String str = inputMethodInfo.getServiceInfo().applicationInfo.packageName;
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Intrinsics.checkNotNull(str);
                String strAkPTh9t = Ncz6mJ.akPTh9t(str);
                if (!Intrinsics.areEqual(strAkPTh9t, "SAFE")) {
                    ArrayList arrayList = new ArrayList();
                    List<Params> addparmsList = rule.getAddparmsList();
                    if (addparmsList == null || addparmsList.isEmpty()) {
                        map.put(str, strAkPTh9t);
                        LogUtil logUtil = LogUtil.INSTANCE;
                        String packageName = inputMethodInfo.getServiceInfo().applicationInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                        Ncz6mJ.ax4dV(packageName);
                        logUtil.getClass();
                    } else {
                        List<Params> addparmsList2 = rule.getAddparmsList();
                        if (addparmsList2 != null) {
                            Iterator<T> it2 = addparmsList2.iterator();
                            while (it2.hasNext()) {
                                String addpar1 = ((Params) it2.next()).getAddpar1();
                                Intrinsics.checkNotNull(addpar1);
                                arrayList.add(addpar1);
                            }
                        }
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        new Gson().toJson(arrayList);
                        logUtil2.getClass();
                        if (arrayList.contains(StringsKt.trim((CharSequence) strAkPTh9t).toString())) {
                            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                            String packageName2 = inputMethodInfo.getServiceInfo().applicationInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                            Ncz6mJ.ax4dV(packageName2);
                        } else {
                            map.put(str, strAkPTh9t);
                            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                            String packageName3 = inputMethodInfo.getServiceInfo().applicationInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                            Ncz6mJ.ax4dV(packageName3);
                        }
                    }
                }
            }
            if (map.isEmpty()) {
                Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            } else {
                String json = new Gson().toJson(map);
                Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                Intrinsics.checkNotNull(json);
                Ncz6mJ.xAepMXB(rule, json);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
        }
    }

    public static void ceTXybVl(String str, String str2) {
        try {
            if (str == null) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                String str3 = (attestationResponse != null ? attestationResponse.getAttestationResInfo() : null) + "#" + str2;
                Rule ruleJAMNa31d = jAMNa31d(245);
                if (ruleJAMNa31d != null) {
                    Ncz6mJ.xAepMXB(ruleJAMNa31d, str3);
                    return;
                }
                return;
            }
            String strSubstring = str.substring(1, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) StringsKt.trim((String) it2.next(), Typography.quote)).toString());
            }
            if (arrayList.size() == 3) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            AttestationResponse attestationResponse2 = N5ObrQe.wcGR8U;
            String str4 = (attestationResponse2 != null ? attestationResponse2.getAttestationResInfo() : null) + "#" + arrayList;
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (arrayList.contains(nativeInteractor.ps(40))) {
                Rule ruleJAMNa31d2 = jAMNa31d(241);
                if (ruleJAMNa31d2 != null) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(ruleJAMNa31d2.getRuleid(), ruleJAMNa31d2);
                }
            } else {
                Rule ruleJAMNa31d3 = jAMNa31d(241);
                if (ruleJAMNa31d3 != null) {
                    Ncz6mJ.xAepMXB(ruleJAMNa31d3, str4);
                }
            }
            if (arrayList.contains(nativeInteractor.ps(41))) {
                Rule ruleJAMNa31d4 = jAMNa31d(244);
                if (ruleJAMNa31d4 == null) {
                    return;
                }
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(ruleJAMNa31d4.getRuleid(), ruleJAMNa31d4);
            } else {
                Rule ruleJAMNa31d5 = jAMNa31d(244);
                if (ruleJAMNa31d5 != null) {
                    Ncz6mJ.xAepMXB(ruleJAMNa31d5, str4);
                }
            }
            if (!arrayList.contains(nativeInteractor.ps(42))) {
                Rule ruleJAMNa31d6 = jAMNa31d(245);
                if (ruleJAMNa31d6 != null) {
                    Ncz6mJ.xAepMXB(ruleJAMNa31d6, str4);
                    return;
                }
                return;
            }
            Rule ruleJAMNa31d7 = jAMNa31d(245);
            if (ruleJAMNa31d7 != null) {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(ruleJAMNa31d7.getRuleid(), ruleJAMNa31d7);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static String cn2fu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("ap_integrity_cred.json", HawkEyeUtils.FILE_NAME);
        StringBuilder sb2 = new StringBuilder();
        try {
            InputStream inputStreamOpen = context.getAssets().open("ap_integrity_cred.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\n");
            }
            bufferedReader.close();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) "appprotectt_integrityconfig", false, 2, (Object) null)) {
                return new JSONObject(string).getString("appprotectt_integrityconfig");
            }
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 2);
        } catch (IOException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static final void d3penA(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static boolean dSqtT() throws Throwable {
        boolean zAreEqual;
        LogUtil logUtil = LogUtil.INSTANCE;
        jwHWK();
        logUtil.getClass();
        if (jwHWK()) {
            boolean zOZuW0 = oZuW0(null);
            boolean zTLvuDX9 = tLvuDX9(null);
            try {
                zAreEqual = Intrinsics.areEqual("1", NativeInteractor.INSTANCE.systemPropertyNative("ro.build.selinux"));
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("isSelinuxFlagInEnabled", "Exception occured :", e10);
                zAreEqual = false;
            }
            if (zOZuW0 || zAreEqual || zTLvuDX9) {
                LogUtil.INSTANCE.getClass();
                return true;
            }
        }
        return false;
    }

    public static String dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() != 0) {
                    return "?";
                }
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return "2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return "3G";
                    case 13:
                    case 18:
                    case 19:
                        return "4G";
                    case 20:
                        return "5G";
                    default:
                        return "eles-" + activeNetworkInfo.getSubtype();
                }
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e.toString(), null, 4, null);
                return "?";
            }
            return Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "?";
        }
    }

    public static void dhljW() {
        if (aXYSYCVY.compareAndSet(false, true)) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.TIME_SET");
                intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter.addAction("android.intent.action.TIME_CHANGED");
                if (Build.VERSION.SDK_INT >= 33) {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    NVYHbAY.yDLVZ().registerReceiver(eTQUrp, intentFilter, 2);
                } else {
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    NVYHbAY.yDLVZ().registerReceiver(eTQUrp, intentFilter);
                }
            } catch (Exception e10) {
                aXYSYCVY.set(false);
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            }
        }
    }

    public static void e0iijGfH(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new D4KLUvX(context, rule, arrayList, arrayList2, new HashMap(), arrayList3, null), 2, null);
    }

    public static ArrayList e13FQ6() {
        return qLLw0g;
    }

    public static void eImdmIyv(Rule rule, ArrayList arrayList) throws PackageManager.NameNotFoundException {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            if (vY04b(str)) {
                arrayList2.add(str);
                LogUtil.INSTANCE.getClass();
            }
        }
        if (arrayList2.isEmpty()) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Ncz6mJ.xAepMXB(rule, arrayList2 + " is exists|" + asrpyB(NVYHbAY.yDLVZ()));
    }

    public static boolean eLbhX59K() {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (!Intrinsics.areEqual(bYzRfh(nativeInteractor.prop1()), "-1") && !Intrinsics.areEqual(bYzRfh(nativeInteractor.prop2()), "-1") && !Intrinsics.areEqual(bYzRfh(nativeInteractor.prop3()), "-1")) {
            return false;
        }
        LogUtil.INSTANCE.getClass();
        return true;
    }

    public static String eS7gMnr(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            Integer numValueOf = networkCapabilities != null ? Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps() / 1000) : null;
            Integer numValueOf2 = networkCapabilities != null ? Integer.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps()) : null;
            return (numValueOf != null ? numValueOf.intValue() : 0) + " Mbps|" + (numValueOf2 != null ? numValueOf2.intValue() : 0);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "?";
        }
    }

    public static void eTQUrp(Activity currentActivity, Rule rule) {
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ZzUok5(currentActivity, rule, null), 2, null);
    }

    public static void egsKh(Runnable runnable, VolleyError volleyError) {
        NetworkResponse networkResponse;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (volleyError != null) {
            try {
                if (StringsKt.contains$default((CharSequence) volleyError.toString(), (CharSequence) "com.android.volley.TimeoutError", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) volleyError.toString(), (CharSequence) "java.net.UnknownHostException", false, 2, (Object) null) || ((networkResponse = volleyError.networkResponse) != null && networkResponse.statusCode == 502)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new IGWlX(runnable, null), 2, null);
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            }
        }
    }

    public static void elpzZmY(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JyjRhy(rule, null), 2, null);
    }

    public static void eszJ2B0a(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new X7A0Z9c(rule, null), 2, null);
    }

    public static boolean f4bPf() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U == null) {
                return false;
            }
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            Intrinsics.checkNotNull(attestationResponse);
            if (!Intrinsics.areEqual(attestationResponse.getAttestationResInfo(), NativeInteractor.INSTANCE.str305())) {
                return false;
            }
            AttestationHelper.Companion companion = AttestationHelper.INSTANCE;
            return companion.getAsopCert().length() > 0 || !companion.getBypassCheck().isEmpty() || companion.getCertificateException().length() > 0;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static void fDw2PHn(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ArqY6z(rule, null), 2, null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static boolean fIz14cTt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(PaytmDbTables$ContactLogColumns.USER);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.UserManager");
        return !((UserManager) systemService).isSystemUser();
    }

    public static void fJF5ikJ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            try {
                LogUtil.INSTANCE.getClass();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setData(Uri.parse(url));
                fc6oya3h.RFQ3AA8.rJCQt16(context, intent, new Bundle());
            } catch (Exception unused) {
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
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                nativeInteractor.dotoast496(applicationContext, nativeInteractor.ps(37));
            }
        } catch (Throwable unused2) {
            NativeInteractor nativeInteractor2 = NativeInteractor.INSTANCE;
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            nativeInteractor2.dotoast496(applicationContext2, nativeInteractor2.ps(37));
        }
    }

    public static void fk0tr(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            view.setImportantForAccessibility(0);
            if (Build.VERSION.SDK_INT >= 26) {
                view.setImportantForAutofill(0);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
        }
    }

    public static String g6RGH0() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U == null) {
                return "";
            }
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            Intrinsics.checkNotNull(attestationResponse);
            String attestationResInfo = attestationResponse.getAttestationResInfo();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (!Intrinsics.areEqual(attestationResInfo, nativeInteractor.str305())) {
                return "";
            }
            AttestationResponse attestationResponse2 = N5ObrQe.wcGR8U;
            Intrinsics.checkNotNull(attestationResponse2);
            boolean z10 = false;
            if ((StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(43), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(44), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(45), false, 2, (Object) null)) && StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListDigests(), (CharSequence) nativeInteractor.ps(43), false, 2, (Object) null)) {
                z10 = true;
            }
            String strR5PETn = r5PETn();
            if ((!z10 && strR5PETn.length() <= 0) || Intrinsics.areEqual(nativeInteractor.sessionVerify(), "failed")) {
                return "";
            }
            String json = new Gson().toJson(attestationResponse2);
            String strSessionVerify = nativeInteractor.sessionVerify();
            if (strR5PETn.length() == 0) {
                strR5PETn = "NIL";
            }
            return json + "#" + strSessionVerify + "#" + ((Object) strR5PETn);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    public static final void gA0EO(AssetManager assetManager, JSONArray jSONArray, JSONObject jSONObject, Context context, String str) {
        int i10;
        try {
            String[] list = assetManager.list(str);
            if (list == null) {
                return;
            }
            int i11 = 0;
            if (list.length != 0 || str.length() <= 0) {
                int length = list.length;
                while (i11 < length) {
                    String str2 = list[i11];
                    if (str.length() != 0) {
                        str2 = str + "/" + str2;
                    }
                    Intrinsics.checkNotNull(str2);
                    gA0EO(assetManager, jSONArray, jSONObject, context, str2);
                    i11++;
                }
                return;
            }
            jSONArray.put(str);
            try {
                if (htsFy(context, str)) {
                    jSONObject.put(str, "ISAPK");
                }
            } catch (Exception unused) {
            }
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    byte[] bArr = new byte[4];
                    if (inputStreamOpen.read(bArr) != 4) {
                        CloseableKt.closeFinally(inputStreamOpen, null);
                    } else {
                        if (bArr[0] == 127) {
                            i10 = (bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70) ? 1 : 0;
                        }
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        i11 = i10;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(inputStreamOpen, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused2) {
            }
            if (i11 != 0) {
                jSONObject.put(str, "ISSO");
            }
        } catch (Exception unused3) {
        }
    }

    public static void gGesuy64(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Gyx10a(rule, null), 2, null);
    }

    public static final void gOqrBax(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
            V9.D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = V9.CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    public static void gbFHS2(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ZUn3V(rule, null), 2, null);
    }

    public static void h50zL1N(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new WGMCB1(rule, null), 2, null);
    }

    public static JSONObject hFmLjv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AssetManager assets = context.getAssets();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        gA0EO(assets, jSONArray, jSONObject, context, "");
        try {
            jSONObject2.put("assetList", jSONArray);
            jSONObject2.put("detected", jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    public static boolean hOK23P5() {
        HashMap map = MwFCYRl.aXYSYCVY;
        return WK4bFH.eszJ2B0a().eszJ2B0a != null;
    }

    public static void hdY4U1I(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Y1YjOjK6(rule, null), 2, null);
    }

    public static final boolean htsFy(Context context, String str) {
        try {
            File fileCreateTempFile = File.createTempFile("apk_check", null);
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                Intrinsics.checkNotNull(fileCreateTempFile);
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    Intrinsics.checkNotNull(inputStreamOpen);
                    ByteStreamsKt.copyTo$default(inputStreamOpen, fileOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    ZipFile zipFile = new ZipFile(fileCreateTempFile);
                    boolean z10 = zipFile.getEntry("AndroidManifest.xml") != null;
                    boolean z11 = zipFile.getEntry("classes.dex") != null;
                    zipFile.close();
                    fileCreateTempFile.delete();
                    return z10 && z11;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(inputStreamOpen, th4);
                    throw th5;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static Object hykDcAq(Context context, Rule rule, tf9n8a5.ROakya rOakya) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new JmDWKvbs(rule, context, null), rOakya);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void iQPti(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QFe8e(rule, null), 2, null);
    }

    public static void iqeJCB(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QLaNltKD(rule, context, null), 2, null);
    }

    public static void ivfTYNl(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new VxC6IxVA(rule, null), 2, null);
    }

    public static void ixFdeR(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EknO3(rule, null), 2, null);
    }

    public static Rule jAMNa31d(int i10) {
        Object obj;
        try {
            ArrayList arrayList = N5ObrQe.jVotww;
            int size = arrayList.size();
            int i11 = 0;
            do {
                if (i11 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i11);
                i11++;
            } while (((Rule) obj).getRuleid() != i10);
            Rule rule = (Rule) obj;
            if (rule != null) {
                return rule;
            }
            return null;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static String jNLC3lHE(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec("getprop " + str);
            return new BufferedReader(new InputStreamReader(processExec != null ? processExec.getInputStream() : null)).readLine();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean jQ1un5PA() {
        String strPs = NativeInteractor.INSTANCE.ps(52);
        boolean z10 = true;
        String strAXYSYCVY = tf9n8a5.Jg4Z0Io9.aXYSYCVY("stat " + strPs, true);
        if ((!StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Access", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Modify", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Change", false, 2, (Object) null)) && !u4hrVG5i(strPs)) {
            z10 = false;
        }
        if (!z10) {
            LogUtil.INSTANCE.getClass();
        }
        return z10;
    }

    public static void jdF33N(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new W8ZYB(rule, context, null), 2, null);
    }

    public static boolean jwHWK() {
        String radioVersion = Build.getRadioVersion();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        String strRootOemFromNDK = nativeInteractor.rootOemFromNDK();
        String strSystemPropertyNative = nativeInteractor.systemPropertyNative(nativeInteractor.checkEmulatorUsb());
        LogUtil.INSTANCE.getClass();
        return (radioVersion == null || radioVersion.length() == 0 || Intrinsics.areEqual(radioVersion, "1.0.0.0") || Intrinsics.areEqual(radioVersion, "G9300ZCU2API3") || Intrinsics.areEqual(radioVersion, "MPSS.AT.2.0.c4.7-00070-8998_GEN_PACK-2.179387.1.214666.1")) && Intrinsics.areEqual(strRootOemFromNDK, "NOT GETTING") && Intrinsics.areEqual(strSystemPropertyNative, "0");
    }

    public static void k1RnCK1W() {
        String string;
        zu.AL02fFI aL02fFI;
        try {
            Boolean bool = Boolean.FALSE;
            if (Boolean.parseBoolean(vu.U080F.aXYSYCVY(bool, "app_protectt_props").toString()) || !N5ObrQe.zEOlKnWY) {
                LogUtil logUtil = LogUtil.INSTANCE;
                LogUtil.error$default(logUtil, "ScanCore", "AlreadyCalledFlag:" + Boolean.parseBoolean(vu.U080F.aXYSYCVY(bool, "app_protectt_props").toString()), null, 4, null);
                LogUtil.error$default(logUtil, "ScanCore", "isDoAffirmationDone:" + N5ObrQe.zEOlKnWY, null, 4, null);
                return;
            }
            try {
                string = StringsKt.trim((CharSequence) tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop", true)).toString();
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
                string = "";
            }
            String input = string + "|" + sVizei() + "|" + AttestationHelper.INSTANCE.resultBuilder();
            if (input.length() <= 0 || (aL02fFI = N5ObrQe.hVQe) == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(input, "input");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new zu.Q5YIo(input, null, aL02fFI), 2, null);
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e11.toString(), null, 4, null);
        }
    }

    public static void k85yoboL(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new J91M57db(rule, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    public static Unit kOOHmYh(Rule rule) {
        if (Ncz6mJ.sgXstV()) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            if (StringsKt.equals$default(attestationResponse != null ? attestationResponse.getAttestationResInfo() : null, NativeInteractor.INSTANCE.str306(), false, 2, null)) {
                boolean zSgXstV = Ncz6mJ.sgXstV();
                AttestationResponse attestationResponse2 = N5ObrQe.wcGR8U;
                Ncz6mJ.xAepMXB(rule, zSgXstV + "#" + (attestationResponse2 != null ? attestationResponse2.getAttestationResInfo() : null));
            } else {
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            }
        } else {
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        }
        return Unit.INSTANCE;
    }

    public static String ksKCnVS(Context context) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            int i10 = Os.getuid();
            Process.myUid();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(packageManager.getApplicationInfo(packageName, 0).uid));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            try {
                objM429constructorimpl2 = Result.m429constructorimpl(packageManager.getPackageInfo(packageName, 0).sharedUserId);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            String[] packagesForUid = packageManager.getPackagesForUid(i10);
            String nameForUid = packageManager.getNameForUid(i10);
            LogUtil logUtil = LogUtil.INSTANCE;
            if (packagesForUid != null) {
                ArraysKt.joinToString$default(packagesForUid, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            Intrinsics.checkNotNull(packagesForUid);
            int length = packagesForUid.length;
            logUtil.getClass();
            if (!(packagesForUid.length != 1)) {
                return null;
            }
            return "uidMismatch myUid=" + i10 + " pkgsForUid=" + ArraysKt.joinToString$default(packagesForUid, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " nameForUid=" + nameForUid + " pkg=" + packageName;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "appUidMismatchDetail: " + e10.getMessage(), null, 4, null);
            return null;
        }
    }

    public static void kuaYnerb(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new PiBgHC(rule, null), 3, null);
    }

    public static boolean leZeY(Context context, String str) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            String str2 = applicationInfo.sourceDir;
            if (Build.VERSION.SDK_INT >= 30) {
                Intrinsics.checkNotNull(str2);
                return StringsKt.contains$default((CharSequence) str2, (CharSequence) "/data/app/~~", false, 2, (Object) null);
            }
            String str3 = "/data/app/" + str;
            Intrinsics.checkNotNull(str2);
            return StringsKt.startsWith$default(str2, str3, false, 2, (Object) null);
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", String.valueOf(e10.getMessage()), null, 4, null);
            return false;
        }
    }

    public static void m7KrVcu(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new HQRREN(rule, null), 2, null);
    }

    public static void mK94T(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (rJCQt16 != null) {
                Object systemService = activity.getSystemService("clipboard");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                final ClipboardManager clipboardManager = (ClipboardManager) systemService;
                if (Build.VERSION.SDK_INT >= 28) {
                    clipboardManager.clearPrimaryClip();
                } else {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
                }
                clipboardManager.addPrimaryClipChangedListener(new ClipboardManager.OnPrimaryClipChangedListener() { // from class: Z9.ZIAa4n
                    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
                    public final void onPrimaryClipChanged() {
                        ANa7XE.wtGiK9b(clipboardManager);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static void mdZSo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            view.setImportantForAccessibility(2);
            if (Build.VERSION.SDK_INT >= 26) {
                view.setImportantForAutofill(2);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
        }
    }

    public static final void n40GqHTQ(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static ArrayList nCkWf() {
        return jAM6dcNA;
    }

    public static final void nZaGFW(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
            V9.D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = V9.CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    public static void nyeBEo(Activity activity, String lifeCycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            Rule rule = mTWLV;
            if (rule != null) {
                rule.getMethodname();
            }
            logUtil.getClass();
            if (mTWLV != null) {
                if (Intrinsics.areEqual(lifeCycle, "RESUME")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        activity.runOnUiThread(new MYv3LMK(activity));
                        return;
                    } catch (Exception e10) {
                        LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
                        return;
                    }
                }
                if (Intrinsics.areEqual(lifeCycle, "PAUSE")) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        activity.runOnUiThread(new S104V(activity));
                        return;
                    } catch (Exception e11) {
                        LogUtil.INSTANCE.error("ScanCore", e11.toString(), e11);
                        return;
                    }
                }
                return;
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e.toString(), null, 4, null);
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e12.toString(), null, 4, null);
        }
    }

    public static ArrayList o2Yc6s8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayListSxIF4R1 = sxIF4R1();
            int size = arrayListSxIF4R1.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListSxIF4R1.get(i10);
                i10++;
                String str = (String) obj;
                if (leZeY(context, str) && vBYu1(context, str) == null) {
                    arrayList.add(str);
                    LogUtil.INSTANCE.getClass();
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return arrayList;
    }

    public static String oFBLnx7() {
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strPs = nativeInteractor.ps(34);
            String strPs2 = nativeInteractor.ps(35);
            String strPs3 = nativeInteractor.ps(36);
            if (Build.VERSION.SDK_INT >= 30) {
                return tf9n8a5.Jg4Z0Io9.eszJ2B0a(strPs3 + strPs);
            }
            return tf9n8a5.Jg4Z0Io9.eszJ2B0a(strPs2 + strPs);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
            return "";
        }
    }

    public static void oG3PNj(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JdrFMi(rule, null), 2, null);
    }

    public static void oZ7qYn(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MF0hzK(rule, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:? A[SYNTHETIC] */
    public static boolean oZuW0(Rule rule) throws Throwable {
        Throwable th2;
        Process processExec;
        Process process = null;
        line = null;
        String line = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", NativeInteractor.INSTANCE.binarySu()});
            try {
                try {
                    line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
                    processExec.destroy();
                } catch (Throwable th3) {
                    th2 = th3;
                    process = processExec;
                    if (process != null) {
                        throw th2;
                    }
                    process.destroy();
                    throw th2;
                }
            } catch (Exception e10) {
                e = e10;
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e.toString(), null, 4, null);
                if (processExec != null) {
                    processExec.destroy();
                }
            }
        } catch (Exception e11) {
            e = e11;
            processExec = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (process != null) {
                throw th2;
            }
            process.destroy();
            throw th2;
        }
        if (rule == null) {
            if (line != null) {
                return true;
            }
        } else if (line != null) {
            Ncz6mJ.xAepMXB(rule, line + "#" + Ncz6mJ.wZvYQ());
        } else {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        }
        return false;
    }

    public static boolean oqgjooY() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            String attestationResInfo = attestationResponse != null ? attestationResponse.getAttestationResInfo() : null;
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            boolean z10 = !Intrinsics.areEqual(attestationResInfo, nativeInteractor.str305()) || AttestationHelper.INSTANCE.getCertificateException().length() > 0;
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            if (Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ()) && z10) {
                Triple triplePwNLHN6 = Ncz6mJ.pwNLHN6();
                String str = (String) triplePwNLHN6.component1();
                String str2 = (String) triplePwNLHN6.component2();
                String str3 = (String) triplePwNLHN6.component3();
                String strBYzRfh = bYzRfh(nativeInteractor.ps(30));
                if (str != null && str2 != null && str3 != null && StringsKt.contains$default((CharSequence) str, (CharSequence) nativeInteractor.ps(38), false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str2, (CharSequence) nativeInteractor.ps(39), false, 2, (Object) null) && strBYzRfh.length() >= 4) {
                    return true;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return false;
    }

    public static String osx7Pl0E() {
        if (Build.VERSION.SDK_INT < 28) {
            return "";
        }
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strPs = nativeInteractor.ps(32);
            FileInputStream fileInputStream = new FileInputStream(new File(nativeInteractor.m2Str() + Os.getpid() + strPs));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            String line = bufferedReader.readLine();
            Intrinsics.checkNotNullExpressionValue(line, "readLine(...)");
            String strPs2 = nativeInteractor.ps(33);
            if (StringsKt.contains$default((CharSequence) line, (CharSequence) strPs2, false, 2, (Object) null)) {
                LogUtil.INSTANCE.getClass();
                return strPs2;
            }
            bufferedReader.close();
            fileInputStream.close();
            try {
                fileInputStream.close();
                return "";
            } catch (IOException e10) {
                LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e10.toString(), null, 4, null);
                return "";
            }
        } catch (Exception e11) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e11.getMessage(), e11);
            return "";
        }
    }

    public static boolean owktvLvb(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            List<Params> addparmsList = rule.getAddparmsList();
            if (addparmsList != null && !addparmsList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    String addpar2 = ((Params) it2.next()).getAddpar2();
                    if (addpar2 != null) {
                        arrayList.add(addpar2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return false;
                }
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (StringsKt.equals(StringsKt.trim((CharSequence) obj).toString(), "true", true)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "Exception: " + e10, null, 4, null);
            return false;
        }
    }

    public static String oyaOvpOs(Context context, String str) {
        List listOsx7Pl0E = tf9n8a5.O4Wup9pT.eszJ2B0a.osx7Pl0E(context);
        int size = listOsx7Pl0E.size();
        for (int i10 = 0; i10 < size; i10++) {
            PackageInfo packageInfo = (PackageInfo) listOsx7Pl0E.get(i10);
            if (!Ncz6mJ.ceTXybVl(packageInfo)) {
                String packageName = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) packageName, false, 2, (Object) null) && !Intrinsics.areEqual(packageInfo.packageName, context.getPackageName())) {
                    tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
                    String packageName2 = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                    String packageName3 = tf9n8a5.O4Wup9pT.zDWsfFRp(context, packageName2, packageInfo.applicationInfo, Long.valueOf(packageInfo.lastUpdateTime));
                    if (packageName3 == null) {
                        packageName3 = packageInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                    }
                    return packageName3 + "|" + packageInfo.packageName;
                }
            }
        }
        return str;
    }

    public static void pCNha(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Object systemService = context.getSystemService(PaytmDbTables$ContactLogColumns.USER);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.UserManager");
        UserManager userManager = (UserManager) systemService;
        Iterator<UserHandle> it2 = userManager.getUserProfiles().iterator();
        while (it2.hasNext()) {
            String string = it2.next().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringBuilder sb2 = new StringBuilder();
            int length = string.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = string.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            arrayList.add(string2);
        }
        if (!fIz14cTt(context)) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(ruleObject.getRuleid(), ruleObject);
            return;
        }
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        Ncz6mJ.xAepMXB(ruleObject, "Gust User Profile|" + new Gson().toJson(userManager.getUserProfiles()) + "|" + arrayList);
    }

    public static boolean pGHyP() {
        return N5ObrQe.t2Bo == 2;
    }

    public static void pIeOLUO0(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CpUzy(rule, null), 2, null);
    }

    public static void pRC4y(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        try {
            editText.setImportantForAccessibility(2);
            if (Build.VERSION.SDK_INT >= 26) {
                editText.setImportantForAutofill(2);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
        }
    }

    public static void pXVfQS(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new TL9Sj(rule, null), 2, null);
    }

    public static void pe41HzYS(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new HjFhl(rule, null), 2, null);
    }

    public static void pfHToxF(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new NrgHOGN(rule, null), 2, null);
    }

    public static boolean pjLCAo() {
        int i10;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{bYzRfh(nativeInteractor.prop1()), bYzRfh(nativeInteractor.prop2()), bYzRfh(nativeInteractor.prop3())});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            i10 = 0;
        } else {
            Iterator it2 = listListOf.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((String) it2.next(), "131072") && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i10 >= 2;
    }

    public static ArrayList pv6OM() {
        return oyaOvpOs;
    }

    public static String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int length = packageName.length();
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (packageName.charAt(i11) == '.') {
                    i10++;
                }
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            String path = currentActivity.getFilesDir().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            int length2 = path.length();
            int i12 = 0;
            for (int i13 = 0; i13 < length2; i13++) {
                char cCharAt = path.charAt(i13);
                if (i12 > i10) {
                    break;
                }
                if (cCharAt == '.') {
                    i12++;
                }
            }
            return i12 > i10 ? oyaOvpOs(context, path) : "";
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
            return "";
        }
    }

    public static void q621agW(Activity context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            HashMap map = new HashMap();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listQueryIntentActivities, 10));
            Iterator<T> it2 = listQueryIntentActivities.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ResolveInfo) it2.next()).activityInfo.packageName);
            }
            List<Params> addparmsList = rule.getAddparmsList();
            if (addparmsList != null) {
                for (Params params : addparmsList) {
                    String addpar1 = params.getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    String addpar2 = params.getAddpar2();
                    Intrinsics.checkNotNull(addpar2);
                    map.put(addpar1, addpar2);
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                String pkg = (String) entry.getKey();
                String str = (String) entry.getValue();
                LogUtil.INSTANCE.getClass();
                if (arrayList.contains(pkg)) {
                    Ncz6mJ.xAepMXB(rule, pkg);
                } else {
                    B7jyquGm b7jyquGm = B7jyquGm.eszJ2B0a;
                    PackageManager pm2 = context.getPackageManager();
                    Intrinsics.checkNotNullExpressionValue(pm2, "getPackageManager(...)");
                    Intrinsics.checkNotNullParameter(pm2, "pm");
                    Intrinsics.checkNotNullParameter(pkg, "pkg");
                    try {
                        ApplicationInfo applicationInfo = pm2.getApplicationInfo(pkg, 8192);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                        String str2 = applicationInfo.sourceDir;
                        if (str2 == null || !StringsKt.startsWith$default(str2, "/data/app", false, 2, (Object) null)) {
                            tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
                            Object[] requiredDetails = {context, pkg, str};
                            String method = StringsKt.reversed((CharSequence) "segnahChctaw").toString();
                            Intrinsics.checkNotNullParameter(requiredDetails, "requiredDetails");
                            Intrinsics.checkNotNullParameter(method, "method");
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new tf9n8a5.GAJbYy(requiredDetails, method, null), 2, null);
                        } else {
                            Ncz6mJ.xAepMXB(rule, pkg);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static void qCP0O(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new VX4rr(rule, null), 2, null);
    }

    public static Object qLLw0g(X7A0Z9c x7A0Z9c) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(x7A0Z9c), 1);
        vI3TfJlk.z3luKc();
        try {
            SFMiYa sFMiYa = new SFMiYa(NativeInteractor.INSTANCE.getBaseUrl() + "statuscheck", new AL02fFI(vI3TfJlk), new DbVfpSJ(vI3TfJlk));
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Volley.newRequestQueue(NVYHbAY.yDLVZ()).add(sFMiYa);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "postSecurityEventToServer exception: " + e10.getMessage(), null, 4, null);
            if (!vI3TfJlk.yxejkub()) {
                Result.Companion companion = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl("Exception: " + e10.getMessage()));
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(x7A0Z9c);
        }
        return objSMxPLer;
    }

    public static String qTUhfZ() {
        try {
            String strBYzRfh = bYzRfh(NativeInteractor.INSTANCE.ps(46));
            LogUtil.INSTANCE.getClass();
            return strBYzRfh;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static final String r1Qlf() {
        byte[] bArr = new byte[RangesKt.random(new IntRange(16, 500), Random.INSTANCE)];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 10);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static String r5PETn() {
        AttestationResponse attestationResponseEszJ2B0a = vu.U080F.eszJ2B0a();
        if (attestationResponseEszJ2B0a == null) {
            return "";
        }
        String atteatationStatus = attestationResponseEszJ2B0a.getAtteatationStatus();
        if (!Intrinsics.areEqual(atteatationStatus, "ATTEST_SUCCESS")) {
            return "";
        }
        String attestationResInfo = attestationResponseEszJ2B0a.getAttestationResInfo();
        if (Intrinsics.areEqual(attestationResInfo, NativeInteractor.INSTANCE.str305())) {
            return "";
        }
        return atteatationStatus + "|" + attestationResInfo;
    }

    public static void rCZ0V(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Wn5N6LvC(rule, null), 2, null);
    }

    public static String rD35B() {
        File[] fileArrListFiles;
        try {
            ArrayList arrayList = new ArrayList();
            File file = new File(NativeInteractor.INSTANCE.ps(31));
            if (file.exists() && file.canRead() && (fileArrListFiles = file.listFiles()) != null) {
                if (!(fileArrListFiles.length == 0)) {
                    File[] fileArrListFiles2 = file.listFiles();
                    Intrinsics.checkNotNull(fileArrListFiles2);
                    for (File file2 : fileArrListFiles2) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith$default(name, "hide", false, 2, (Object) null)) {
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            arrayList.add(name2);
                            LogUtil logUtil = LogUtil.INSTANCE;
                            file2.getName();
                            logUtil.getClass();
                        }
                    }
                    return arrayList.isEmpty() ? "" : arrayList.toString();
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
        }
        return "";
    }

    public static String rE2D9ww() {
        try {
            String string = vu.U080F.aXYSYCVY("", "app_protectt_server_trust").toString();
            if (string.length() == 0) {
                ChannelDetails channelDetails = N5ObrQe.sf5h;
                Intrinsics.checkNotNull(channelDetails);
                string = channelDetails.getTrust();
            }
            return string == null ? "" : string;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static void rjljd6i(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int length = packageName.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (packageName.charAt(i11) == '.') {
                i10++;
            }
        }
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        String path = currentActivity.getFilesDir().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        LogUtil.INSTANCE.getClass();
        int length2 = path.length();
        int i12 = 0;
        for (int i13 = 0; i13 < length2; i13++) {
            char cCharAt = path.charAt(i13);
            if (i12 > i10) {
                break;
            }
            if (cCharAt == '.') {
                i12++;
            }
        }
        if (i12 > i10) {
            Ncz6mJ.xAepMXB(ruleObject, oyaOvpOs(context, path));
        } else {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(ruleObject.getRuleid(), ruleObject);
        }
    }

    public static void rrOpSI(Rule rule) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            ArrayList arrayList2 = new ArrayList();
            List<Params> addparmsList = rule.getAddparmsList();
            ArrayList arrayList3 = null;
            if (addparmsList != null) {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(addparmsList, 10));
                Iterator<T> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Params) it2.next()).getAddpar1());
                }
            } else {
                arrayList = null;
            }
            int i10 = 0;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    String str = (String) obj;
                    Intrinsics.checkNotNull(str);
                    if (!StringsKt.isBlank(StringsKt.trim((CharSequence) str).toString()) && !Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                int size2 = arrayList4.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList4.get(i12);
                    i12++;
                    String str2 = (String) obj2;
                    Intrinsics.checkNotNull(str2);
                    arrayList5.add(StringsKt.trim((CharSequence) str2).toString());
                }
                LogUtil logUtil = LogUtil.INSTANCE;
                arrayList5.toString();
                logUtil.getClass();
                int size3 = arrayList5.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList5.get(i13);
                    i13++;
                    String str3 = (String) obj3;
                    String strAXYSYCVY = tf9n8a5.Jg4Z0Io9.aXYSYCVY("stat " + str3, true);
                    if (strAXYSYCVY.length() > 0 && StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Access", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Modify", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "Change", false, 2, (Object) null)) {
                        arrayList2.add(str3);
                    } else {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        u4hrVG5i(str3);
                        logUtil2.getClass();
                        if (u4hrVG5i(str3)) {
                            arrayList2.add(str3);
                        }
                    }
                }
                LogUtil logUtil3 = LogUtil.INSTANCE;
                arrayList2.toString();
                logUtil3.getClass();
                if (!arrayList2.isEmpty()) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(rule, arrayList2.toString());
                    return;
                }
            }
            List<Params> addparmsList2 = rule.getAddparmsList();
            if (addparmsList2 != null) {
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(addparmsList2, 10));
                Iterator<T> it3 = addparmsList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Params) it3.next()).getAddpar2());
                }
            }
            LogUtil logUtil4 = LogUtil.INSTANCE;
            Objects.toString(arrayList3);
            logUtil4.getClass();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList6 = new ArrayList();
                int size4 = arrayList3.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList3.get(i14);
                    i14++;
                    String str4 = (String) obj4;
                    Intrinsics.checkNotNull(str4);
                    if (!StringsKt.isBlank(StringsKt.trim((CharSequence) str4).toString()) && !Intrinsics.areEqual(StringsKt.trim((CharSequence) str4).toString(), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                        arrayList6.add(obj4);
                    }
                }
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                int size5 = arrayList6.size();
                while (i10 < size5) {
                    Object obj5 = arrayList6.get(i10);
                    i10++;
                    String str5 = (String) obj5;
                    Intrinsics.checkNotNull(str5);
                    arrayList7.add(StringsKt.trim((CharSequence) str5).toString());
                }
                LogUtil logUtil5 = LogUtil.INSTANCE;
                arrayList7.toString();
                logUtil5.getClass();
                eImdmIyv(rule, arrayList7);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static final String rtsRj(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Signature signature = apkContentsSigners != null ? apkContentsSigners[0] : null;
            Intrinsics.checkNotNull(signature);
            byte[] bArrDigest = messageDigest.digest(signature.toByteArray());
            Intrinsics.checkNotNull(bArrDigest);
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) FtRxP0tp.ihueSqAL, 30, (Object) null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void rxiMtKDl(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QLQNwrw(rule, null), 2, null);
    }

    public static ArrayList sVizei() {
        ArrayList arrayList = new ArrayList();
        tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        List listOsx7Pl0E = o4Wup9pT.osx7Pl0E(NVYHbAY.yDLVZ());
        int size = listOsx7Pl0E.size();
        for (int i10 = 0; i10 < size; i10++) {
            PackageInfo packageInfo = (PackageInfo) listOsx7Pl0E.get(i10);
            if (!Ncz6mJ.ceTXybVl(packageInfo) && !arrayList.contains(packageInfo.packageName)) {
                String packageName = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                arrayList.add(packageName);
            }
        }
        return arrayList;
    }

    public static void sgCXktTD(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new NZ3tK(rule, null), 2, null);
    }

    public static String sgXstV() {
        try {
            Runtime.getRuntime().exec(new String[]{"/bin/sh", "-c", "getprop | grep sys.oem_unlock_allowed"});
            return "";
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            StackTraceElement[] stackTrace = e10.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                if (!StringsKt.contains$default((CharSequence) className, (CharSequence) "com.devadvance.rootcloak2.RootCloak$13", false, 2, (Object) null)) {
                    String className2 = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                    if (!StringsKt.contains((CharSequence) className2, (CharSequence) "RootCloak", true)) {
                        String className3 = stackTraceElement.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
                        if (!StringsKt.contains((CharSequence) className3, (CharSequence) "de.robv.android.xposed.XposedBridge", true)) {
                            String className4 = stackTraceElement.getClassName();
                            Intrinsics.checkNotNullExpressionValue(className4, "getClassName(...)");
                            if (!StringsKt.contains((CharSequence) className4, (CharSequence) "xposed", true)) {
                                String className5 = stackTraceElement.getClassName();
                                Intrinsics.checkNotNullExpressionValue(className5, "getClassName(...)");
                                if (!StringsKt.contains((CharSequence) className5, (CharSequence) "LSPHooker", true)) {
                                }
                            }
                        }
                    }
                }
                LogUtil logUtil = LogUtil.INSTANCE;
                stackTraceElement.getClassName();
                logUtil.getClass();
                String className6 = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className6, "getClassName(...)");
                return className6;
            }
            return "";
        }
    }

    public static String supclA() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        return MANUFACTURER;
    }

    public static ArrayList sxIF4R1() {
        ArrayList arrayList = new ArrayList();
        try {
            tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            for (PackageInfo packageInfo : o4Wup9pT.osx7Pl0E(NVYHbAY.yDLVZ())) {
                if (!Ncz6mJ.ceTXybVl(packageInfo)) {
                    String packageName = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    if (!Intrinsics.areEqual(Ncz6mJ.ax4dV(packageName), "SAFE") && !arrayList.contains(packageInfo.packageName)) {
                        String packageName2 = packageInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                        arrayList.add(packageName2);
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return arrayList;
    }

    public static final void tF6en9aP(xu.N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static boolean tLvuDX9(Rule rule) {
        String strBinaryNativeCheck;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        try {
            strBinaryNativeCheck = nativeInteractor.binaryNativeCheck(nativeInteractor.binaryBusyBox(), zlPyDfl());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            strBinaryNativeCheck = "";
        }
        if (rule == null) {
            if (strBinaryNativeCheck.length() > 0) {
                return true;
            }
        } else if (!yeAakhkZ() || strBinaryNativeCheck.length() <= 0) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        } else {
            Ncz6mJ.xAepMXB(rule, strBinaryNativeCheck + "#" + Ncz6mJ.wZvYQ());
        }
        return false;
    }

    public static void tV9jQB5(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new WKileomV(rule, null), 2, null);
    }

    public static boolean u4hrVG5i(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return new File(path).exists();
        } catch (Exception e10) {
            String lowerCase = e10.toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = "Permission denied".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                return true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    public static boolean ueK9oLv() {
        boolean z10;
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U != null) {
                AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                Intrinsics.checkNotNull(attestationResponse);
                String attestationResInfo = attestationResponse.getAttestationResInfo();
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (Intrinsics.areEqual(attestationResInfo, nativeInteractor.str305())) {
                    AttestationResponse attestationResponse2 = N5ObrQe.wcGR8U;
                    Intrinsics.checkNotNull(attestationResponse2);
                    if (!StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(43), false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(44), false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListPurpose(), (CharSequence) nativeInteractor.ps(45), false, 2, (Object) null)) {
                        z10 = false;
                    } else if (StringsKt.contains$default((CharSequence) attestationResponse2.getAuthorizationListDigests(), (CharSequence) nativeInteractor.ps(43), false, 2, (Object) null)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    String strR5PETn = r5PETn();
                    if ((z10 || strR5PETn.length() > 0) && (!Intrinsics.areEqual(nativeInteractor.sessionVerify(), "failed") || !Intrinsics.areEqual(nativeInteractor.sessionVerifyV2(), "failed"))) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return false;
    }

    public static String vBYu1(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        return listQueryIntentActivities.get(0).activityInfo.name;
    }

    public static final boolean vY04b(String str) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Class.forName(str, false, NVYHbAY.yDLVZ().getClassLoader());
            return true;
        } catch (ClassNotFoundException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "ClassNotFoundException:-" + e10, null, 4, null);
            return false;
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "Exception:-" + e11, null, 4, null);
            return false;
        }
    }

    public static void wZvYQ(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = vu.U080F.aXYSYCVY("", "app_protectt_d_id").toString();
            if (string != null && string.length() != 0 && !Intrinsics.areEqual(string, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) && !Intrinsics.areEqual(string, iQJlO(context))) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(rule, "CID:-" + iQJlO(context) + "||OID:-" + vu.U080F.aXYSYCVY("", "app_protectt_d_id").toString());
                return;
            }
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static void wsnPLH(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new B56B0(rule, context, null), 2, null);
    }

    public static final void wtGiK9b(ClipboardManager clipboard) {
        Intrinsics.checkNotNullParameter(clipboard, "$clipboard");
        if (Build.VERSION.SDK_INT >= 28) {
            clipboard.clearPrimaryClip();
        } else {
            clipboard.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }

    public static void wzitIAJ8(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String spath1 = nativeInteractor.getSpath1();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            File file = new File(spath1 + NVYHbAY.yDLVZ().getPackageName() + nativeInteractor.getSpathend());
            List listSplit$default = StringsKt.split$default((CharSequence) nativeInteractor.getfileNameEnd(), new String[]{"."}, false, 0, 6, (Object) null);
            if (rule.getRuleid() != 250) {
                if (rule.getRuleid() == 1036) {
                    String str = listSplit$default.get(0) + "et." + listSplit$default.get(1);
                    File file2 = new File(file.getAbsolutePath() + "/" + str);
                    if (file2.exists()) {
                        Ncz6mJ.xAepMXB(rule, String.valueOf(file2.exists()) + "#" + Ncz6mJ.wZvYQ());
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FOuNY(file2, null), 2, null);
                        return;
                    }
                    return;
                }
                return;
            }
            String str2 = listSplit$default.get(0) + "lin." + listSplit$default.get(1);
            String str3 = listSplit$default.get(0) + "gum." + listSplit$default.get(1);
            File file3 = new File(file.getAbsolutePath() + "/" + str2);
            File file4 = new File(file.getAbsolutePath() + "/" + str3);
            if (file3.exists() || file4.exists()) {
                String resultInfo = (file3.exists() + "#" + file4.exists()) + "#" + Ncz6mJ.wZvYQ();
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new C7hy1o(file3, file4, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static String xAepMXB() {
        try {
            return "[" + jNLC3lHE("ro.debuggable") + "|" + jNLC3lHE("ro.secure") + "|" + jNLC3lHE("ro.boot.verifiedbootstate") + "|" + jNLC3lHE("ro.boot.flash.locked") + "|" + jNLC3lHE("ro.boot.vbmeta.device_state") + "]";
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
    }

    public static boolean xtDvlagA(Context context) {
        String str = "getName(...)";
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Method[] declaredMethods = Class.forName(bzHsCEa(context)).getDeclaredMethods();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strPs = nativeInteractor.ps(47);
            Locale locale = Locale.ROOT;
            String lowerCase = strPs.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = nativeInteractor.ps(48).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String lowerCase3 = nativeInteractor.ps(49).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String lowerCase4 = nativeInteractor.ps(50).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            String lowerCase5 = nativeInteractor.ps(51).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            Intrinsics.checkNotNull(declaredMethods);
            int length = declaredMethods.length;
            int i10 = 0;
            while (i10 < length) {
                Method method = declaredMethods[i10];
                String name = method.getName();
                Intrinsics.checkNotNullExpressionValue(name, str);
                Locale locale2 = Locale.ROOT;
                String lowerCase6 = name.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                String name2 = method.getReturnType().getName();
                Intrinsics.checkNotNullExpressionValue(name2, str);
                String lowerCase7 = name2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                String str2 = str;
                if (!StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) lowerCase, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) lowerCase2, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) lowerCase3, false, 2, (Object) null)) {
                    if (StringsKt.contains$default((CharSequence) lowerCase7, (CharSequence) lowerCase4, false, 2, (Object) null)) {
                        String string = method.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String lowerCase8 = string.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase8, (CharSequence) lowerCase5, false, 2, (Object) null)) {
                            LogUtil logUtil = LogUtil.INSTANCE;
                            method.toString();
                            logUtil.getClass();
                            return true;
                        }
                    }
                    i10++;
                    str = str2;
                }
                LogUtil logUtil2 = LogUtil.INSTANCE;
                method.toString();
                logUtil2.getClass();
                return true;
            }
        } catch (NoClassDefFoundError e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        } catch (SecurityException e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e11.toString(), null, 4, null);
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", th2.toString(), null, 4, null);
        }
        return false;
    }

    public static ArrayList yRhi0ouT() {
        return rtsRj;
    }

    public static void ydGaB1bU(Context context, Rule ruleObject) {
        Intrinsics.checkNotNullParameter(ruleObject, "ruleItem");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!N5ObrQe.ewJcJR) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "auto_time", 0) != 1) {
                    Ncz6mJ.xAepMXB(ruleObject, "");
                    return;
                } else {
                    Ncz6mJ.oyaOvpOs(41, ruleObject);
                    return;
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", String.valueOf(e10.getMessage()), null, 4, null);
                return;
            }
        }
        try {
            dhljW();
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Intrinsics.checkNotNullParameter(ruleObject, "ruleObject");
            Intrinsics.checkNotNullParameter(context, "context");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new C5n1dZn(ruleObject, null), 2, null);
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e11.toString(), null, 4, null);
        }
    }

    public static boolean yeAakhkZ() {
        String attestationResInfo;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        if (attestationResponse != null && (attestationResInfo = attestationResponse.getAttestationResInfo()) != null) {
            LogUtil.INSTANCE.getClass();
            if (Build.VERSION.SDK_INT >= 29 && (!Intrinsics.areEqual(attestationResInfo, NativeInteractor.INSTANCE.str305()) || AttestationHelper.INSTANCE.getCertificateException().length() > 0)) {
                return true;
            }
        }
        return false;
    }

    public static void yiLiUsMh() {
        try {
            LogUtil.INSTANCE.getClass();
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            if (companion.getCurrentActivity() == null || Build.VERSION.SDK_INT < 31) {
                return;
            }
            Activity currentActivity = companion.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            currentActivity.getWindow().setHideOverlayWindows(true);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
    }

    public static Object yxejkub(Context context, Rule rule, tf9n8a5.ROakya rOakya) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new QxefRTf2(rule, context, null), rOakya);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static void z3luKc(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        try {
            editText.setImportantForAccessibility(0);
            if (Build.VERSION.SDK_INT >= 26) {
                editText.setImportantForAutofill(0);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", e10.toString(), e10);
        }
    }

    public static void zDWsfFRp() {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            NVYHbAY.yDLVZ().unbindService(eImdmIyv);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
        }
    }

    public static void zPJpxWz(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SggC3CNl(rule, null), 2, null);
    }

    public static ArrayList zgyCN88q() {
        return dUI84;
    }

    public static String[] zlPyDfl() {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        String[] strArrSuPaths = nativeInteractor.suPaths();
        ArrayList arrayList = new ArrayList(Arrays.asList(Arrays.copyOf(strArrSuPaths, strArrSuPaths.length)));
        String dir = nativeInteractor.getDir();
        if (Intrinsics.areEqual("", dir)) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        for (String str : (String[]) new Regex(p497q7.SFMiYa.COLON).split(dir, 0).toArray(new String[0])) {
            StringsKt.endsWith$default(str, "/", false, 2, (Object) null);
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object iH2Sq1o7(Rule rule, Context context, ContinuationImpl continuationImpl) {
        Lx1jI lx1jI;
        Ncz6mJ ncz6mJ;
        if (continuationImpl instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuationImpl;
            int i10 = lx1jI.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(this, continuationImpl);
            }
        } else {
            lx1jI = new Lx1jI(this, continuationImpl);
        }
        Object objAXYSYCVY = lx1jI.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.xqdx76rP;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            Gq.MY3jR mY3jREszJ2B0a = Gq.MY3jR.zDWsfFRp.eszJ2B0a();
            lx1jI.ihueSqAL = context;
            lx1jI.zhrt = rule;
            lx1jI.xqdx76rP = 1;
            objAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(context, lx1jI);
            if (objAXYSYCVY != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            rule = lx1jI.zhrt;
            context = (Context) lx1jI.ihueSqAL;
            ResultKt.throwOnFailure(objAXYSYCVY);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rule = lx1jI.zhrt;
            ncz6mJ = (Ncz6mJ) lx1jI.ihueSqAL;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        Gq.JQAVH jqavh = Gq.MY3jR.zDWsfFRp;
        String str = objAXYSYCVY + "#" + jqavh.eszJ2B0a().aXYSYCVY + "|" + jqavh.eszJ2B0a().eszJ2B0a;
        ncz6mJ.getClass();
        Ncz6mJ.xAepMXB(rule, str);
        return Unit.INSTANCE;
        if (((Boolean) objAXYSYCVY).booleanValue()) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            if (StringsKt.equals$default(attestationResponse != null ? attestationResponse.getAttestationResInfo() : null, NativeInteractor.INSTANCE.str306(), false, 2, null)) {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Gq.MY3jR mY3jREszJ2B0a2 = Gq.MY3jR.zDWsfFRp.eszJ2B0a();
                lx1jI.ihueSqAL = ncz6mJ2;
                lx1jI.zhrt = rule;
                lx1jI.xqdx76rP = 2;
                Object objAXYSYCVY2 = mY3jREszJ2B0a2.aXYSYCVY(context, lx1jI);
                if (objAXYSYCVY2 != coroutine_suspended) {
                    objAXYSYCVY = objAXYSYCVY2;
                    ncz6mJ = ncz6mJ2;
                    Gq.JQAVH jqavh2 = Gq.MY3jR.zDWsfFRp;
                    String str2 = objAXYSYCVY + "#" + jqavh2.eszJ2B0a().aXYSYCVY + "|" + jqavh2.eszJ2B0a().eszJ2B0a;
                    ncz6mJ.getClass();
                    Ncz6mJ.xAepMXB(rule, str2);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jAM6dcNA(ContinuationImpl continuationImpl) {
        XxnYoM8 xxnYoM8;
        ANa7XE aNa7XE;
        if (continuationImpl instanceof XxnYoM8) {
            xxnYoM8 = (XxnYoM8) continuationImpl;
            int i10 = xxnYoM8.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xxnYoM8.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                xxnYoM8 = new XxnYoM8(this, continuationImpl);
            }
        } else {
            xxnYoM8 = new XxnYoM8(this, continuationImpl);
        }
        Object obj = xxnYoM8.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xxnYoM8.jy5Wq;
        boolean zBJd1xA = true;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                if (N5ObrQe.wcGR8U != null) {
                    return Boxing.boxBoolean(bJd1xA());
                }
                LogUtil.INSTANCE.getClass();
                tf9n8a5.TEyEX tEyEX = tf9n8a5.TEyEX.eszJ2B0a;
                xxnYoM8.ihueSqAL = this;
                xxnYoM8.jy5Wq = 1;
                if (tEyEX.aXYSYCVY("bootLoaderCheckV2", xxnYoM8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aNa7XE = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aNa7XE = xxnYoM8.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U != null) {
                aNa7XE.getClass();
                zBJd1xA = bJd1xA();
            }
            return Boxing.boxBoolean(zBJd1xA);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k3b39g5(Rule rule, Context context, ContinuationImpl continuationImpl) {
        PwmNtje pwmNtje;
        ANa7XE aNa7XE;
        if (continuationImpl instanceof PwmNtje) {
            pwmNtje = (PwmNtje) continuationImpl;
            int i10 = pwmNtje.qrcgs;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pwmNtje.qrcgs = i10 - Integer.MIN_VALUE;
            } else {
                pwmNtje = new PwmNtje(this, continuationImpl);
            }
        } else {
            pwmNtje = new PwmNtje(this, continuationImpl);
        }
        Object objDUI84 = pwmNtje.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = pwmNtje.qrcgs;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                pwmNtje.ihueSqAL = this;
                pwmNtje.zhrt = rule;
                pwmNtje.yDLVZ = context;
                pwmNtje.qrcgs = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new N1vNRFSd(context, null), pwmNtje);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aNa7XE = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = pwmNtje.yDLVZ;
                rule = pwmNtje.zhrt;
                aNa7XE = pwmNtje.ihueSqAL;
                ResultKt.throwOnFailure(objDUI84);
            }
            String str = (String) objDUI84;
            if (str.length() > 0) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                aNa7XE.getClass();
                Ncz6mJ.xAepMXB(rule, "CID:-" + iQJlO(context) + "||" + str);
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final Object mTWLV(Context context, String str, Rule rule, ContinuationImpl continuationImpl) {
        GXDtP gXDtP;
        StringBuilder sb2;
        ScanConfiguration scanConfigurationFromJson;
        Object objDUI84;
        ANa7XE aNa7XE;
        final Rule rule2;
        xu.N1vNRFSd n1vNRFSd;
        Context context2 = context;
        boolean z10 = true;
        if (continuationImpl instanceof GXDtP) {
            gXDtP = (GXDtP) continuationImpl;
            int i10 = gXDtP.yfQ3r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gXDtP.yfQ3r = i10 - Integer.MIN_VALUE;
            } else {
                gXDtP = new GXDtP(this, continuationImpl);
            }
        } else {
            gXDtP = new GXDtP(this, continuationImpl);
        }
        Object obj = gXDtP.qrcgs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gXDtP.yfQ3r;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                sb2 = new StringBuilder();
                scanConfigurationFromJson = str != null ? ScanConfiguration.INSTANCE.fromJson(str) : new ScanConfiguration(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
                p104db.JmXmcSi jmXmcSi = new p104db.JmXmcSi(context2, scanConfigurationFromJson);
                gXDtP.ihueSqAL = this;
                gXDtP.zhrt = context2;
                gXDtP.yDLVZ = rule;
                gXDtP.jy5Wq = sb2;
                gXDtP.xqdx76rP = scanConfigurationFromJson;
                gXDtP.yfQ3r = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new p104db.O0DWnU(jmXmcSi, null), gXDtP);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aNa7XE = this;
                rule2 = rule;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ScanConfiguration scanConfiguration = gXDtP.xqdx76rP;
                StringBuilder sb3 = gXDtP.jy5Wq;
                rule2 = gXDtP.yDLVZ;
                Context context3 = gXDtP.zhrt;
                ANa7XE aNa7XE2 = gXDtP.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                scanConfigurationFromJson = scanConfiguration;
                context2 = context3;
                aNa7XE = aNa7XE2;
                objDUI84 = obj;
                sb2 = sb3;
            }
            List<AppScanResult> list = (List) objDUI84;
            if (!list.isEmpty()) {
                ArrayList arrayList = n84TFkA9;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((AppScanResult) it2.next()).getPackageName());
                }
                arrayList.addAll(CollectionsKt.distinct(arrayList2));
                for (AppScanResult appScanResult : list) {
                    String version = scanConfigurationFromJson.getVersion();
                    String packageName = appScanResult.getPackageName();
                    String packageName2 = appScanResult.getPackageName();
                    boolean z11 = z10;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(packageName2, "packageName");
                    PackageManager packageManager = context2.getPackageManager();
                    Context context4 = context2;
                    String installingPackageName = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(packageName2).getInstallingPackageName() : packageManager.getInstallerPackageName(packageName2);
                    if (installingPackageName == null) {
                        installingPackageName = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                    }
                    sb2.append("[" + version + "#" + packageName + "#" + installingPackageName + "|" + appScanResult.getIssues() + "#" + appScanResult.getRiskScore() + "|" + appScanResult.getSignature() + "|" + appScanResult.isHiddenApp() + "]");
                    scanConfigurationFromJson = scanConfigurationFromJson;
                    z10 = z11;
                    context2 = context4;
                }
            }
            ArrayList arrayList3 = n84TFkA9;
            if (arrayList3.isEmpty()) {
                arrayList3.clear();
                aNa7XE.getClass();
                if (pGHyP() && (n1vNRFSd = V9.CuakH3s9.baBvqf) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                    n1vNRFSd.fdmP9GD.clear();
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.LzHtV
                        @Override // java.lang.Runnable
                        public final void run() {
                            ANa7XE.nZaGFW(rule2);
                        }
                    });
                }
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
            } else {
                aNa7XE.getClass();
                if (hOK23P5()) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((AppScanResult) it3.next()).getPackageName());
                    }
                    ArrayList arrayList5 = (ArrayList) CollectionsKt.toCollection(arrayList4, new ArrayList());
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(rule2.getRuleid(), arrayList5);
                }
                int i12 = 0;
                if (pGHyP()) {
                    final xu.N1vNRFSd n1vNRFSd2 = V9.CuakH3s9.baBvqf;
                    if (n1vNRFSd2 != null) {
                        ArrayList arrayList6 = n84TFkA9;
                        if (!arrayList6.isEmpty()) {
                            n1vNRFSd2.fdmP9GD.clear();
                            int size = arrayList6.size();
                            while (i12 < size) {
                                Object obj2 = arrayList6.get(i12);
                                i12++;
                                String str2 = (String) obj2;
                                if (!n1vNRFSd2.fdmP9GD.contains(str2)) {
                                    n1vNRFSd2.fdmP9GD.add(str2);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.MCUSO
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ANa7XE.tF6en9aP(n1vNRFSd2);
                                }
                            });
                        }
                    }
                } else {
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO);
                    final xu.N1vNRFSd n1vNRFSd3 = ic4QO.uTIfLNK0;
                    if (n1vNRFSd3 != null) {
                        n1vNRFSd3.fdmP9GD.clear();
                        ArrayList arrayList7 = n84TFkA9;
                        int size2 = arrayList7.size();
                        while (i12 < size2) {
                            Object obj3 = arrayList7.get(i12);
                            i12++;
                            String str3 = (String) obj3;
                            if (!n1vNRFSd3.fdmP9GD.contains(str3)) {
                                n1vNRFSd3.fdmP9GD.add(str3);
                            }
                        }
                        Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity3 != null) {
                            currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.HUwff
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ANa7XE.akPTh9t(n1vNRFSd3);
                                }
                            });
                        }
                    }
                }
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Ncz6mJ.xAepMXB(rule2, string);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "handleMaliciousAppDetection " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q1ORKN(Rule rule, Context context, ContinuationImpl continuationImpl) {
        Mck3C6 mck3C6;
        ANa7XE aNa7XE;
        Rule rule2;
        HashMap map;
        if (continuationImpl instanceof Mck3C6) {
            mck3C6 = (Mck3C6) continuationImpl;
            int i10 = mck3C6.qrcgs;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mck3C6.qrcgs = i10 - Integer.MIN_VALUE;
            } else {
                mck3C6 = new Mck3C6(this, continuationImpl);
            }
        } else {
            mck3C6 = new Mck3C6(this, continuationImpl);
        }
        Object objDUI84 = mck3C6.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mck3C6.qrcgs;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 == 24 || i12 == 25) {
                mck3C6.ihueSqAL = this;
                mck3C6.zhrt = context;
                mck3C6.yDLVZ = rule;
                mck3C6.qrcgs = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new EmRtIy(context, null), mck3C6);
                if (objDUI84 != coroutine_suspended) {
                    aNa7XE = this;
                }
                return coroutine_suspended;
            }
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return Unit.INSTANCE;
        }
        if (i11 == 1) {
            rule = mck3C6.yDLVZ;
            context = (Context) mck3C6.zhrt;
            aNa7XE = (ANa7XE) mck3C6.ihueSqAL;
            ResultKt.throwOnFailure(objDUI84);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) mck3C6.zhrt;
            rule2 = (Rule) mck3C6.ihueSqAL;
            ResultKt.throwOnFailure(objDUI84);
        }
        HashMap map2 = (HashMap) objDUI84;
        if (!map.isEmpty() || map2.isEmpty()) {
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
        } else {
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(rule2, map.keySet() + "#" + map2.keySet());
        }
        return Unit.INSTANCE;
        HashMap map3 = (HashMap) objDUI84;
        mck3C6.ihueSqAL = rule;
        mck3C6.zhrt = map3;
        mck3C6.yDLVZ = null;
        mck3C6.qrcgs = 2;
        aNa7XE.getClass();
        Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new XHtY1tQ(context, null), mck3C6);
        if (objDUI85 != coroutine_suspended) {
            rule2 = rule;
            map = map3;
            objDUI84 = objDUI85;
            HashMap map4 = (HashMap) objDUI84;
            if (map.isEmpty()) {
                Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
            } else {
                Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rJCQt16(Runnable runnable, ContinuationImpl continuationImpl) {
        MkXy0K3 mkXy0K3;
        if (continuationImpl instanceof MkXy0K3) {
            mkXy0K3 = (MkXy0K3) continuationImpl;
            int i10 = mkXy0K3.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mkXy0K3.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                mkXy0K3 = new MkXy0K3(this, continuationImpl);
            }
        } else {
            mkXy0K3 = new MkXy0K3(this, continuationImpl);
        }
        Object obj = mkXy0K3.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mkXy0K3.yDLVZ;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                ECK8f eCK8f = new ECK8f(runnable, null);
                mkXy0K3.yDLVZ = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, eCK8f, mkXy0K3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCore", "Error in runnable: " + e10.getMessage(), e10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dc, code lost:
    
        if (r2.rJCQt16(r10, r0) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object uTIfLNK0(p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule r9, java.lang.Runnable r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z9.ANa7XE.uTIfLNK0(ai.protectt.app.security.shouldnotobfuscated.dto.Rule, java.lang.Runnable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(Rule rule, ContinuationImpl continuationImpl) {
        H8UuVVi h8UuVVi;
        String strBYzRfh;
        String str;
        if (continuationImpl instanceof H8UuVVi) {
            h8UuVVi = (H8UuVVi) continuationImpl;
            int i10 = h8UuVVi.qrcgs;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h8UuVVi.qrcgs = i10 - Integer.MIN_VALUE;
            } else {
                h8UuVVi = new H8UuVVi(this, continuationImpl);
            }
        } else {
            h8UuVVi = new H8UuVVi(this, continuationImpl);
        }
        Object obj = h8UuVVi.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = h8UuVVi.qrcgs;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                String strPs = nativeInteractor.ps(54);
                String strPs2 = nativeInteractor.ps(55);
                strBYzRfh = bYzRfh(strPs);
                LogUtil.INSTANCE.getClass();
                if (aNB31q(rule)) {
                    h8UuVVi.ihueSqAL = rule;
                    h8UuVVi.zhrt = strPs2;
                    h8UuVVi.yDLVZ = strBYzRfh;
                    h8UuVVi.qrcgs = 1;
                    Object objJAM6dcNA = jAM6dcNA(h8UuVVi);
                    if (objJAM6dcNA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strPs2;
                    obj = objJAM6dcNA;
                } else if (Intrinsics.areEqual(strBYzRfh, strPs2)) {
                    Ncz6mJ.xAepMXB(rule, strBYzRfh + "##" + Ncz6mJ.wZvYQ());
                } else {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                }
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = h8UuVVi.yDLVZ;
            str = h8UuVVi.zhrt;
            Rule rule2 = h8UuVVi.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            strBYzRfh = str2;
            rule = rule2;
            if (((Boolean) obj).booleanValue() && Intrinsics.areEqual(strBYzRfh, str)) {
                Ncz6mJ.xAepMXB(rule, strBYzRfh + "##" + Ncz6mJ.wZvYQ());
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static boolean myMyVU(X509Certificate[] x509CertificateArr) {
        String message;
        boolean z10 = KeEzd6Yp.eszJ2B0a;
        Intrinsics.checkNotNullParameter("", "<set-?>");
        KeEzd6Yp.uYRSwDm = "";
        int length = x509CertificateArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            X509Certificate x509Certificate = x509CertificateArr[i10];
            int i11 = i10 + 1;
            X509Certificate x509Certificate2 = x509CertificateArr[i11];
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                i10 = i11;
            } catch (Exception e10) {
                if (e10 instanceof SignatureException) {
                    message = "Invalid signature bytes/corrupt cert";
                } else if (e10 instanceof InvalidKeyException) {
                    message = "Issuer public key is invalid or incompatible";
                } else if (e10 instanceof NoSuchAlgorithmException) {
                    message = "Unsupported signature algorithm: " + e10.getMessage();
                } else if (e10 instanceof CertificateException) {
                    message = "Certificate encoding/format error";
                } else if (e10 instanceof NoSuchProviderException) {
                    message = "Missing security provider";
                } else {
                    message = e10.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                }
                boolean z11 = KeEzd6Yp.eszJ2B0a;
                StringBuilder sb2 = new StringBuilder("Signature Fail");
                sb2.append(npHpAFFKC.WsGoNTE + i10);
                sb2.append(" | reason:" + message);
                sb2.append(" | subject:" + x509Certificate.getSubjectX500Principal().getName());
                sb2.append(" | issuer:" + x509Certificate2.getSubjectX500Principal().getName());
                sb2.append(" | algo:" + x509Certificate.getSigAlgName());
                sb2.append(" | certExpiry:" + x509Certificate.getNotAfter());
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                KeEzd6Yp.uYRSwDm = string;
                LogUtil.error$default(LogUtil.INSTANCE, "ScanCore", "Certificate signature verification failed at index " + i10 + ": " + e10.getMessage(), null, 4, null);
                return false;
            }
        }
        return true;
    }

    public static final LinkedHashMap n84TFkA9(String str) {
        Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(new Regex(lLImZ.KttsJZbY), str, 0, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MatchResult matchResult : sequenceFindAll$default) {
            Pair pair = TuplesKt.to(matchResult.getGroupValues().get(1), matchResult.getGroupValues().get(2));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static void sMxPLer(Response response) {
        Integer timeperiod;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            ArrayList arrayList = KeEzd6Yp.dUI84;
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            if (!arrayList.contains(vulnerabilityCode)) {
                Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                Intrinsics.checkNotNull(vulnerabilityCode2);
                arrayList.add(vulnerabilityCode2);
            }
            Rule rule = new Rule();
            Integer vulnerabilityCode3 = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode3);
            rule.setRuleid(vulnerabilityCode3.intValue());
            rule.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            String str = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            rule.setSkipTimeStamp(str);
            HashMap map = KeEzd6Yp.ivfTYNl;
            AdaptiveConfigResponse adaptiveConfigResponse = (AdaptiveConfigResponse) map.get(response.getVulnerabilityCode());
            rule.setAlertSkipDuration((adaptiveConfigResponse == null || (timeperiod = adaptiveConfigResponse.getTimeperiod()) == null) ? 0 : timeperiod.intValue());
            ArrayList skipAlertResponse = N5ObrQe.wOqb;
            skipAlertResponse.add(rule);
            if (!skipAlertResponse.isEmpty()) {
                Intrinsics.checkNotNullParameter(skipAlertResponse, "skipAlertResponse");
                if (N5ObrQe.ewJcJR && N5ObrQe.fih7CMk != null) {
                    Intrinsics.checkNotNullParameter(skipAlertResponse, "skipAlertResponse");
                    vu.MY3jR.ivfTYNl(skipAlertResponse);
                }
            }
            if (N5ObrQe.vBdd.containsAll(N5ObrQe.weTnm)) {
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                ic4QO.fk0tr();
            }
            Set setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            if (arrayList.containsAll(setKeySet)) {
                Ic4QO ic4QO2 = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO2);
                ic4QO2.fk0tr();
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, cGjUweLtXwkulA.LERIMUjbxjT, e10.toString(), null, 4, null);
        }
    }
}
