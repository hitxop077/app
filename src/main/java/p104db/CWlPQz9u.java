package p104db;

import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppStatus;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;
import p497q7.SFMiYa;
import tf9n8a5.F2eIDhA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CWlPQz9u {
    public final PackageManager aXYSYCVY;
    public final String eLbhX59K;
    public final ScanConfiguration eszJ2B0a;
    public final UvR31Td ivfTYNl;
    public final VI3TfJlk osx7Pl0E;
    public final O5Z56VT6 zDWsfFRp;

    public CWlPQz9u(ScanConfiguration config, PackageManager pm2, String systemSignature, O5Z56VT6 mdmEvaluator, UvR31Td comboEngine, VI3TfJlk verifier) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pm2, "pm");
        Intrinsics.checkNotNullParameter(systemSignature, "systemSignature");
        Intrinsics.checkNotNullParameter(mdmEvaluator, "mdmEvaluator");
        Intrinsics.checkNotNullParameter(comboEngine, "comboEngine");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        this.eszJ2B0a = config;
        this.aXYSYCVY = pm2;
        this.eLbhX59K = systemSignature;
        this.zDWsfFRp = mdmEvaluator;
        this.ivfTYNl = comboEngine;
        this.osx7Pl0E = verifier;
    }

    public final AppScanResult aXYSYCVY(F2eIDhA8 pd2, PackageInfo packageInfo, boolean z10, List a11yFindings) {
        AppScanResult appScanResultIvfTYNl;
        Intrinsics.checkNotNullParameter(pd2, "pd");
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        Intrinsics.checkNotNullParameter(a11yFindings, "a11yFindings");
        String packageName = pd2.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        LogUtil.INSTANCE.getClass();
        AppScanResult appScanResultEszJ2B0a = eszJ2B0a(pd2);
        if (appScanResultEszJ2B0a == null) {
            LinkedHashSet linkedHashSetOsx7Pl0E = osx7Pl0E(packageName);
            Objects.toString(linkedHashSetOsx7Pl0E);
            appScanResultIvfTYNl = ivfTYNl(pd2, linkedHashSetOsx7Pl0E);
            if (appScanResultIvfTYNl == null) {
                appScanResultEszJ2B0a = eLbhX59K(pd2, packageInfo, z10, a11yFindings, linkedHashSetOsx7Pl0E);
                appScanResultIvfTYNl = appScanResultEszJ2B0a;
            }
        } else {
            appScanResultIvfTYNl = appScanResultEszJ2B0a;
        }
        return AppScanResult.copy$default(appScanResultIvfTYNl, null, null, null, 0, null, null, null, !z10, 127, null);
    }

    public final void dUI84(String str, PackageInfo packageInfo, ArrayList arrayList) {
        String[] strArr = packageInfo.requestedPermissions;
        if (strArr == null) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        Iterator it2 = ArrayIteratorKt.iterator(strArr);
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            ScanConfiguration.PermissionConfig permissionConfig = this.eszJ2B0a.getDangerousPermissions().get(str2);
            if (permissionConfig != null) {
                String issueCode = permissionConfig.getIssueCode();
                int score = permissionConfig.getScore();
                Intrinsics.checkNotNull(str2);
                String str3 = str;
                arrayList.add(new RFQ3AA8(score, str3, issueCode, str2, false));
                LogUtil logUtil = LogUtil.INSTANCE;
                permissionConfig.getIssueCode();
                permissionConfig.getScore();
                logUtil.getClass();
                str = str3;
            }
        }
    }

    public final AppScanResult eLbhX59K(F2eIDhA8 f2eIDhA8, PackageInfo packageInfo, boolean z10, List list, LinkedHashSet linkedHashSet) {
        AppStatus appStatus;
        RFQ3AA8 rfq3aa8;
        int i10 = 0;
        String pkg = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(pkg, "packageName");
        ArrayList arrayList = new ArrayList();
        String unknownSourceIssueCode = this.eszJ2B0a.getScanRules().getUnknownSourceIssueCode();
        int unknownSourceScore = this.eszJ2B0a.getScanRules().getUnknownSourceScore();
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashSet, "/", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "sideloaded";
        }
        arrayList.add(new RFQ3AA8(unknownSourceScore, pkg, unknownSourceIssueCode, strJoinToString$default, false));
        LogUtil logUtil = LogUtil.INSTANCE;
        this.eszJ2B0a.getScanRules().getUnknownSourceScore();
        this.eszJ2B0a.getScanRules().getUnknownSourceIssueCode();
        logUtil.getClass();
        dUI84(pkg, packageInfo, arrayList);
        AppScanResult appScanResultZDWsfFRp = zDWsfFRp(f2eIDhA8, arrayList);
        if (appScanResultZDWsfFRp != null) {
            return appScanResultZDWsfFRp;
        }
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                RFQ3AA8 rfq3aa9 = (RFQ3AA8) it2.next();
                arrayList2.add(rfq3aa9.aXYSYCVY + XbU7b.ANY_NON_NULL_MARKER + rfq3aa9.eLbhX59K);
            }
            arrayList2.toString();
        }
        CollectionsKt.addAll(arrayList, list);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList3.add(((RFQ3AA8) obj).aXYSYCVY);
        }
        Set codes = CollectionsKt.toMutableSet(arrayList3);
        if (!list.isEmpty()) {
            codes.add("A11Y_ENABLED");
        }
        if (!z10) {
            codes.add("NO_LAUNCHER");
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        Objects.toString(codes);
        logUtil2.getClass();
        UvR31Td uvR31Td = this.ivfTYNl;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(codes, "codes");
        List<ScanConfiguration.ComboRule> list2 = uvR31Td.eszJ2B0a;
        ArrayList arrayList4 = new ArrayList();
        for (ScanConfiguration.ComboRule comboRule : list2) {
            if (comboRule.getRequires().isEmpty()) {
                rfq3aa8 = null;
            } else {
                List<String> requires = comboRule.getRequires();
                if (!(requires instanceof Collection) || !requires.isEmpty()) {
                    Iterator<T> it3 = requires.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            List listSplit$default = StringsKt.split$default((CharSequence) it3.next(), new char[]{'|'}, false, 0, 6, (Object) null);
                            if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                                Iterator it4 = listSplit$default.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        if (codes.contains(StringsKt.trim((CharSequence) it4.next()).toString())) {
                                        }
                                    }
                                }
                            }
                            rfq3aa8 = null;
                        }
                    }
                }
                rfq3aa8 = new RFQ3AA8(comboRule.getBonus(), pkg, comboRule.getId(), comboRule.getLabel(), true);
            }
            if (rfq3aa8 != null) {
                arrayList4.add(rfq3aa8);
            }
        }
        if (!arrayList4.isEmpty()) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            int size2 = arrayList4.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList4.get(i12);
                i12++;
                RFQ3AA8 rfq3aa10 = (RFQ3AA8) obj2;
                arrayList5.add(rfq3aa10.aXYSYCVY + XbU7b.ANY_NON_NULL_MARKER + rfq3aa10.eLbhX59K);
            }
            arrayList5.toString();
            logUtil3.getClass();
        }
        CollectionsKt.addAll(arrayList, arrayList4);
        int size3 = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList.get(i13);
            i13++;
            i14 += ((RFQ3AA8) obj3).eLbhX59K;
        }
        if (i14 >= this.eszJ2B0a.getRiskThresholds().getHighRisk()) {
            appStatus = AppStatus.HIGH_RISK;
        } else if (i14 >= this.eszJ2B0a.getRiskThresholds().getMediumRisk()) {
            appStatus = AppStatus.MEDIUM_RISK;
        } else {
            appStatus = i14 >= this.eszJ2B0a.getRiskThresholds().getLowRisk() ? AppStatus.LOW_RISK : AppStatus.SAFE;
        }
        LogUtil logUtil4 = LogUtil.INSTANCE;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size4 = arrayList.size();
        int i15 = 0;
        while (i15 < size4) {
            Object obj4 = arrayList.get(i15);
            i15++;
            arrayList6.add(((RFQ3AA8) obj4).aXYSYCVY);
        }
        Objects.toString(appStatus);
        arrayList6.toString();
        logUtil4.getClass();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size5 = arrayList.size();
        while (i10 < size5) {
            Object obj5 = arrayList.get(i10);
            i10++;
            RFQ3AA8 rfq3aa11 = (RFQ3AA8) obj5;
            arrayList7.add(Intrinsics.areEqual(rfq3aa11.aXYSYCVY, this.eszJ2B0a.getScanRules().getUnknownSourceIssueCode()) ? rfq3aa11.aXYSYCVY + SFMiYa.COLON + rfq3aa11.zDWsfFRp : rfq3aa11.aXYSYCVY);
        }
        return NUIvmoc.eszJ2B0a(f2eIDhA8, i14, appStatus, arrayList7);
    }

    public final AppScanResult eszJ2B0a(F2eIDhA8 f2eIDhA8) {
        String str = f2eIDhA8.eLbhX59K;
        String packageName = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (this.eLbhX59K.length() > 0 && this.osx7Pl0E.eszJ2B0a(packageName, SetsKt.setOf(this.eLbhX59K))) {
            LogUtil.INSTANCE.getClass();
            return NUIvmoc.eszJ2B0a(f2eIDhA8, 0, AppStatus.SAFE, CollectionsKt.listOf("SIG_001"));
        }
        if (this.eszJ2B0a.getWhitelistedSignatures().contains(str)) {
            LogUtil.INSTANCE.getClass();
            return NUIvmoc.eszJ2B0a(f2eIDhA8, 0, AppStatus.SAFE, CollectionsKt.listOf("SIG_002"));
        }
        if (!this.eszJ2B0a.getBlockedSignatures().contains(str)) {
            return null;
        }
        LogUtil.INSTANCE.getClass();
        return NUIvmoc.eszJ2B0a(f2eIDhA8, this.eszJ2B0a.getRiskThresholds().getHighRisk(), AppStatus.BLOCKED, CollectionsKt.listOf("SIG_003"));
    }

    public final AppScanResult ivfTYNl(F2eIDhA8 f2eIDhA8, LinkedHashSet linkedHashSet) {
        String packageName = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (!linkedHashSet.isEmpty()) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                if (this.eszJ2B0a.getTrustedInstallers().contains((String) it2.next())) {
                    LogUtil.INSTANCE.getClass();
                    return NUIvmoc.eszJ2B0a(f2eIDhA8, 0, AppStatus.SAFE, CollectionsKt.listOf("SIG_004"));
                }
            }
        }
        if (!this.eszJ2B0a.getMdmTrustRules().getEnabled() || !this.eszJ2B0a.getMdmTrustRules().getTrustMdmInstalledApps() || linkedHashSet.isEmpty()) {
            return null;
        }
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            if (this.zDWsfFRp.osx7Pl0E.contains((String) it3.next())) {
                LogUtil logUtil = LogUtil.INSTANCE;
                this.eszJ2B0a.getMdmTrustRules().getIssueCodes().getMdmInstalledApp();
                linkedHashSet.toString();
                logUtil.getClass();
                return NUIvmoc.eszJ2B0a(f2eIDhA8, 0, AppStatus.SAFE, CollectionsKt.listOf(this.eszJ2B0a.getMdmTrustRules().getIssueCodes().getMdmInstalledApp()));
            }
        }
        return null;
    }

    public final LinkedHashSet osx7Pl0E(String str) {
        Object objM429constructorimpl;
        Set ofNotNull;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 30) {
                InstallSourceInfo installSourceInfo = this.aXYSYCVY.getInstallSourceInfo(str);
                Intrinsics.checkNotNullExpressionValue(installSourceInfo, "getInstallSourceInfo(...)");
                LogUtil logUtil = LogUtil.INSTANCE;
                installSourceInfo.getInitiatingPackageName();
                installSourceInfo.getInstallingPackageName();
                installSourceInfo.getOriginatingPackageName();
                logUtil.getClass();
                ofNotNull = SetsKt.setOfNotNull((Object[]) new String[]{installSourceInfo.getInitiatingPackageName(), installSourceInfo.getInstallingPackageName(), installSourceInfo.getOriginatingPackageName()});
            } else {
                String installerPackageName = this.aXYSYCVY.getInstallerPackageName(str);
                LogUtil.INSTANCE.getClass();
                ofNotNull = SetsKt.setOfNotNull(installerPackageName);
            }
            objM429constructorimpl = Result.m429constructorimpl(ofNotNull);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            thM432exceptionOrNullimpl.toString();
            logUtil2.getClass();
            objM429constructorimpl = SetsKt.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : (Iterable) objM429constructorimpl) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !Intrinsics.areEqual(str2, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public final AppScanResult zDWsfFRp(F2eIDhA8 f2eIDhA8, ArrayList arrayList) {
        String deviceOwner;
        ScanConfiguration.MdmTrustRules mdmTrustRules = this.eszJ2B0a.getMdmTrustRules();
        if (!mdmTrustRules.getEnabled()) {
            return null;
        }
        String packageName = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        LNd998w tier = this.zDWsfFRp.aXYSYCVY(packageName);
        if (tier == LNd998w.UNVERIFIED_ACTIVE_ADMIN) {
            arrayList.add(new RFQ3AA8(mdmTrustRules.getUnverifiedActiveAdminScore(), packageName, mdmTrustRules.getIssueCodes().getUnverifiedActiveAdmin(), "active device admin, cert not allowlisted", false));
            LogUtil logUtil = LogUtil.INSTANCE;
            mdmTrustRules.getUnverifiedActiveAdminScore();
            mdmTrustRules.getIssueCodes().getUnverifiedActiveAdmin();
            logUtil.getClass();
        }
        Intrinsics.checkNotNullParameter(tier, "<this>");
        if (tier != LNd998w.DEVICE_OWNER && tier != LNd998w.PROFILE_OWNER && tier != LNd998w.SIGNED_ACTIVE_ADMIN) {
            return null;
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            int i11 = ((RFQ3AA8) obj).eLbhX59K;
        }
        Objects.toString(tier);
        logUtil2.getClass();
        AppStatus appStatus = AppStatus.SAFE;
        O5Z56VT6 o5z56vt6 = this.zDWsfFRp;
        Intrinsics.checkNotNullParameter(tier, "tier");
        int iOrdinal = tier.ordinal();
        if (iOrdinal != 0) {
            deviceOwner = iOrdinal != 1 ? o5z56vt6.eszJ2B0a.getIssueCodes().getSignedActiveAdmin() : o5z56vt6.eszJ2B0a.getIssueCodes().getProfileOwner();
        } else {
            deviceOwner = o5z56vt6.eszJ2B0a.getIssueCodes().getDeviceOwner();
        }
        return NUIvmoc.eszJ2B0a(f2eIDhA8, 0, appStatus, CollectionsKt.listOf(deviceOwner));
    }
}
