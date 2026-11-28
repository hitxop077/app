package p104db;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static final LinkedHashSet zDWsfFRp = new LinkedHashSet();
    public final ScanConfiguration.AccessibilityThreatRules aXYSYCVY;
    public final Jg4Z0Io9 eLbhX59K;
    public final Context eszJ2B0a;

    public AAnYcst(Context context, ScanConfiguration.AccessibilityThreatRules rules, Jg4Z0Io9 isExcludedSystemApp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(isExcludedSystemApp, "isExcludedSystemApp");
        this.eszJ2B0a = context;
        this.aXYSYCVY = rules;
        this.eLbhX59K = isExcludedSystemApp;
    }

    public static final void zDWsfFRp(AAnYcst aAnYcst, ArrayList arrayList, String str, String str2, String str3) {
        ScanConfiguration.ScoreEntry scoreEntry = aAnYcst.aXYSYCVY.getCapabilityScores().get(str2);
        if (scoreEntry != null) {
            arrayList.add(new RFQ3AA8(scoreEntry.getScore(), str, scoreEntry.getIssueCode(), str3, true));
        }
    }

    public final ArrayList aXYSYCVY(String str, AccessibilityServiceInfo accessibilityServiceInfo) {
        ArrayList arrayList = new ArrayList();
        String baseEnabledServiceIssueCode = this.aXYSYCVY.getBaseEnabledServiceIssueCode();
        arrayList.add(new RFQ3AA8(this.aXYSYCVY.getBaseEnabledServiceScore(), str, baseEnabledServiceIssueCode, "enabled accessibility service: " + accessibilityServiceInfo.getId(), true));
        int capabilities = accessibilityServiceInfo.getCapabilities();
        QChIE25g qChIE25g = new QChIE25g(this, arrayList, str);
        if ((capabilities & 32) != 0) {
            qChIE25g.invoke("canPerformGestures", "synthetic input capability");
        }
        if ((capabilities & 1) != 0) {
            qChIE25g.invoke("canRetrieveWindowContent", "window content retrieval");
        }
        if ((capabilities & 8) != 0) {
            qChIE25g.invoke("canRequestFilterKeyEvents", "key event filtering");
        }
        if ((capabilities & 128) != 0) {
            qChIE25g.invoke("canTakeScreenshot", "a11y screenshot capability");
        }
        if ((capabilities & 16) != 0) {
            qChIE25g.invoke("canControlMagnification", "magnification control");
        }
        SFMiYa sFMiYa = new SFMiYa(this, arrayList, str);
        String[] strArr = accessibilityServiceInfo.packageNames;
        if (strArr == null || strArr.length == 0) {
            sFMiYa.invoke("monitorsAllPackages", "packageNames filter is null/empty — monitors all apps");
        }
        int i10 = accessibilityServiceInfo.eventTypes;
        RkdvoZ rkdvoZ = new RkdvoZ(this, arrayList, str);
        if ((i10 & 16) != 0) {
            rkdvoZ.invoke("listensTextChanges", "subscribes to TYPE_VIEW_TEXT_CHANGED");
        }
        if (i10 == -1 || i10 == -1) {
            rkdvoZ.invoke("listensAllEventTypes", "subscribes to TYPES_ALL_MASK");
        }
        int i11 = accessibilityServiceInfo.flags;
        H8UuVVi h8UuVVi = new H8UuVVi(this, arrayList, str);
        if ((i11 & 16) != 0) {
            h8UuVVi.invoke("reportsViewIds", "requests view resource IDs");
        }
        ivfTYNl(str, accessibilityServiceInfo, arrayList);
        return arrayList;
    }

    public final List eLbhX59K(LinkedHashSet linkedHashSet) {
        Object objM429constructorimpl;
        Set<String> setIntersect;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Settings.Secure.getString(this.eszJ2B0a.getContentResolver(), "enabled_accessibility_services"));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str = (String) objM429constructorimpl;
        if (str == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
            String strFlattenToString = componentNameUnflattenFromString != null ? componentNameUnflattenFromString.flattenToString() : null;
            if (strFlattenToString != null) {
                str2 = strFlattenToString;
            }
            arrayList.add(str2);
        }
        Set set = CollectionsKt.toSet(arrayList);
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{':', ';'}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = listSplit$default.iterator();
        while (it3.hasNext()) {
            String string = StringsKt.trim((CharSequence) it3.next()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                arrayList2.add(string);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            String str3 = (String) obj;
            ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(str3);
            String strFlattenToString2 = componentNameUnflattenFromString2 != null ? componentNameUnflattenFromString2.flattenToString() : null;
            if (strFlattenToString2 != null) {
                str3 = strFlattenToString2;
            }
            arrayList3.add(str3);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i10 < size2) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            if (!set.contains((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        Set set2 = CollectionsKt.toSet(arrayList4);
        LinkedHashSet linkedHashSet2 = zDWsfFRp;
        synchronized (linkedHashSet2) {
            setIntersect = CollectionsKt.intersect(set2, linkedHashSet2);
            linkedHashSet2.clear();
            CollectionsKt.addAll(linkedHashSet2, set2);
            Unit unit = Unit.INSTANCE;
        }
        if (!set2.isEmpty()) {
            LogUtil logUtil = LogUtil.INSTANCE;
            set2.toString();
            Objects.toString(setIntersect);
            logUtil.getClass();
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setIntersect, 10));
        for (String str4 : setIntersect) {
            LogUtil.INSTANCE.getClass();
            String strSubstringBefore$default = StringsKt.substringBefore$default(str4, '/', (String) null, 2, (Object) null);
            String issueCode = this.aXYSYCVY.getSourceMismatch().getIssueCode();
            arrayList5.add(new RFQ3AA8(this.aXYSYCVY.getSourceMismatch().getScore(), strSubstringBefore$default, issueCode, "enabled in Settings.Secure but absent from AccessibilityManager: " + str4, true));
        }
        return arrayList5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[LOOP:1: B:44:0x00ba->B:45:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f A[LOOP:3: B:58:0x014d->B:59:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0198  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x014f, please report this as an issue */
    public final BgOcqi eszJ2B0a() {
        Object objM429constructorimpl;
        AccessibilityManager accessibilityManager;
        Object objM429constructorimpl2;
        Throwable thM432exceptionOrNullimpl;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        int size;
        int i10;
        int i11;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet2;
        int size2;
        int i12;
        LinkedHashMap linkedHashMap;
        int size3;
        String str;
        Object arrayList3;
        AccessibilityServiceInfo accessibilityServiceInfo;
        String str2;
        Jg4Z0Io9 jg4Z0Io9;
        String str3;
        ArrayList arrayListAXYSYCVY;
        ArrayList arrayList4;
        int size4;
        int i13;
        ResolveInfo resolveInfo;
        Pair pair;
        ServiceInfo serviceInfo;
        if (this.aXYSYCVY.getEnabled()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Object systemService = this.eszJ2B0a.getSystemService("accessibility");
                objM429constructorimpl = Result.m429constructorimpl(systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            accessibilityManager = (AccessibilityManager) objM429constructorimpl;
            if (accessibilityManager == null) {
                LogUtil.INSTANCE.getClass();
            }
            if (accessibilityManager == null) {
                return BgOcqi.eLbhX59K;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(accessibilityManager.getEnabledAccessibilityServiceList(-1));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
            if (thM432exceptionOrNullimpl != null) {
                LogUtil logUtil = LogUtil.INSTANCE;
                thM432exceptionOrNullimpl.toString();
                logUtil.getClass();
                objM429constructorimpl2 = CollectionsKt.emptyList();
            }
            List<AccessibilityServiceInfo> list = (List) objM429constructorimpl2;
            LogUtil logUtil2 = LogUtil.INSTANCE;
            list.size();
            logUtil2.getClass();
            Intrinsics.checkNotNull(list);
            arrayList = new ArrayList();
            for (AccessibilityServiceInfo accessibilityServiceInfo2 : list) {
                resolveInfo = accessibilityServiceInfo2.getResolveInfo();
                if (resolveInfo != null || (serviceInfo = resolveInfo.serviceInfo) == null) {
                    pair = null;
                } else {
                    Intrinsics.checkNotNull(serviceInfo);
                    pair = TuplesKt.to(accessibilityServiceInfo2, serviceInfo);
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            linkedHashSet = new LinkedHashSet();
            size = arrayList.size();
            i10 = 0;
            i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ServiceInfo serviceInfo2 = (ServiceInfo) ((Pair) obj).component2();
                linkedHashSet.add(new ComponentName(serviceInfo2.packageName, serviceInfo2.name).flattenToString());
            }
            arrayList2 = new ArrayList();
            linkedHashSet2 = new LinkedHashSet();
            size2 = arrayList.size();
            i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                Pair pair2 = (Pair) obj2;
                accessibilityServiceInfo = (AccessibilityServiceInfo) pair2.component1();
                str2 = ((ServiceInfo) pair2.component2()).packageName;
                if (Intrinsics.areEqual(str2, this.eszJ2B0a.getPackageName())) {
                    str3 = "own package";
                } else {
                    jg4Z0Io9 = this.eLbhX59K;
                    Intrinsics.checkNotNull(str2);
                    if (((Boolean) jg4Z0Io9.invoke(str2)).booleanValue()) {
                        str3 = "system app";
                    } else {
                        str3 = null;
                    }
                }
                if (str3 != null) {
                    LogUtil.INSTANCE.getClass();
                } else {
                    linkedHashSet2.add(str2);
                    Intrinsics.checkNotNull(str2);
                    Intrinsics.checkNotNull(accessibilityServiceInfo);
                    arrayListAXYSYCVY = aXYSYCVY(str2, accessibilityServiceInfo);
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListAXYSYCVY, 10));
                    size4 = arrayListAXYSYCVY.size();
                    i13 = 0;
                    while (i13 < size4) {
                        Object obj3 = arrayListAXYSYCVY.get(i13);
                        i13++;
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj3;
                        arrayList4.add(rfq3aa8.aXYSYCVY + XbU7b.ANY_NON_NULL_MARKER + rfq3aa8.eLbhX59K);
                    }
                    arrayList4.toString();
                    logUtil3.getClass();
                    CollectionsKt.addAll(arrayList2, arrayListAXYSYCVY);
                }
            }
            CollectionsKt.addAll(arrayList2, eLbhX59K(linkedHashSet));
            LogUtil logUtil4 = LogUtil.INSTANCE;
            linkedHashSet2.toString();
            logUtil4.getClass();
            linkedHashMap = new LinkedHashMap();
            size3 = arrayList2.size();
            while (i10 < size3) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                str = ((RFQ3AA8) obj4).eszJ2B0a;
                arrayList3 = linkedHashMap.get(str);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(str, arrayList3);
                }
                ((List) arrayList3).add(obj4);
            }
            return new BgOcqi(linkedHashMap, linkedHashSet2);
        }
        LogUtil.INSTANCE.getClass();
        accessibilityManager = null;
        if (accessibilityManager == null) {
            return BgOcqi.eLbhX59K;
        }
        Result.Companion companion5 = Result.INSTANCE;
        objM429constructorimpl2 = Result.m429constructorimpl(accessibilityManager.getEnabledAccessibilityServiceList(-1));
        thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil logUtil5 = LogUtil.INSTANCE;
            thM432exceptionOrNullimpl.toString();
            logUtil5.getClass();
            objM429constructorimpl2 = CollectionsKt.emptyList();
        }
        List<AccessibilityServiceInfo> list2 = (List) objM429constructorimpl2;
        LogUtil logUtil6 = LogUtil.INSTANCE;
        list2.size();
        logUtil6.getClass();
        Intrinsics.checkNotNull(list2);
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            resolveInfo = accessibilityServiceInfo2.getResolveInfo();
            if (resolveInfo != null) {
                pair = null;
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        linkedHashSet = new LinkedHashSet();
        size = arrayList.size();
        i10 = 0;
        i11 = 0;
        while (i11 < size) {
            Object obj5 = arrayList.get(i11);
            i11++;
            ServiceInfo serviceInfo3 = (ServiceInfo) ((Pair) obj5).component2();
            linkedHashSet.add(new ComponentName(serviceInfo3.packageName, serviceInfo3.name).flattenToString());
        }
        arrayList2 = new ArrayList();
        linkedHashSet2 = new LinkedHashSet();
        size2 = arrayList.size();
        i12 = 0;
        while (i12 < size2) {
            Object obj6 = arrayList.get(i12);
            i12++;
            Pair pair3 = (Pair) obj6;
            accessibilityServiceInfo = (AccessibilityServiceInfo) pair3.component1();
            str2 = ((ServiceInfo) pair3.component2()).packageName;
            if (Intrinsics.areEqual(str2, this.eszJ2B0a.getPackageName())) {
                str3 = "own package";
            } else {
                jg4Z0Io9 = this.eLbhX59K;
                Intrinsics.checkNotNull(str2);
                if (((Boolean) jg4Z0Io9.invoke(str2)).booleanValue()) {
                    str3 = "system app";
                } else {
                    str3 = null;
                }
            }
            if (str3 != null) {
                LogUtil.INSTANCE.getClass();
            } else {
                linkedHashSet2.add(str2);
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(accessibilityServiceInfo);
                arrayListAXYSYCVY = aXYSYCVY(str2, accessibilityServiceInfo);
                LogUtil logUtil7 = LogUtil.INSTANCE;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListAXYSYCVY, 10));
                size4 = arrayListAXYSYCVY.size();
                i13 = 0;
                while (i13 < size4) {
                    Object obj7 = arrayListAXYSYCVY.get(i13);
                    i13++;
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) obj7;
                    arrayList4.add(rfq3aa9.aXYSYCVY + XbU7b.ANY_NON_NULL_MARKER + rfq3aa9.eLbhX59K);
                }
                arrayList4.toString();
                logUtil7.getClass();
                CollectionsKt.addAll(arrayList2, arrayListAXYSYCVY);
            }
        }
        CollectionsKt.addAll(arrayList2, eLbhX59K(linkedHashSet));
        LogUtil logUtil8 = LogUtil.INSTANCE;
        linkedHashSet2.toString();
        logUtil8.getClass();
        linkedHashMap = new LinkedHashMap();
        size3 = arrayList2.size();
        while (i10 < size3) {
            Object obj8 = arrayList2.get(i10);
            i10++;
            str = ((RFQ3AA8) obj8).eszJ2B0a;
            arrayList3 = linkedHashMap.get(str);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str, arrayList3);
            }
            ((List) arrayList3).add(obj8);
        }
        return new BgOcqi(linkedHashMap, linkedHashSet2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public final void ivfTYNl(String str, AccessibilityServiceInfo accessibilityServiceInfo, ArrayList arrayList) {
        Object objM429constructorimpl;
        String string;
        CharSequence charSequenceLoadLabel;
        try {
            Result.Companion companion = Result.INSTANCE;
            ResolveInfo resolveInfo = accessibilityServiceInfo.getResolveInfo();
            objM429constructorimpl = Result.m429constructorimpl((resolveInfo == null || (charSequenceLoadLabel = resolveInfo.loadLabel(this.eszJ2B0a.getPackageManager())) == null) ? null : charSequenceLoadLabel.toString());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str2 = (String) objM429constructorimpl;
        if (str2 != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = str2.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                string = StringsKt.trim((CharSequence) lowerCase).toString();
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            List<String> labels = this.aXYSYCVY.getImpersonation().getLabels();
            if ((labels instanceof Collection) && labels.isEmpty()) {
                return;
            }
            for (String str3 : labels) {
                if (Intrinsics.areEqual(string, str3) || StringsKt.contains$default((CharSequence) string, (CharSequence) str3, false, 2, (Object) null)) {
                    String issueCode = this.aXYSYCVY.getImpersonation().getIssueCode();
                    arrayList.add(new RFQ3AA8(this.aXYSYCVY.getImpersonation().getScore(), str, issueCode, "impersonation label: \"" + string + "\"", true));
                    return;
                }
            }
        }
    }
}
