package xu;

import V9.CuakH3s9;
import V9.D4KLUvX;
import Z9.ANa7XE;
import Z9.Ic4QO;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi {
    public static HashMap aXYSYCVY;
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    public static int aXYSYCVY(Context context, String str) {
        try {
            String installingPackageName = Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(str).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(str);
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            String str2 = applicationInfo.sourceDir;
            if (Intrinsics.areEqual(installingPackageName, SFConstants.COM_ANDROID_VENDING)) {
                return 1;
            }
            if (installingPackageName != null) {
                return 2;
            }
            Intrinsics.checkNotNull(str2);
            return (StringsKt.startsWith$default(str2, "/system", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "/vendor", false, 2, (Object) null)) ? 3 : 4;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e10.toString(), null, 4, null);
            return 1;
        }
    }

    public static final void bsO5Vo(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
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

    public static final void c1pvtY(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static void dUI84(HashMap map) {
        aXYSYCVY = map;
    }

    public static String eLbhX59K(long j10) {
        try {
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j10));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e10.toString(), null, 4, null);
            return "";
        }
    }

    public static final void eszJ2B0a(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static final void jAM6dcNA(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static final void mTWLV(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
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

    public static PackageInfo n84TFkA9(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return context.getPackageManager().getPackageInfo(packageName, 4096);
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static void oZ7qYn(HashMap appHashMap, final Rule rule) {
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        N1vNRFSd n1vNRFSd3;
        Object next;
        Intrinsics.checkNotNullParameter(appHashMap, "appHashMap");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ANa7XE.uYRSwDm.clear();
        try {
            try {
                try {
                    Set<String> setKeySet = appHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    ArrayList arrayList = new ArrayList();
                    for (String str : setKeySet) {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        Context contextYDLVZ = NVYHbAY.yDLVZ();
                        Intrinsics.checkNotNull(str);
                        PackageInfo packageInfoN84TFkA9 = n84TFkA9(contextYDLVZ, str);
                        if (packageInfoN84TFkA9 != null) {
                            arrayList.add(packageInfoN84TFkA9);
                        }
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String[] strArr = packageInfo.requestedPermissions;
                        List listListOf = CollectionsKt.listOf("android.permission.BROADCAST_SMS");
                        if (strArr != null) {
                            Iterator it2 = listListOf.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!ArraysKt.contains(strArr, (String) next));
                            if (((String) next) != null) {
                                HashMap map = ANa7XE.uYRSwDm;
                                String packageName = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                String packageName2 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                map.put(packageName, MapsKt.getValue(appHashMap, packageName2));
                                LogUtil.INSTANCE.getClass();
                            }
                        }
                    }
                    HashMap map2 = ANa7XE.uYRSwDm;
                    if (map2.isEmpty()) {
                        map2.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd3 = CuakH3s9.ajI4U) != null && n1vNRFSd3.fdmP9GD.size() != 0) {
                            n1vNRFSd3.fdmP9GD.clear();
                            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity);
                            currentActivity.runOnUiThread(new Runnable() { // from class: xu.O5Z56VT6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.osx7Pl0E(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd4 = CuakH3s9.ajI4U;
                        if (n1vNRFSd4 != null && !map2.isEmpty()) {
                            n1vNRFSd4.fdmP9GD.clear();
                            for (String str2 : map2.keySet()) {
                                if (!n1vNRFSd4.fdmP9GD.contains(str2)) {
                                    n1vNRFSd4.fdmP9GD.add(str2);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: xu.Gyx10a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.rjljd6i(n1vNRFSd4);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO);
                        final N1vNRFSd n1vNRFSd5 = ic4QO.n84TFkA9;
                        if (n1vNRFSd5 != null) {
                            n1vNRFSd5.fdmP9GD.clear();
                            for (String str3 : map2.keySet()) {
                                if (!n1vNRFSd5.fdmP9GD.contains(str3)) {
                                    n1vNRFSd5.fdmP9GD.add(str3);
                                }
                            }
                            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity3 != null) {
                                currentActivity3.runOnUiThread(new Runnable() { // from class: xu.NUIvmoc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.c1pvtY(n1vNRFSd5);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Gson gson = new Gson();
                    HashMap map3 = ANa7XE.uYRSwDm;
                    String json = gson.toJson(map3);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Objects.toString(map3.keySet());
                    logUtil.getClass();
                } catch (Exception e10) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    LogUtil.error$default(logUtil2, "AppBlackListingUtils", String.valueOf(e10.getMessage()), null, 4, null);
                    HashMap map4 = ANa7XE.uYRSwDm;
                    if (map4.isEmpty()) {
                        map4.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd = CuakH3s9.ajI4U) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                            n1vNRFSd.fdmP9GD.clear();
                            Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity4);
                            currentActivity4.runOnUiThread(new Runnable() { // from class: xu.O5Z56VT6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.osx7Pl0E(rule);
                                }
                            });
                        }
                        logUtil2.getClass();
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd6 = CuakH3s9.ajI4U;
                        if (n1vNRFSd6 != null && !map4.isEmpty()) {
                            n1vNRFSd6.fdmP9GD.clear();
                            for (String str4 : map4.keySet()) {
                                if (!n1vNRFSd6.fdmP9GD.contains(str4)) {
                                    n1vNRFSd6.fdmP9GD.add(str4);
                                }
                            }
                            Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity5);
                            currentActivity5.runOnUiThread(new Runnable() { // from class: xu.Gyx10a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.rjljd6i(n1vNRFSd6);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO2 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO2);
                        final N1vNRFSd n1vNRFSd7 = ic4QO2.n84TFkA9;
                        if (n1vNRFSd7 != null) {
                            n1vNRFSd7.fdmP9GD.clear();
                            for (String str5 : map4.keySet()) {
                                if (!n1vNRFSd7.fdmP9GD.contains(str5)) {
                                    n1vNRFSd7.fdmP9GD.add(str5);
                                }
                            }
                            Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity6 != null) {
                                currentActivity6.runOnUiThread(new Runnable() { // from class: xu.NUIvmoc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.c1pvtY(n1vNRFSd7);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Gson gson2 = new Gson();
                    HashMap map5 = ANa7XE.uYRSwDm;
                    String json2 = gson2.toJson(map5);
                    Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json2);
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    Objects.toString(map5.keySet());
                    logUtil3.getClass();
                }
            } catch (Throwable th2) {
                try {
                    HashMap map6 = ANa7XE.uYRSwDm;
                    if (map6.isEmpty()) {
                        map6.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd2 = CuakH3s9.ajI4U) != null && n1vNRFSd2.fdmP9GD.size() != 0) {
                            n1vNRFSd2.fdmP9GD.clear();
                            Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity7);
                            currentActivity7.runOnUiThread(new Runnable() { // from class: xu.O5Z56VT6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.osx7Pl0E(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        throw th2;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd8 = CuakH3s9.ajI4U;
                        if (n1vNRFSd8 != null && !map6.isEmpty()) {
                            n1vNRFSd8.fdmP9GD.clear();
                            for (String str6 : map6.keySet()) {
                                if (!n1vNRFSd8.fdmP9GD.contains(str6)) {
                                    n1vNRFSd8.fdmP9GD.add(str6);
                                }
                            }
                            Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity8);
                            currentActivity8.runOnUiThread(new Runnable() { // from class: xu.Gyx10a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.rjljd6i(n1vNRFSd8);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO3 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO3);
                        final N1vNRFSd n1vNRFSd9 = ic4QO3.n84TFkA9;
                        if (n1vNRFSd9 != null) {
                            n1vNRFSd9.fdmP9GD.clear();
                            for (String str7 : map6.keySet()) {
                                if (!n1vNRFSd9.fdmP9GD.contains(str7)) {
                                    n1vNRFSd9.fdmP9GD.add(str7);
                                }
                            }
                            Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity9 != null) {
                                currentActivity9.runOnUiThread(new Runnable() { // from class: xu.NUIvmoc
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.c1pvtY(n1vNRFSd9);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                    Gson gson3 = new Gson();
                    HashMap map7 = ANa7XE.uYRSwDm;
                    String json3 = gson3.toJson(map7);
                    Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json3);
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    Objects.toString(map7.keySet());
                    logUtil4.getClass();
                    throw th2;
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e11.toString(), null, 4, null);
                    throw th2;
                }
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e12.toString(), null, 4, null);
        }
    }

    public static final void osx7Pl0E(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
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

    public static final void oyaOvpOs(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static final void q1ORKN(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static void qLLw0g(HashMap appHashMap, final Rule rule) {
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        N1vNRFSd n1vNRFSd3;
        Object next;
        Intrinsics.checkNotNullParameter(appHashMap, "appHashMap");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ANa7XE.uTIfLNK0.clear();
        try {
            try {
                try {
                    Set<String> setKeySet = appHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    ArrayList arrayList = new ArrayList();
                    for (String str : setKeySet) {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        Context contextYDLVZ = NVYHbAY.yDLVZ();
                        Intrinsics.checkNotNull(str);
                        PackageInfo packageInfoN84TFkA9 = n84TFkA9(contextYDLVZ, str);
                        if (packageInfoN84TFkA9 != null) {
                            arrayList.add(packageInfoN84TFkA9);
                        }
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String[] strArr = packageInfo.requestedPermissions;
                        List listListOf = CollectionsKt.listOf("android.permission.SEND_SMS_NO_CONFIRMATION");
                        if (strArr != null) {
                            Iterator it2 = listListOf.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!ArraysKt.contains(strArr, (String) next));
                            if (((String) next) != null) {
                                HashMap map = ANa7XE.uTIfLNK0;
                                String packageName = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                String packageName2 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                map.put(packageName, MapsKt.getValue(appHashMap, packageName2));
                                LogUtil.INSTANCE.getClass();
                            }
                        }
                    }
                    HashMap map2 = ANa7XE.uTIfLNK0;
                    if (map2.isEmpty()) {
                        map2.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd3 = CuakH3s9.e13FQ6) != null && n1vNRFSd3.fdmP9GD.size() != 0) {
                            n1vNRFSd3.fdmP9GD.clear();
                            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity);
                            currentActivity.runOnUiThread(new Runnable() { // from class: xu.VVpVRy
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.zPJpxWz(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd4 = CuakH3s9.e13FQ6;
                        if (n1vNRFSd4 != null && !map2.isEmpty()) {
                            n1vNRFSd4.fdmP9GD.clear();
                            for (String str2 : map2.keySet()) {
                                if (!n1vNRFSd4.fdmP9GD.contains(str2)) {
                                    n1vNRFSd4.fdmP9GD.add(str2);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: xu.HicDZW
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.eszJ2B0a(n1vNRFSd4);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO);
                        final N1vNRFSd n1vNRFSd5 = ic4QO.oyaOvpOs;
                        if (n1vNRFSd5 != null) {
                            n1vNRFSd5.fdmP9GD.clear();
                            for (String str3 : map2.keySet()) {
                                if (!n1vNRFSd5.fdmP9GD.contains(str3)) {
                                    n1vNRFSd5.fdmP9GD.add(str3);
                                }
                            }
                            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity3 != null) {
                                currentActivity3.runOnUiThread(new Runnable() { // from class: xu.Bv3FS
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.oyaOvpOs(n1vNRFSd5);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Gson gson = new Gson();
                    HashMap map3 = ANa7XE.uTIfLNK0;
                    String json = gson.toJson(map3);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Objects.toString(map3.keySet());
                    logUtil.getClass();
                } catch (Exception e10) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    LogUtil.error$default(logUtil2, "AppBlackListingUtils", String.valueOf(e10.getMessage()), null, 4, null);
                    HashMap map4 = ANa7XE.uTIfLNK0;
                    if (map4.isEmpty()) {
                        map4.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd = CuakH3s9.e13FQ6) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                            n1vNRFSd.fdmP9GD.clear();
                            Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity4);
                            currentActivity4.runOnUiThread(new Runnable() { // from class: xu.VVpVRy
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.zPJpxWz(rule);
                                }
                            });
                        }
                        logUtil2.getClass();
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd6 = CuakH3s9.e13FQ6;
                        if (n1vNRFSd6 != null && !map4.isEmpty()) {
                            n1vNRFSd6.fdmP9GD.clear();
                            for (String str4 : map4.keySet()) {
                                if (!n1vNRFSd6.fdmP9GD.contains(str4)) {
                                    n1vNRFSd6.fdmP9GD.add(str4);
                                }
                            }
                            Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity5);
                            currentActivity5.runOnUiThread(new Runnable() { // from class: xu.HicDZW
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.eszJ2B0a(n1vNRFSd6);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO2 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO2);
                        final N1vNRFSd n1vNRFSd7 = ic4QO2.oyaOvpOs;
                        if (n1vNRFSd7 != null) {
                            n1vNRFSd7.fdmP9GD.clear();
                            for (String str5 : map4.keySet()) {
                                if (!n1vNRFSd7.fdmP9GD.contains(str5)) {
                                    n1vNRFSd7.fdmP9GD.add(str5);
                                }
                            }
                            Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity6 != null) {
                                currentActivity6.runOnUiThread(new Runnable() { // from class: xu.Bv3FS
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.oyaOvpOs(n1vNRFSd7);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Gson gson2 = new Gson();
                    HashMap map5 = ANa7XE.uTIfLNK0;
                    String json2 = gson2.toJson(map5);
                    Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json2);
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    Objects.toString(map5.keySet());
                    logUtil3.getClass();
                }
            } catch (Throwable th2) {
                try {
                    HashMap map6 = ANa7XE.uTIfLNK0;
                    if (map6.isEmpty()) {
                        map6.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd2 = CuakH3s9.e13FQ6) != null && n1vNRFSd2.fdmP9GD.size() != 0) {
                            n1vNRFSd2.fdmP9GD.clear();
                            Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity7);
                            currentActivity7.runOnUiThread(new Runnable() { // from class: xu.VVpVRy
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.zPJpxWz(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        throw th2;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd8 = CuakH3s9.e13FQ6;
                        if (n1vNRFSd8 != null && !map6.isEmpty()) {
                            n1vNRFSd8.fdmP9GD.clear();
                            for (String str6 : map6.keySet()) {
                                if (!n1vNRFSd8.fdmP9GD.contains(str6)) {
                                    n1vNRFSd8.fdmP9GD.add(str6);
                                }
                            }
                            Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity8);
                            currentActivity8.runOnUiThread(new Runnable() { // from class: xu.HicDZW
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.eszJ2B0a(n1vNRFSd8);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO3 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO3);
                        final N1vNRFSd n1vNRFSd9 = ic4QO3.oyaOvpOs;
                        if (n1vNRFSd9 != null) {
                            n1vNRFSd9.fdmP9GD.clear();
                            for (String str7 : map6.keySet()) {
                                if (!n1vNRFSd9.fdmP9GD.contains(str7)) {
                                    n1vNRFSd9.fdmP9GD.add(str7);
                                }
                            }
                            Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity9 != null) {
                                currentActivity9.runOnUiThread(new Runnable() { // from class: xu.Bv3FS
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.oyaOvpOs(n1vNRFSd9);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                    Gson gson3 = new Gson();
                    HashMap map7 = ANa7XE.uTIfLNK0;
                    String json3 = gson3.toJson(map7);
                    Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json3);
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    Objects.toString(map7.keySet());
                    logUtil4.getClass();
                    throw th2;
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e11.toString(), null, 4, null);
                    throw th2;
                }
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e12.toString(), null, 4, null);
        }
    }

    public static void rJCQt16(HashMap appHashMap, final Rule rule) {
        Object next;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(appHashMap, "appHashMap");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ANa7XE.aB0u11().clear();
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    List<Params> addparmsList = rule.getAddparmsList();
                    if (addparmsList != null) {
                        Iterator<T> it2 = addparmsList.iterator();
                        while (it2.hasNext()) {
                            String addpar1 = ((Params) it2.next()).getAddpar1();
                            if (addpar1 != null && !Intrinsics.areEqual(addpar1, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                                arrayList.add(addpar1);
                            }
                        }
                    }
                    Set<String> setKeySet = appHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : setKeySet) {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        Context contextYDLVZ = NVYHbAY.yDLVZ();
                        Intrinsics.checkNotNull(str);
                        PackageInfo packageInfoN84TFkA9 = n84TFkA9(contextYDLVZ, str);
                        if (packageInfoN84TFkA9 != null) {
                            arrayList2.add(packageInfoN84TFkA9);
                        }
                    }
                    ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    ArrayList arrayListO2Yc6s8 = ANa7XE.o2Yc6s8(NVYHbAY.yDLVZ());
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Objects.toString(arrayListO2Yc6s8);
                    logUtil.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList2.get(i11);
                        i11++;
                        if (arrayListO2Yc6s8.contains(((PackageInfo) obj).packageName)) {
                            arrayList3.add(obj);
                        }
                    }
                    Set<String> setIntersect = CollectionsKt.intersect(arrayList, CollectionsKt.toSet(ANa7XE.sVizei()));
                    if (!setIntersect.isEmpty()) {
                        for (String str2 : setIntersect) {
                            if (!ANa7XE.aB0u11().containsKey(str2)) {
                                String strZDWsfFRp = zDWsfFRp(str2);
                                if (Ncz6mJ.oG3PNj()) {
                                    NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                                    string2 = Ncz6mJ.rJCQt16(NVYHbAY.yDLVZ(), str2).toString();
                                } else {
                                    string2 = "";
                                }
                                HashMap mapAB0u11 = ANa7XE.aB0u11();
                                if (strZDWsfFRp == null) {
                                    strZDWsfFRp = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                                }
                                mapAB0u11.put(str2, "|" + strZDWsfFRp + "#" + string2 + "#" + CollectionsKt.toList(arrayList) + "|");
                            }
                        }
                    }
                    int size2 = arrayList3.size();
                    while (i10 < size2) {
                        Object obj2 = arrayList3.get(i10);
                        i10++;
                        PackageInfo packageInfo = (PackageInfo) obj2;
                        String[] strArr = packageInfo.requestedPermissions;
                        List listListOf = CollectionsKt.listOf("android.permission.SEND_SMS");
                        if (strArr != null) {
                            Iterator it3 = listListOf.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it3.next();
                            } while (!ArraysKt.contains(strArr, (String) next));
                            if (((String) next) != null) {
                                if (Ncz6mJ.oG3PNj()) {
                                    NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
                                    Context contextYDLVZ2 = NVYHbAY.yDLVZ();
                                    String packageName = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                    string = Ncz6mJ.rJCQt16(contextYDLVZ2, packageName).toString();
                                } else {
                                    string = "";
                                }
                                String packageName2 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                String strZDWsfFRp2 = zDWsfFRp(packageName2);
                                if (Intrinsics.areEqual(string, "")) {
                                    HashMap mapAB0u12 = ANa7XE.aB0u11();
                                    String packageName3 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                                    String packageName4 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName4, "packageName");
                                    mapAB0u12.put(packageName3, "|" + strZDWsfFRp2 + "#" + MapsKt.getValue(appHashMap, packageName4) + "|");
                                } else {
                                    HashMap mapAB0u13 = ANa7XE.aB0u11();
                                    String packageName5 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName5, "packageName");
                                    String packageName6 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName6, "packageName");
                                    mapAB0u13.put(packageName5, "|" + strZDWsfFRp2 + "#" + MapsKt.getValue(appHashMap, packageName6) + "#" + string + "|");
                                }
                                LogUtil.INSTANCE.getClass();
                            }
                        }
                    }
                    if (ANa7XE.aB0u11().isEmpty()) {
                        ANa7XE.aB0u11().clear();
                        if (ANa7XE.pGHyP()) {
                            ArrayList arrayList4 = CuakH3s9.eLbhX59K;
                            N1vNRFSd n1vNRFSdELbhX59K = D4KLUvX.eLbhX59K();
                            if (n1vNRFSdELbhX59K != null && n1vNRFSdELbhX59K.rjljd6i().size() != 0) {
                                n1vNRFSdELbhX59K.rjljd6i().clear();
                                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity);
                                currentActivity.runOnUiThread(new Runnable() { // from class: xu.VI3TfJlk
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.mTWLV(rule);
                                    }
                                });
                            }
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList5 = CuakH3s9.eLbhX59K;
                        final N1vNRFSd n1vNRFSdELbhX59K2 = D4KLUvX.eLbhX59K();
                        if (n1vNRFSdELbhX59K2 != null && !ANa7XE.aB0u11().isEmpty()) {
                            n1vNRFSdELbhX59K2.rjljd6i().clear();
                            for (String str3 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSdELbhX59K2.rjljd6i().contains(str3)) {
                                    n1vNRFSdELbhX59K2.rjljd6i().add(str3);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: xu.SFMiYa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.uYRSwDm(n1vNRFSdELbhX59K2);
                                }
                            });
                        }
                    } else {
                        NVYHbAY nVYHbAY5 = N5ObrQe.zhrt;
                        Ic4QO ic4QOJy5Wq = NVYHbAY.jy5Wq();
                        Intrinsics.checkNotNull(ic4QOJy5Wq);
                        final N1vNRFSd n1vNRFSd = ic4QOJy5Wq.rJCQt16;
                        if (n1vNRFSd != null) {
                            n1vNRFSd.rjljd6i().clear();
                            for (String str4 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSd.rjljd6i().contains(str4)) {
                                    n1vNRFSd.rjljd6i().add(str4);
                                }
                            }
                            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity3 != null) {
                                currentActivity3.runOnUiThread(new Runnable() { // from class: xu.U080F
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.yxejkub(n1vNRFSd);
                                    }
                                });
                            }
                        }
                    }
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    ANa7XE.aB0u11().keySet().size();
                    logUtil2.getClass();
                    if (ANa7XE.aB0u11().keySet().size() != 0) {
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        String json = new Gson().toJson(ANa7XE.aB0u11());
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        Ncz6mJ.xAepMXB(rule, json);
                    }
                    if (!ANa7XE.hOK23P5() || ANa7XE.aB0u11().isEmpty()) {
                        return;
                    }
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(rule.getRuleid(), new ArrayList(ANa7XE.aB0u11().keySet()));
                } catch (Exception e10) {
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    LogUtil.error$default(logUtil3, "AppBlackListingUtils", String.valueOf(e10.getMessage()), null, 4, null);
                    if (ANa7XE.aB0u11().isEmpty()) {
                        ANa7XE.aB0u11().clear();
                        if (ANa7XE.pGHyP()) {
                            ArrayList arrayList6 = CuakH3s9.eLbhX59K;
                            N1vNRFSd n1vNRFSdELbhX59K3 = D4KLUvX.eLbhX59K();
                            if (n1vNRFSdELbhX59K3 != null && n1vNRFSdELbhX59K3.rjljd6i().size() != 0) {
                                n1vNRFSdELbhX59K3.rjljd6i().clear();
                                Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity4);
                                currentActivity4.runOnUiThread(new Runnable() { // from class: xu.VI3TfJlk
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.mTWLV(rule);
                                    }
                                });
                            }
                        }
                        logUtil3.getClass();
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList7 = CuakH3s9.eLbhX59K;
                        final N1vNRFSd n1vNRFSdELbhX59K4 = D4KLUvX.eLbhX59K();
                        if (n1vNRFSdELbhX59K4 != null && !ANa7XE.aB0u11().isEmpty()) {
                            n1vNRFSdELbhX59K4.rjljd6i().clear();
                            for (String str5 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSdELbhX59K4.rjljd6i().contains(str5)) {
                                    n1vNRFSdELbhX59K4.rjljd6i().add(str5);
                                }
                            }
                            Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity5);
                            currentActivity5.runOnUiThread(new Runnable() { // from class: xu.SFMiYa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.uYRSwDm(n1vNRFSdELbhX59K4);
                                }
                            });
                        }
                    } else {
                        NVYHbAY nVYHbAY6 = N5ObrQe.zhrt;
                        Ic4QO ic4QOJy5Wq2 = NVYHbAY.jy5Wq();
                        Intrinsics.checkNotNull(ic4QOJy5Wq2);
                        final N1vNRFSd n1vNRFSd2 = ic4QOJy5Wq2.rJCQt16;
                        if (n1vNRFSd2 != null) {
                            n1vNRFSd2.rjljd6i().clear();
                            for (String str6 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSd2.rjljd6i().contains(str6)) {
                                    n1vNRFSd2.rjljd6i().add(str6);
                                }
                            }
                            Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity6 != null) {
                                currentActivity6.runOnUiThread(new Runnable() { // from class: xu.U080F
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.yxejkub(n1vNRFSd2);
                                    }
                                });
                            }
                        }
                    }
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    ANa7XE.aB0u11().keySet().size();
                    logUtil4.getClass();
                    if (ANa7XE.aB0u11().keySet().size() != 0) {
                        Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                        String json2 = new Gson().toJson(ANa7XE.aB0u11());
                        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                        Ncz6mJ.xAepMXB(rule, json2);
                    }
                    if (!ANa7XE.hOK23P5() || ANa7XE.aB0u11().isEmpty()) {
                        return;
                    }
                    Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(rule.getRuleid(), new ArrayList(ANa7XE.aB0u11().keySet()));
                }
            } catch (Throwable th2) {
                try {
                    if (ANa7XE.aB0u11().isEmpty()) {
                        ANa7XE.aB0u11().clear();
                        if (ANa7XE.pGHyP()) {
                            ArrayList arrayList8 = CuakH3s9.eLbhX59K;
                            N1vNRFSd n1vNRFSdELbhX59K5 = D4KLUvX.eLbhX59K();
                            if (n1vNRFSdELbhX59K5 != null && n1vNRFSdELbhX59K5.rjljd6i().size() != 0) {
                                n1vNRFSdELbhX59K5.rjljd6i().clear();
                                Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity7);
                                currentActivity7.runOnUiThread(new Runnable() { // from class: xu.VI3TfJlk
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.mTWLV(rule);
                                    }
                                });
                            }
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        throw th2;
                    }
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList9 = CuakH3s9.eLbhX59K;
                        final N1vNRFSd n1vNRFSdELbhX59K6 = D4KLUvX.eLbhX59K();
                        if (n1vNRFSdELbhX59K6 != null && !ANa7XE.aB0u11().isEmpty()) {
                            n1vNRFSdELbhX59K6.rjljd6i().clear();
                            for (String str7 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSdELbhX59K6.rjljd6i().contains(str7)) {
                                    n1vNRFSdELbhX59K6.rjljd6i().add(str7);
                                }
                            }
                            Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity8);
                            currentActivity8.runOnUiThread(new Runnable() { // from class: xu.SFMiYa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.uYRSwDm(n1vNRFSdELbhX59K6);
                                }
                            });
                        }
                    } else {
                        NVYHbAY nVYHbAY7 = N5ObrQe.zhrt;
                        Ic4QO ic4QOJy5Wq3 = NVYHbAY.jy5Wq();
                        Intrinsics.checkNotNull(ic4QOJy5Wq3);
                        final N1vNRFSd n1vNRFSd3 = ic4QOJy5Wq3.rJCQt16;
                        if (n1vNRFSd3 != null) {
                            n1vNRFSd3.rjljd6i().clear();
                            for (String str8 : ANa7XE.aB0u11().keySet()) {
                                if (!n1vNRFSd3.rjljd6i().contains(str8)) {
                                    n1vNRFSd3.rjljd6i().add(str8);
                                }
                            }
                            Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity9 != null) {
                                currentActivity9.runOnUiThread(new Runnable() { // from class: xu.U080F
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.yxejkub(n1vNRFSd3);
                                    }
                                });
                            }
                        }
                    }
                    LogUtil logUtil5 = LogUtil.INSTANCE;
                    ANa7XE.aB0u11().keySet().size();
                    logUtil5.getClass();
                    if (ANa7XE.aB0u11().keySet().size() != 0) {
                        Ncz6mJ ncz6mJ8 = Ncz6mJ.eszJ2B0a;
                        String json3 = new Gson().toJson(ANa7XE.aB0u11());
                        Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                        Ncz6mJ.xAepMXB(rule, json3);
                    }
                    if (!ANa7XE.hOK23P5() || ANa7XE.aB0u11().isEmpty()) {
                        throw th2;
                    }
                    Ncz6mJ ncz6mJ9 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(rule.getRuleid(), new ArrayList(ANa7XE.aB0u11().keySet()));
                    throw th2;
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e11.toString(), null, 4, null);
                    throw th2;
                }
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e12.toString(), null, 4, null);
        }
    }

    public static final void rjljd6i(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static boolean rtsRj(Context context, String str) {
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
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", String.valueOf(e10.getMessage()), null, 4, null);
            return false;
        }
    }

    public static void sMxPLer(HashMap appHashMap, final Rule rule) {
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        N1vNRFSd n1vNRFSd3;
        Object next;
        Intrinsics.checkNotNullParameter(appHashMap, "appHashMap");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ANa7XE.yxejkub.clear();
        try {
            try {
                try {
                    Set<String> setKeySet = appHashMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    ArrayList arrayList = new ArrayList();
                    for (String str : setKeySet) {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        Context contextYDLVZ = NVYHbAY.yDLVZ();
                        Intrinsics.checkNotNull(str);
                        PackageInfo packageInfoN84TFkA9 = n84TFkA9(contextYDLVZ, str);
                        if (packageInfoN84TFkA9 != null) {
                            arrayList.add(packageInfoN84TFkA9);
                        }
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String[] strArr = packageInfo.requestedPermissions;
                        List listListOf = CollectionsKt.listOf("android.permission.CALL_PHONE");
                        if (strArr != null) {
                            Iterator it2 = listListOf.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!ArraysKt.contains(strArr, (String) next));
                            if (((String) next) != null) {
                                HashMap map = ANa7XE.yxejkub;
                                String packageName = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                String packageName2 = packageInfo.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                map.put(packageName, MapsKt.getValue(appHashMap, packageName2));
                                LogUtil.INSTANCE.getClass();
                            }
                        }
                    }
                    HashMap map2 = ANa7XE.yxejkub;
                    if (map2.isEmpty()) {
                        map2.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd3 = CuakH3s9.yRhi0ouT) != null && n1vNRFSd3.fdmP9GD.size() != 0) {
                            n1vNRFSd3.fdmP9GD.clear();
                            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity);
                            currentActivity.runOnUiThread(new Runnable() { // from class: xu.Lx1jI
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.bsO5Vo(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd4 = CuakH3s9.yRhi0ouT;
                        if (n1vNRFSd4 != null && !map2.isEmpty()) {
                            n1vNRFSd4.fdmP9GD.clear();
                            for (String str2 : map2.keySet()) {
                                if (!n1vNRFSd4.fdmP9GD.contains(str2)) {
                                    n1vNRFSd4.fdmP9GD.add(str2);
                                }
                            }
                            Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity2);
                            currentActivity2.runOnUiThread(new Runnable() { // from class: xu.AXWzg4r
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.jAM6dcNA(n1vNRFSd4);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO);
                        final N1vNRFSd n1vNRFSd5 = ic4QO.bsO5Vo;
                        if (n1vNRFSd5 != null) {
                            n1vNRFSd5.fdmP9GD.clear();
                            for (String str3 : map2.keySet()) {
                                if (!n1vNRFSd5.fdmP9GD.contains(str3)) {
                                    n1vNRFSd5.fdmP9GD.add(str3);
                                }
                            }
                            Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity3 != null) {
                                currentActivity3.runOnUiThread(new Runnable() { // from class: xu.JQAVH
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.q1ORKN(n1vNRFSd5);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Gson gson = new Gson();
                    HashMap map3 = ANa7XE.yxejkub;
                    String json = gson.toJson(map3);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Objects.toString(map3.keySet());
                    logUtil.getClass();
                } catch (Exception e10) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    LogUtil.error$default(logUtil2, "AppBlackListingUtils", String.valueOf(e10.getMessage()), null, 4, null);
                    HashMap map4 = ANa7XE.yxejkub;
                    if (map4.isEmpty()) {
                        map4.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd = CuakH3s9.yRhi0ouT) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                            n1vNRFSd.fdmP9GD.clear();
                            Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity4);
                            currentActivity4.runOnUiThread(new Runnable() { // from class: xu.Lx1jI
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.bsO5Vo(rule);
                                }
                            });
                        }
                        logUtil2.getClass();
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        return;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd6 = CuakH3s9.yRhi0ouT;
                        if (n1vNRFSd6 != null && !map4.isEmpty()) {
                            n1vNRFSd6.fdmP9GD.clear();
                            for (String str4 : map4.keySet()) {
                                if (!n1vNRFSd6.fdmP9GD.contains(str4)) {
                                    n1vNRFSd6.fdmP9GD.add(str4);
                                }
                            }
                            Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity5);
                            currentActivity5.runOnUiThread(new Runnable() { // from class: xu.AXWzg4r
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.jAM6dcNA(n1vNRFSd6);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO2 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO2);
                        final N1vNRFSd n1vNRFSd7 = ic4QO2.bsO5Vo;
                        if (n1vNRFSd7 != null) {
                            n1vNRFSd7.fdmP9GD.clear();
                            for (String str5 : map4.keySet()) {
                                if (!n1vNRFSd7.fdmP9GD.contains(str5)) {
                                    n1vNRFSd7.fdmP9GD.add(str5);
                                }
                            }
                            Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity6 != null) {
                                currentActivity6.runOnUiThread(new Runnable() { // from class: xu.JQAVH
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.q1ORKN(n1vNRFSd7);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Gson gson2 = new Gson();
                    HashMap map5 = ANa7XE.yxejkub;
                    String json2 = gson2.toJson(map5);
                    Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json2);
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    Objects.toString(map5.keySet());
                    logUtil3.getClass();
                }
            } catch (Throwable th2) {
                try {
                    HashMap map6 = ANa7XE.yxejkub;
                    if (map6.isEmpty()) {
                        map6.clear();
                        if (ANa7XE.pGHyP() && (n1vNRFSd2 = CuakH3s9.yRhi0ouT) != null && n1vNRFSd2.fdmP9GD.size() != 0) {
                            n1vNRFSd2.fdmP9GD.clear();
                            Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity7);
                            currentActivity7.runOnUiThread(new Runnable() { // from class: xu.Lx1jI
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.bsO5Vo(rule);
                                }
                            });
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                        throw th2;
                    }
                    if (ANa7XE.pGHyP()) {
                        final N1vNRFSd n1vNRFSd8 = CuakH3s9.yRhi0ouT;
                        if (n1vNRFSd8 != null && !map6.isEmpty()) {
                            n1vNRFSd8.fdmP9GD.clear();
                            for (String str6 : map6.keySet()) {
                                if (!n1vNRFSd8.fdmP9GD.contains(str6)) {
                                    n1vNRFSd8.fdmP9GD.add(str6);
                                }
                            }
                            Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity8);
                            currentActivity8.runOnUiThread(new Runnable() { // from class: xu.AXWzg4r
                                @Override // java.lang.Runnable
                                public final void run() {
                                    JmXmcSi.jAM6dcNA(n1vNRFSd8);
                                }
                            });
                        }
                    } else {
                        Ic4QO ic4QO3 = N5ObrQe.b21f;
                        Intrinsics.checkNotNull(ic4QO3);
                        final N1vNRFSd n1vNRFSd9 = ic4QO3.bsO5Vo;
                        if (n1vNRFSd9 != null) {
                            n1vNRFSd9.fdmP9GD.clear();
                            for (String str7 : map6.keySet()) {
                                if (!n1vNRFSd9.fdmP9GD.contains(str7)) {
                                    n1vNRFSd9.fdmP9GD.add(str7);
                                }
                            }
                            Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity9 != null) {
                                currentActivity9.runOnUiThread(new Runnable() { // from class: xu.JQAVH
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        JmXmcSi.q1ORKN(n1vNRFSd9);
                                    }
                                });
                            }
                        }
                    }
                    Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                    Gson gson3 = new Gson();
                    HashMap map7 = ANa7XE.yxejkub;
                    String json3 = gson3.toJson(map7);
                    Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                    Ncz6mJ.xAepMXB(rule, json3);
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    Objects.toString(map7.keySet());
                    logUtil4.getClass();
                    throw th2;
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e11.toString(), null, 4, null);
                    throw th2;
                }
            }
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e12.toString(), null, 4, null);
        }
    }

    public static boolean uTIfLNK0(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getPackageInfo(str, 0).firstInstallTime <= packageManager.getPackageInfo(SFConstants.COM_ANDROID_VENDING, 0).firstInstallTime;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", "Error: " + e10.getMessage(), null, 4, null);
            return false;
        }
    }

    public static final void uYRSwDm(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static final void yxejkub(N1vNRFSd it2) {
        Intrinsics.checkNotNullParameter(it2, "$it");
        it2.notifyDataSetChanged();
    }

    public static String zDWsfFRp(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                return NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(pkgName).getInstallingPackageName();
            }
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(pkgName);
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        } catch (Exception unused) {
        }
    }

    public static final void zPJpxWz(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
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

    public final synchronized HashMap ivfTYNl(Context context) {
        HashMap map;
        Object obj;
        String packageName;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
                Intrinsics.checkNotNullParameter(context, "context");
                List listOsx7Pl0E = o4Wup9pT.osx7Pl0E(context);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listOsx7Pl0E.iterator();
                while (it2.hasNext()) {
                    ApplicationInfo applicationInfo = ((PackageInfo) it2.next()).applicationInfo;
                    if (applicationInfo != null) {
                        arrayList.add(applicationInfo);
                    }
                }
                map = new HashMap();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    ApplicationInfo applicationInfo2 = (ApplicationInfo) obj2;
                    boolean z10 = true;
                    if ((applicationInfo2.flags & 1) == 0) {
                        String packageName2 = applicationInfo2.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                        int iAXYSYCVY = aXYSYCVY(context, packageName2);
                        if (iAXYSYCVY == 2) {
                            String packageName3 = applicationInfo2.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                            if (rtsRj(context, packageName3)) {
                                String installingPackageName = Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(applicationInfo2.packageName).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(applicationInfo2.packageName);
                                int size2 = arrayList.size();
                                int i11 = 0;
                                do {
                                    if (i11 >= size2) {
                                        obj = null;
                                        break;
                                    }
                                    obj = arrayList.get(i11);
                                    i11++;
                                    packageName = ((ApplicationInfo) obj).packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                                } while (!StringsKt.contains$default((CharSequence) packageName, (CharSequence) String.valueOf(installingPackageName), false, 2, (Object) null));
                                ApplicationInfo applicationInfo3 = (ApplicationInfo) obj;
                                Intrinsics.checkNotNull(applicationInfo3);
                                if ((applicationInfo3.flags & 1) == 0) {
                                    z10 = false;
                                }
                                if (z10) {
                                    String packageName4 = applicationInfo3.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName4, "packageName");
                                    if (StringsKt.contains$default((CharSequence) packageName4, (CharSequence) "installer", false, 2, (Object) null)) {
                                        String packageName5 = applicationInfo2.packageName;
                                        Intrinsics.checkNotNullExpressionValue(packageName5, "packageName");
                                        map.put(packageName5, installingPackageName + "|isSystemApp:" + z10);
                                    }
                                } else {
                                    String packageName6 = applicationInfo2.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName6, "packageName");
                                    map.put(packageName6, installingPackageName + "|isSystemApp:" + z10);
                                }
                            }
                        } else if (iAXYSYCVY == 4) {
                            String packageName7 = applicationInfo2.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName7, "packageName");
                            if (!uTIfLNK0(context, packageName7)) {
                                String packageName8 = applicationInfo2.packageName;
                                Intrinsics.checkNotNullExpressionValue(packageName8, "packageName");
                                if (rtsRj(context, packageName8)) {
                                    PackageManager packageManager = context.getPackageManager();
                                    PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo2.packageName, 0);
                                    long j10 = packageInfo.firstInstallTime;
                                    long j11 = packageManager.getPackageInfo(SFConstants.COM_ANDROID_VENDING, 0).firstInstallTime;
                                    String packageName9 = packageInfo.packageName;
                                    Intrinsics.checkNotNullExpressionValue(packageName9, "packageName");
                                    map.put(packageName9, eLbhX59K(j10) + "|" + eLbhX59K(j11));
                                }
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "AppBlackListingUtils", e10.toString(), null, 4, null);
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return map;
    }
}
