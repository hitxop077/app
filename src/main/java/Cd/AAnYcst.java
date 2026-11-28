package Cd;

import Dd.XbU7b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Ed.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: renamed from: Cd.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0017AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.CONTAINS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.EXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        CONTAINS,
        EXACT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public AAnYcst(Ed.RFQ3AA8 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.eszJ2B0a = provider;
    }

    public final Dd.LNd998w aXYSYCVY(Dd.MY3jR mY3jR) {
        String strAXYSYCVY = mY3jR.aXYSYCVY();
        if (StringsKt.isBlank(strAXYSYCVY)) {
            this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 1 (Page): Skipping check - page name is blank");
        } else {
            String lowerCase = strAXYSYCVY.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String string = StringsKt.trim((CharSequence) lowerCase).toString();
            String strAXYSYCVY2 = Ed.MY3jR.eszJ2B0a.aXYSYCVY(mY3jR.ivfTYNl(), this.eszJ2B0a);
            this.eszJ2B0a.eszJ2B0a("[AppReset] GTM Config - Blacklisted Pages (raw): \"" + strAXYSYCVY2 + "\"");
            List listIvfTYNl = ivfTYNl("blacklistedPages", strAXYSYCVY2, "pages");
            this.eszJ2B0a.eszJ2B0a("[AppReset] GTM Config - Blacklisted Pages (parsed): " + listIvfTYNl);
            this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 1 (Page): Checking page \"" + strAXYSYCVY + "\" against blacklist " + listIvfTYNl);
            String strZDWsfFRp = zDWsfFRp(string, listIvfTYNl, MY3jR.CONTAINS, Ac.RFQ3AA8.GTM_KEY_PAGE);
            if (strZDWsfFRp != null) {
                String str = "Current Page is blacklisted: " + strAXYSYCVY + " matches " + strZDWsfFRp;
                this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 1 (Page): Page MATCHED - " + str);
                return new Dd.LNd998w(true, str);
            }
            this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 1 (Page): Page NOT matched - \"" + strAXYSYCVY + "\" passed check");
        }
        return eszJ2B0a(mY3jR);
    }

    public final XbU7b eLbhX59K(Dd.MY3jR mY3jR) {
        long jELbhX59K = Ed.MY3jR.eszJ2B0a.eLbhX59K(mY3jR.ivfTYNl(), this.eszJ2B0a);
        this.eszJ2B0a.eszJ2B0a("[AppReset] GTM Config - Time Window: " + jELbhX59K + "ms");
        if (jELbhX59K > 0) {
            long jELbhX59K2 = mY3jR.eLbhX59K() - mY3jR.zDWsfFRp();
            boolean z10 = jELbhX59K2 > jELbhX59K;
            this.eszJ2B0a.eszJ2B0a("[AppReset] Time Window Check: elapsedTime=" + jELbhX59K2 + "ms, windowTime=" + jELbhX59K + "ms, exceeded=" + z10);
            return new XbU7b(z10, jELbhX59K2, jELbhX59K, null);
        }
        long jELbhX59K3 = mY3jR.eLbhX59K() - mY3jR.zDWsfFRp();
        String str = "Invalid value set for appresetTime: " + jELbhX59K;
        this.eszJ2B0a.eszJ2B0a("[AppReset] Time Window Check: windowTime=" + jELbhX59K + " (invalid), elapsedTime=" + jELbhX59K3 + "ms");
        return new XbU7b(false, jELbhX59K3, jELbhX59K, str);
    }

    public final Dd.LNd998w eszJ2B0a(Dd.MY3jR mY3jR) {
        String strEszJ2B0a = mY3jR.eszJ2B0a();
        if (StringsKt.isBlank(strEszJ2B0a)) {
            this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 2 (AID): Skipping check - AID is empty");
            return new Dd.LNd998w(false, null);
        }
        String strEszJ2B0a2 = Ed.MY3jR.eszJ2B0a.eszJ2B0a(mY3jR.ivfTYNl(), this.eszJ2B0a);
        this.eszJ2B0a.eszJ2B0a("[AppReset] GTM Config - Blacklisted AIDs (raw): \"" + strEszJ2B0a2 + "\"");
        List listIvfTYNl = ivfTYNl("blacklistedAids", strEszJ2B0a2, "AIDs");
        this.eszJ2B0a.eszJ2B0a("[AppReset] GTM Config - Blacklisted AIDs (parsed): " + listIvfTYNl);
        String lowerCase = strEszJ2B0a.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = StringsKt.trim((CharSequence) lowerCase).toString();
        this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 2 (AID): Checking AID \"" + strEszJ2B0a + "\" against blacklist " + listIvfTYNl);
        String strZDWsfFRp = zDWsfFRp(string, listIvfTYNl, MY3jR.EXACT, "AID");
        if (strZDWsfFRp == null) {
            this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 2 (AID): AID NOT matched - \"" + strEszJ2B0a + "\" passed check");
            return new Dd.LNd998w(false, null);
        }
        String str = "AID is blacklisted: " + strEszJ2B0a + " matches " + strZDWsfFRp;
        this.eszJ2B0a.eszJ2B0a("[AppReset] Blacklist Check Level 2 (AID): AID MATCHED - " + str);
        return new Dd.LNd998w(true, str);
    }

    public final List ivfTYNl(String str, String str2, String str3) {
        if (str2.length() <= 0) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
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

    public final String zDWsfFRp(String str, List list, MY3jR mY3jR, String str2) {
        boolean zContains$default;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            String lowerCase = str3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String string = StringsKt.trim((CharSequence) lowerCase).toString();
            int i10 = C0017AAnYcst.eszJ2B0a[mY3jR.ordinal()];
            if (i10 == 1) {
                zContains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) string, false, 2, (Object) null);
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zContains$default = Intrinsics.areEqual(str, string);
            }
            if (zContains$default) {
                return str3;
            }
        }
        return null;
    }

    public final Dd.AAnYcst osx7Pl0E(Dd.MY3jR context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Dd.AAnYcst aAnYcstEszJ2B0a = Ed.AAnYcst.eszJ2B0a.eszJ2B0a(context.ivfTYNl());
        if (aAnYcstEszJ2B0a != null) {
            this.eszJ2B0a.eszJ2B0a("[AppReset] Early exit: " + aAnYcstEszJ2B0a.eszJ2B0a());
            return aAnYcstEszJ2B0a;
        }
        if (context.zDWsfFRp() <= 0) {
            this.eszJ2B0a.eszJ2B0a("[AppReset] Early exit: Last background time not found");
            return Dd.AAnYcst.eLbhX59K.aXYSYCVY("Last background time not found");
        }
        Dd.LNd998w lNd998wAXYSYCVY = aXYSYCVY(context);
        if (lNd998wAXYSYCVY.aXYSYCVY()) {
            String strEszJ2B0a = lNd998wAXYSYCVY.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = HKdYpEQOaC.NQtVZ;
            }
            this.eszJ2B0a.eszJ2B0a("[AppReset] Decision: SKIP - " + strEszJ2B0a);
            return Dd.AAnYcst.eLbhX59K.aXYSYCVY(strEszJ2B0a);
        }
        XbU7b xbU7bELbhX59K = eLbhX59K(context);
        if (!xbU7bELbhX59K.eLbhX59K()) {
            String strAXYSYCVY = xbU7bELbhX59K.aXYSYCVY();
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "Time window not exceeded";
            }
            this.eszJ2B0a.eszJ2B0a("[AppReset] Decision: SKIP - " + strAXYSYCVY);
            return Dd.AAnYcst.eLbhX59K.aXYSYCVY(strAXYSYCVY);
        }
        String str = "Time window exceeded: " + xbU7bELbhX59K.eszJ2B0a() + "ms > " + xbU7bELbhX59K.zDWsfFRp() + "ms";
        this.eszJ2B0a.eszJ2B0a("[AppReset] Decision: RESET - " + str);
        return Dd.AAnYcst.eLbhX59K.eszJ2B0a(str);
    }
}
