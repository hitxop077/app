package yu;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build;
import java.util.Locale;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final String aXYSYCVY;
    public static final String dUI84;
    public static final String eLbhX59K;
    public static final String eszJ2B0a;
    public static final String ivfTYNl;
    public static final String oZ7qYn;
    public static final String osx7Pl0E;
    public static final Lazy qLLw0g;
    public static final String rjljd6i;
    public static final String zDWsfFRp;
    public static final String[] zPJpxWz;

    static {
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        eszJ2B0a = nativeInteractor.getThe1();
        aXYSYCVY = nativeInteractor.getThe2();
        eLbhX59K = nativeInteractor.getNamek();
        zDWsfFRp = nativeInteractor.getNamek2();
        ivfTYNl = nativeInteractor.getSpd();
        osx7Pl0E = nativeInteractor.getHdd();
        dUI84 = nativeInteractor.getPtd();
        oZ7qYn = nativeInteractor.getMfd();
        rjljd6i = nativeInteractor.getMod();
        zPJpxWz = nativeInteractor.getKSpaceWrapper();
        qLLw0g = LazyKt.lazy(Bv3FS.ihueSqAL);
    }

    public static String aXYSYCVY(PackageInfo packageInfo, String str) {
        for (String str2 : zPJpxWz) {
            if (Intrinsics.areEqual(str, str2)) {
                return null;
            }
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String str3 = applicationInfo != null ? applicationInfo.className : null;
        if (str3 == null) {
            str3 = "";
        }
        if (str3.length() > 0 && ivfTYNl(str3)) {
            return "application class: " + str3;
        }
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo : activityInfoArr) {
                String name = activityInfo.name;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (ivfTYNl(name)) {
                    return "activity: " + activityInfo.name;
                }
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null) {
            for (ProviderInfo providerInfo : providerInfoArr) {
                String name2 = providerInfo.name;
                Intrinsics.checkNotNullExpressionValue(name2, "name");
                if (ivfTYNl(name2)) {
                    return "provider: " + providerInfo.name;
                }
            }
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
        if (activityInfoArr2 != null) {
            for (ActivityInfo activityInfo2 : activityInfoArr2) {
                String name3 = activityInfo2.name;
                Intrinsics.checkNotNullExpressionValue(name3, "name");
                if (ivfTYNl(name3)) {
                    return "receiver: " + activityInfo2.name;
                }
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                String name4 = serviceInfo.name;
                Intrinsics.checkNotNullExpressionValue(name4, "name");
                if (ivfTYNl(name4)) {
                    return "service: " + serviceInfo.name;
                }
            }
        }
        return null;
    }

    public static String dUI84(PackageManager packageManager, String str) {
        try {
            String strOsx7Pl0E = osx7Pl0E(packageManager, str);
            if (Intrinsics.areEqual(strOsx7Pl0E, eszJ2B0a)) {
                return "application declares " + NativeInteractor.INSTANCE.getThe1();
            }
            if (!Intrinsics.areEqual(strOsx7Pl0E, aXYSYCVY)) {
                return null;
            }
            return "application declares " + NativeInteractor.INSTANCE.getThe2();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "KMDClass", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static String eLbhX59K(PackageManager packageManager, String str) {
        PackageInfo packageInfo;
        String str2;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(15L));
                Intrinsics.checkNotNull(packageInfo);
            } else {
                packageInfo = packageManager.getPackageInfo(str, (int) 15);
                Intrinsics.checkNotNull(packageInfo);
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str3 = applicationInfo != null ? applicationInfo.className : null;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            int i10 = 0;
            if (StringsKt.endsWith$default(str3, eLbhX59K, false, 2, (Object) null) || StringsKt.endsWith$default(str3, zDWsfFRp, false, 2, (Object) null)) {
                str2 = "Direct " + str3 + " Present";
                i10 = 4;
            } else {
                str2 = "";
            }
            String str5 = packageInfo.versionName;
            if (str5 != null) {
                str4 = str5;
            }
            if (oZ7qYn(str4)) {
                i10 += 3;
                str2 = ivfTYNl + " versionName: " + str4;
            }
            if (i10 >= 4) {
                return str2;
            }
            String strAXYSYCVY = aXYSYCVY(packageInfo, str);
            if (strAXYSYCVY != null) {
                i10 += 4;
                str2 = strAXYSYCVY;
            }
            if (i10 >= 4) {
                return str2;
            }
            return null;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "KMDClass", e10.toString(), null, 4, null);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        if (r7 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object eszJ2B0a(android.content.Context r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof yu.AAnYcst
            if (r0 == 0) goto L13
            r0 = r7
            yu.AAnYcst r0 = (yu.AAnYcst) r0
            int r1 = r0.zhrt
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zhrt = r1
            goto L18
        L13:
            yu.AAnYcst r0 = new yu.AAnYcst
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.ihueSqAL
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.zhrt
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L5d
            goto L5a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L5d
            goto L4c
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L5d
            r2 = 33
            if (r7 < r2) goto L4f
            tf9n8a5.O4Wup9pT r7 = tf9n8a5.O4Wup9pT.eszJ2B0a     // Catch: java.lang.Exception -> L5d
            r0.zhrt = r4     // Catch: java.lang.Exception -> L5d
            java.lang.Object r7 = r7.aXYSYCVY(r6, r0)     // Catch: java.lang.Exception -> L5d
            if (r7 != r1) goto L4c
            goto L59
        L4c:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L5d
            return r7
        L4f:
            tf9n8a5.O4Wup9pT r7 = tf9n8a5.O4Wup9pT.eszJ2B0a     // Catch: java.lang.Exception -> L5d
            r0.zhrt = r3     // Catch: java.lang.Exception -> L5d
            java.lang.Object r7 = r7.aXYSYCVY(r6, r0)     // Catch: java.lang.Exception -> L5d
            if (r7 != r1) goto L5a
        L59:
            return r1
        L5a:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L5d
            return r7
        L5d:
            r0 = move-exception
            r6 = r0
            ai.protectt.app.security.common.helper.LogUtil r0 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            java.lang.String r2 = r6.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "KMDClass"
            r3 = 0
            p021ai.protectt.app.security.common.helper.LogUtil.error$default(r0, r1, r2, r3, r4, r5)
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yu.MY3jR.eszJ2B0a(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static boolean ivfTYNl(String str) {
        for (String str2 : zPJpxWz) {
            if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static boolean oZ7qYn(String str) {
        if (str.length() == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) ivfTYNl, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) osx7Pl0E, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) dUI84, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) oZ7qYn, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) rjljd6i, false, 2, (Object) null);
    }

    public static String osx7Pl0E(PackageManager packageManager, String str) {
        String attributeValue;
        try {
            Resources resourcesForApplication = packageManager.getResourcesForApplication(str);
            Intrinsics.checkNotNullExpressionValue(resourcesForApplication, "getResourcesForApplication(...)");
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = resourcesForApplication.getAssets().openXmlResourceParser("AndroidManifest.xml");
            Intrinsics.checkNotNullExpressionValue(xmlResourceParserOpenXmlResourceParser, "openXmlResourceParser(...)");
            try {
                String str2 = null;
                for (int eventType = xmlResourceParserOpenXmlResourceParser.getEventType(); eventType != 1 && str2 == null; eventType = xmlResourceParserOpenXmlResourceParser.next()) {
                    if (eventType == 2) {
                        int attributeCount = xmlResourceParserOpenXmlResourceParser.getAttributeCount();
                        for (int i10 = 0; i10 < attributeCount; i10++) {
                            if (Intrinsics.areEqual(xmlResourceParserOpenXmlResourceParser.getAttributeName(i10), "theme") && (attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i10)) != null) {
                                Intrinsics.checkNotNull(attributeValue);
                                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(attributeValue, (CharSequence) "@"));
                                if (intOrNull != null) {
                                    try {
                                        String resourceEntryName = resourcesForApplication.getResourceEntryName(intOrNull.intValue());
                                        String str3 = eszJ2B0a;
                                        if (!(Intrinsics.areEqual(resourceEntryName, str3) ? true : Intrinsics.areEqual(resourceEntryName, "@style/" + str3))) {
                                            str3 = aXYSYCVY;
                                            if (Intrinsics.areEqual(resourceEntryName, str3) ? true : Intrinsics.areEqual(resourceEntryName, "@style/" + str3)) {
                                            }
                                        }
                                        str2 = str3;
                                        break;
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(xmlResourceParserOpenXmlResourceParser, null);
                return str2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(xmlResourceParserOpenXmlResourceParser, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "KMDClass", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static void zDWsfFRp(Context context, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LNd998w(rule, context, null), 2, null);
    }
}
