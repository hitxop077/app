package C5;

import Jq.nWf.npHpAFFKC;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JQAVH {
    public static ArrayList aXYSYCVY(Context context, List allowlist, List blacklist, boolean z10, boolean z11, boolean z12) {
        Object objM429constructorimpl;
        boolean z13;
        Object objM429constructorimpl2;
        Set set;
        ServiceInfo serviceInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(allowlist, "allowlist");
        Intrinsics.checkNotNullParameter(blacklist, "blacklist");
        PackageManager pm2 = context.getPackageManager();
        Intrinsics.checkNotNullParameter(context, "context");
        Set setZDWsfFRp = zDWsfFRp(context);
        if (z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager == null) {
                set = SetsKt.emptySet();
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(accessibilityManager.getEnabledAccessibilityServiceList(-1));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                    objM429constructorimpl2 = null;
                }
                List listEmptyList = (List) objM429constructorimpl2;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    ResolveInfo resolveInfo = ((AccessibilityServiceInfo) it2.next()).getResolveInfo();
                    String str = (resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null) ? null : serviceInfo.packageName;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                set = CollectionsKt.toSet(arrayList);
            }
            setZDWsfFRp = SetsKt.plus(setZDWsfFRp, (Iterable) set);
        }
        ArrayList arrayListELbhX59K = eLbhX59K(allowlist);
        ArrayList arrayListELbhX59K2 = eLbhX59K(blacklist);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = setZDWsfFRp.iterator();
        while (true) {
            boolean z14 = false;
            if (!it3.hasNext()) {
                break;
            }
            String str2 = (String) it3.next();
            Intrinsics.checkNotNull(pm2);
            try {
                pm2.getApplicationInfo(str2, 0);
                z13 = true;
            } catch (Exception unused) {
                z13 = false;
            }
            if (!z13) {
                arrayList2.add(new AAnYcst(str2, "", N1vNRFSd.RUNNING, LNd998w.NONPLAY, false, RFQ3AA8.AAF_3));
                if (z10) {
                }
            }
            String strEszJ2B0a = z13 ? ItX6BnZf.eszJ2B0a(context, str2) : null;
            String strAXYSYCVY = strEszJ2B0a != null ? ItX6BnZf.aXYSYCVY(strEszJ2B0a) : null;
            if (z13 && ivfTYNl(pm2, str2)) {
                z14 = true;
            }
            LNd998w lNd998w = z14 ? LNd998w.PLAY : LNd998w.NONPLAY;
            if (!arrayListELbhX59K2.isEmpty()) {
                Iterator it4 = arrayListELbhX59K2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Pair pair = (Pair) it4.next();
                        String str3 = (String) pair.component1();
                        String str4 = (String) pair.component2();
                        if (Intrinsics.areEqual(str3, str2) && (str4.length() == 0 || (strAXYSYCVY != null && Intrinsics.areEqual(strAXYSYCVY, str4)))) {
                            String str5 = strEszJ2B0a == null ? SDKConstants.UNKNOWN : strEszJ2B0a;
                            arrayList2.add(z14 ? new AAnYcst(str2, str5, N1vNRFSd.RUNNING, LNd998w.PLAY, true, RFQ3AA8.AAF_4) : new AAnYcst(str2, str5, N1vNRFSd.RUNNING, LNd998w.NONPLAY, true, RFQ3AA8.AAF));
                        }
                    }
                }
            }
            if (!z13 || !osx7Pl0E(pm2, str2)) {
                if (z14) {
                    String str6 = strEszJ2B0a;
                    arrayList2.add(new AAnYcst(str2, str6 == null ? SDKConstants.UNKNOWN : str6, N1vNRFSd.RUNNING, LNd998w.PLAY, false, RFQ3AA8.AAF_0));
                } else {
                    String str7 = strEszJ2B0a;
                    if (strAXYSYCVY == null) {
                        arrayList2.add(new AAnYcst(str2, SDKConstants.UNKNOWN, N1vNRFSd.RUNNING, lNd998w, false, RFQ3AA8.AAF_2));
                        if (!arrayListELbhX59K.isEmpty()) {
                            Iterator it5 = arrayListELbhX59K.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    Pair pair2 = (Pair) it5.next();
                                    String str8 = (String) pair2.component1();
                                    String str9 = (String) pair2.component2();
                                    if (Intrinsics.areEqual(str8, str2) && Intrinsics.areEqual(str9, SDKConstants.UNKNOWN)) {
                                        break;
                                    }
                                }
                            }
                        }
                        arrayList2.add(new AAnYcst(str2, SDKConstants.UNKNOWN, N1vNRFSd.RUNNING, LNd998w.NONPLAY, true, RFQ3AA8.AAF));
                        break;
                    }
                    if (!arrayListELbhX59K.isEmpty()) {
                        Iterator it6 = arrayListELbhX59K.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                Pair pair3 = (Pair) it6.next();
                                String str10 = (String) pair3.component1();
                                String str11 = (String) pair3.component2();
                                if (!Intrinsics.areEqual(str10, str2) || !Intrinsics.areEqual(str11, strAXYSYCVY)) {
                                }
                            }
                        }
                    }
                    arrayList2.add(new AAnYcst(str2, str7 == null ? SDKConstants.UNKNOWN : str7, N1vNRFSd.RUNNING, LNd998w.NONPLAY, true, RFQ3AA8.AAF));
                }
            }
        }
        if (z12) {
            Intrinsics.checkNotNull(pm2);
            Intrinsics.checkNotNullParameter(pm2, "pm");
            Intent intent = new Intent("android.accessibilityservice.AccessibilityService");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Build.VERSION.SDK_INT >= 33 ? pm2.queryIntentServices(intent, PackageManager.ResolveInfoFlags.of(0L)) : pm2.queryIntentServices(intent, 0));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            List listEmptyList2 = (List) objM429constructorimpl;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it7 = listEmptyList2.iterator();
            while (it7.hasNext()) {
                ServiceInfo serviceInfo2 = ((ResolveInfo) it7.next()).serviceInfo;
                String str12 = serviceInfo2 != null ? serviceInfo2.packageName : null;
                if (str12 != null) {
                    arrayList3.add(str12);
                }
            }
            for (String str13 : CollectionsKt.toSet(arrayList3)) {
                if (!setZDWsfFRp.contains(str13) && !osx7Pl0E(pm2, str13)) {
                    LNd998w lNd998w2 = ivfTYNl(pm2, str13) ? LNd998w.PLAY : LNd998w.NONPLAY;
                    arrayList2.add(new AAnYcst(str13, "", N1vNRFSd.FOUND, lNd998w2, false, RFQ3AA8.AAF_1));
                    Objects.toString(lNd998w2);
                }
            }
        }
        return arrayList2;
    }

    public static ArrayList eLbhX59K(List list) {
        String strAXYSYCVY;
        Object obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{p497q7.SFMiYa.COLON}, false, 2, 2, (Object) null);
            if (listSplit$default.size() == 2) {
                Object obj2 = listSplit$default.get(0);
                strAXYSYCVY = ItX6BnZf.aXYSYCVY((String) listSplit$default.get(1));
                obj = obj2;
            } else {
                strAXYSYCVY = "";
                obj = str;
            }
            arrayList.add(TuplesKt.to(obj, strAXYSYCVY));
        }
        return arrayList;
    }

    public static final String eszJ2B0a(String componentFlat) {
        Intrinsics.checkNotNullParameter(componentFlat, "componentFlat");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) componentFlat, '/', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return componentFlat;
        }
        String strSubstring = componentFlat.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean ivfTYNl(PackageManager packageManager, String str) {
        Object objM429constructorimpl;
        String str2;
        Object objM429constructorimpl2;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(packageManager.getInstallSourceInfo(str).getInstallingPackageName());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            str2 = (String) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
        } else {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(packageManager.getInstallerPackageName(str));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            str2 = (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        return Intrinsics.areEqual(str2, SFConstants.COM_ANDROID_VENDING);
    }

    public static boolean osx7Pl0E(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return (applicationInfo.flags & 1) != 0;
        } catch (Exception unused) {
        }
    }

    public static Set zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (TextUtils.isEmpty(string)) {
            return SetsKt.emptySet();
        }
        Intrinsics.checkNotNull(string);
        return SequencesKt.toSet(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(StringsKt.split$default((CharSequence) string, new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null)), new Function1() { // from class: C5.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.eszJ2B0a((String) obj);
            }
        }), new Function1() { // from class: C5.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(JQAVH.dUI84((String) obj));
            }
        }));
    }

    public static final boolean dUI84(String str) {
        Intrinsics.checkNotNullParameter(str, npHpAFFKC.YNARnGJzKI);
        return !StringsKt.isBlank(str);
    }
}
