package p104db;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppStatus;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;
import p497q7.SFMiYa;
import tf9n8a5.A1EmNsWL;
import tf9n8a5.F2eIDhA8;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi {
    public final ScanConfiguration aXYSYCVY;
    public final ArrayList eLbhX59K;
    public final Context eszJ2B0a;

    public JmXmcSi(Context context, ScanConfiguration config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.eszJ2B0a = context;
        this.aXYSYCVY = config;
        this.eLbhX59K = new ArrayList();
    }

    public static final AppScanResult eszJ2B0a(JmXmcSi jmXmcSi, AppScanResult appScanResult, PackageManager packageManager) {
        Object objM429constructorimpl;
        ApplicationInfo applicationInfo;
        Object objM429constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(packageManager.getPackageInfo(appScanResult.getPackageName(), 0));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        PackageInfo packageInfo = (PackageInfo) objM429constructorimpl;
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return appScanResult;
        }
        O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
        String strZDWsfFRp = O4Wup9pT.zDWsfFRp(jmXmcSi.eszJ2B0a, appScanResult.getPackageName(), applicationInfo, Long.valueOf(packageInfo.lastUpdateTime));
        if (strZDWsfFRp == null) {
            strZDWsfFRp = appScanResult.getPackageName();
        }
        String str = strZDWsfFRp;
        try {
            objM429constructorimpl2 = Result.m429constructorimpl(applicationInfo.loadIcon(packageManager));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        return AppScanResult.copy$default(appScanResult, str, null, (Drawable) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2), 0, null, null, null, false, 250, null);
    }

    public static boolean osx7Pl0E(PackageManager packageManager, String str) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        boolean z10 = !listQueryIntentActivities.isEmpty();
        LogUtil logUtil = LogUtil.INSTANCE;
        listQueryIntentActivities.size();
        logUtil.getClass();
        return z10;
    }

    public final AppScanResult aXYSYCVY(F2eIDhA8 f2eIDhA8, YcaGN ycaGN, XR9Xco xR9Xco) {
        String str = f2eIDhA8.eszJ2B0a;
        boolean zOsx7Pl0E = osx7Pl0E(ycaGN.zDWsfFRp, str);
        if (this.aXYSYCVY.getScanRules().getSkipAppsWithLauncher() && zOsx7Pl0E) {
            if (!this.aXYSYCVY.getAccessibilityThreatRules().getEnabled() || !this.aXYSYCVY.getAccessibilityThreatRules().getIgnoreScanSkips() || !ycaGN.aXYSYCVY.aXYSYCVY.contains(str)) {
                LogUtil.INSTANCE.getClass();
                xR9Xco.eLbhX59K++;
                return null;
            }
            LogUtil.INSTANCE.getClass();
        }
        LogUtil.INSTANCE.getClass();
        xR9Xco.zDWsfFRp++;
        CWlPQz9u cWlPQz9u = ycaGN.eLbhX59K;
        PackageInfo packageInfo = f2eIDhA8.aXYSYCVY;
        List listEmptyList = (List) ycaGN.aXYSYCVY.eszJ2B0a.get(str);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        AppScanResult appScanResultAXYSYCVY = cWlPQz9u.aXYSYCVY(f2eIDhA8, packageInfo, zOsx7Pl0E, listEmptyList);
        if (appScanResultAXYSYCVY.getRiskScore() <= 0 || appScanResultAXYSYCVY.getStatus() == AppStatus.SAFE) {
            return null;
        }
        return appScanResultAXYSYCVY;
    }

    public final AppScanResult dUI84(F2eIDhA8 f2eIDhA8, YcaGN ycaGN, XR9Xco xR9Xco) {
        String str = f2eIDhA8.eszJ2B0a;
        if (this.aXYSYCVY.getBlockedPackages().contains(str)) {
            LogUtil.INSTANCE.getClass();
            return AppScanResult.copy$default(NUIvmoc.eszJ2B0a(f2eIDhA8, this.aXYSYCVY.getRiskThresholds().getHighRisk(), AppStatus.BLOCKED, CollectionsKt.listOf("PKG_001")), null, null, null, 0, null, null, null, !osx7Pl0E(ycaGN.zDWsfFRp, str), 127, null);
        }
        if (this.aXYSYCVY.getWhitelistedPackages().contains(str)) {
            LogUtil.INSTANCE.getClass();
            xR9Xco.eszJ2B0a++;
            return null;
        }
        if (this.aXYSYCVY.getScanRules().getSkipSystemApps()) {
            ApplicationInfo applicationInfo = f2eIDhA8.aXYSYCVY.applicationInfo;
            if (((applicationInfo != null ? applicationInfo.flags : 0) & 1) != 0) {
                xR9Xco.aXYSYCVY++;
                return null;
            }
        }
        return aXYSYCVY(f2eIDhA8, ycaGN, xR9Xco);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(String str, ContinuationImpl continuationImpl) {
        AfGFIA afGFIA;
        String str2;
        PackageManager packageManager;
        JmXmcSi jmXmcSi;
        if (continuationImpl instanceof AfGFIA) {
            afGFIA = (AfGFIA) continuationImpl;
            int i10 = afGFIA.qrcgs;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                afGFIA.qrcgs = i10 - Integer.MIN_VALUE;
            } else {
                afGFIA = new AfGFIA(this, continuationImpl);
            }
        } else {
            afGFIA = new AfGFIA(this, continuationImpl);
        }
        Object obj = afGFIA.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = afGFIA.qrcgs;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PackageManager packageManager2 = this.eszJ2B0a.getPackageManager();
            O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
            Context context = this.eszJ2B0a;
            afGFIA.ihueSqAL = this;
            afGFIA.zhrt = str;
            afGFIA.yDLVZ = packageManager2;
            afGFIA.qrcgs = 1;
            Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new A1EmNsWL(context, null), afGFIA);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            packageManager = packageManager2;
            obj = objDUI84;
            jmXmcSi = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PackageManager packageManager3 = afGFIA.yDLVZ;
            String str3 = afGFIA.zhrt;
            jmXmcSi = afGFIA.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            packageManager = packageManager3;
            str2 = str3;
        }
        List list = (List) obj;
        LogUtil logUtil = LogUtil.INSTANCE;
        list.size();
        logUtil.getClass();
        Intrinsics.checkNotNull(packageManager);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(packageManager);
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(jmXmcSi.eszJ2B0a, jmXmcSi.aXYSYCVY.getMdmTrustRules(), jmXmcSi.aXYSYCVY.getWhitelistedSignatures(), vI3TfJlk);
        Objects.toString(o5z56vt6.osx7Pl0E);
        BgOcqi bgOcqiEszJ2B0a = new AAnYcst(jmXmcSi.eszJ2B0a, jmXmcSi.aXYSYCVY.getAccessibilityThreatRules(), new Jg4Z0Io9(jmXmcSi, packageManager)).eszJ2B0a();
        Set set = bgOcqiEszJ2B0a.aXYSYCVY;
        Set setKeySet = bgOcqiEszJ2B0a.eszJ2B0a.keySet();
        Objects.toString(set);
        Objects.toString(setKeySet);
        ScanConfiguration scanConfiguration = jmXmcSi.aXYSYCVY;
        return new YcaGN(list, bgOcqiEszJ2B0a, new CWlPQz9u(scanConfiguration, packageManager, str2, o5z56vt6, new UvR31Td(scanConfiguration.getAccessibilityThreatRules().getComboRules()), vI3TfJlk), packageManager);
    }

    public final void ivfTYNl(String str) {
        Object objM429constructorimpl;
        LogUtil logUtil = LogUtil.INSTANCE;
        this.aXYSYCVY.getVersion();
        this.aXYSYCVY.getRiskThresholds().getHighRisk();
        this.aXYSYCVY.getRiskThresholds().getMediumRisk();
        this.aXYSYCVY.getRiskThresholds().getLowRisk();
        this.aXYSYCVY.getScanRules().getSkipSystemApps();
        this.aXYSYCVY.getScanRules().getSkipAppsWithLauncher();
        this.aXYSYCVY.getScanRules().getCheckSystemSignature();
        this.aXYSYCVY.getScanRules().getUnknownSourceScore();
        this.aXYSYCVY.getDangerousPermissions().size();
        this.aXYSYCVY.getAccessibilityThreatRules().getComboRules().size();
        this.aXYSYCVY.getTrustedInstallers().size();
        this.aXYSYCVY.getWhitelistedPackages().size();
        this.aXYSYCVY.getBlockedPackages().size();
        this.aXYSYCVY.getMdmTrustRules().getEnabled();
        this.aXYSYCVY.getAccessibilityThreatRules().getEnabled();
        logUtil.getClass();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(this.eszJ2B0a.getPackageManager().checkPermission("android.permission.QUERY_ALL_PACKAGES", this.eszJ2B0a.getPackageName()) == 0));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        ((Boolean) objM429constructorimpl).booleanValue();
        LogUtil logUtil2 = LogUtil.INSTANCE;
        str.length();
        logUtil2.getClass();
    }

    public final void zDWsfFRp(XR9Xco xR9Xco, ArrayList arrayList) {
        LogUtil logUtil = LogUtil.INSTANCE;
        int i10 = xR9Xco.eszJ2B0a;
        logUtil.getClass();
        this.eLbhX59K.size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            AppScanResult appScanResult = (AppScanResult) obj;
            arrayList2.add(appScanResult.getPackageName() + SFMiYa.EQUAL_TO + appScanResult.getRiskScore() + "/" + appScanResult.getStatus());
        }
        arrayList2.toString();
    }
}
