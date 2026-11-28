package Uf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C0200MY3jR aXYSYCVY = new C0200MY3jR(null);
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: renamed from: Uf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0200MY3jR {
        public /* synthetic */ C0200MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0200MY3jR() {
        }
    }

    public MY3jR(RFQ3AA8 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.eszJ2B0a = provider;
    }

    public final String aXYSYCVY(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(this.eszJ2B0a.eLbhX59K(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        return (String) objM429constructorimpl;
    }

    public final boolean eLbhX59K(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        String strAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        this.eszJ2B0a.eszJ2B0a("FeatureAccess", "[featureName: " + featureName + ", customerId: " + strAXYSYCVY + "]");
        String strAXYSYCVY2 = aXYSYCVY(featureName);
        if (strAXYSYCVY2.length() != 0) {
            return eszJ2B0a(ivfTYNl(strAXYSYCVY2), strAXYSYCVY, featureName);
        }
        this.eszJ2B0a.eszJ2B0a("FeatureAccess", "No configuration found for feature: " + featureName);
        return false;
    }

    public final boolean eszJ2B0a(AAnYcst aAnYcst, String str, String str2) {
        boolean z10 = false;
        if (aAnYcst.eszJ2B0a().contains(str)) {
            this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is disabled - customer " + str + " is blacklisted");
            return false;
        }
        if (aAnYcst.eLbhX59K().contains(str)) {
            this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is enabled - customer " + str + " is whitelisted");
            return true;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.takeLast(str, 2));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        if (iIntValue == -1) {
            this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is disabled - customer " + str + " has invalid last 2 digits");
            return false;
        }
        if (aAnYcst.aXYSYCVY().isEmpty()) {
            this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is disabled - no valid configuration found");
            return false;
        }
        List listAXYSYCVY = aAnYcst.aXYSYCVY();
        if (!(listAXYSYCVY instanceof Collection) || !listAXYSYCVY.isEmpty()) {
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                if (((LNd998w) it2.next()).eszJ2B0a(iIntValue)) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is enabled - customer " + str + " (last 2 digits: " + iIntValue + ") is in percentage range");
            return z10;
        }
        this.eszJ2B0a.eszJ2B0a("FeatureAccess", "Feature " + str2 + " is disabled - customer " + str + " (last 2 digits: " + iIntValue + ") is not in percentage range");
        return z10;
    }

    public final AAnYcst ivfTYNl(String str) {
        Object objM429constructorimpl;
        if (str.length() == 0) {
            return new AAnYcst(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"::"}, false, 0, 6, (Object) null);
            objM429constructorimpl = Result.m429constructorimpl(new AAnYcst(listSplit$default.isEmpty() ? CollectionsKt.emptyList() : osx7Pl0E((String) listSplit$default.get(0)), listSplit$default.size() >= 2 ? zDWsfFRp((String) listSplit$default.get(1)) : CollectionsKt.emptyList(), listSplit$default.size() >= 3 ? zDWsfFRp((String) listSplit$default.get(2)) : CollectionsKt.emptyList()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        AAnYcst aAnYcst = new AAnYcst(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = aAnYcst;
        }
        return (AAnYcst) objM429constructorimpl;
    }

    public final List osx7Pl0E(String str) {
        Integer intOrNull;
        if (str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            String string = StringsKt.trim((CharSequence) it2.next()).toString();
            LNd998w lNd998w = null;
            if (string.length() != 0 && !Intrinsics.areEqual(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) string, new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() == 2 && (intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) listSplit$default2.get(0)).toString())) != null) {
                    int iIntValue = intOrNull.intValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString());
                    if (intOrNull2 != null) {
                        lNd998w = new LNd998w(iIntValue, intOrNull2.intValue());
                    }
                }
            }
            if (lNd998w != null) {
                arrayList.add(lNd998w);
            }
        }
        return arrayList;
    }

    public final List zDWsfFRp(String str) {
        if (str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
