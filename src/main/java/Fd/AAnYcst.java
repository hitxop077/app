package Fd;

import Hd.LNd998w;
import Hd.RFQ3AA8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String aXYSYCVY(String str) {
        for (int i10 = 0; i10 < 2; i10++) {
            str = Gd.AAnYcst.eszJ2B0a.oZ7qYn(str);
        }
        return StringsKt.trim((CharSequence) str).toString();
    }

    public final LNd998w dUI84(String urlString, Set allowedHosts) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Hd.AAnYcst aAnYcstDUI84 = Gd.AAnYcst.eszJ2B0a.dUI84(eszJ2B0a(urlString));
        if (aAnYcstDUI84 instanceof Hd.AAnYcst.C0072AAnYcst) {
            Hd.AAnYcst.C0072AAnYcst c0072AAnYcst = (Hd.AAnYcst.C0072AAnYcst) aAnYcstDUI84;
            return LNd998w.ivfTYNl.eLbhX59K(c0072AAnYcst.aXYSYCVY(), c0072AAnYcst.eszJ2B0a());
        }
        if (!(aAnYcstDUI84 instanceof Hd.AAnYcst.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        Hd.MY3jR mY3jREszJ2B0a = ((Hd.AAnYcst.MY3jR) aAnYcstDUI84).eszJ2B0a();
        if (!Intrinsics.areEqual(mY3jREszJ2B0a.aXYSYCVY(), "https")) {
            return LNd998w.ivfTYNl.eLbhX59K(RFQ3AA8.NON_HTTPS_SCHEME, mY3jREszJ2B0a.eszJ2B0a());
        }
        Set setIvfTYNl = ivfTYNl(allowedHosts);
        if (setIvfTYNl.isEmpty()) {
            return LNd998w.ivfTYNl.eLbhX59K(RFQ3AA8.EMPTY_ALLOWLIST, mY3jREszJ2B0a.eszJ2B0a());
        }
        return setIvfTYNl.contains(mY3jREszJ2B0a.eszJ2B0a()) ? LNd998w.ivfTYNl.eszJ2B0a(mY3jREszJ2B0a.eszJ2B0a()) : LNd998w.ivfTYNl.eLbhX59K(RFQ3AA8.HOST_NOT_ALLOWED, mY3jREszJ2B0a.eszJ2B0a());
    }

    public final boolean eLbhX59K(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "//", false, 2, (Object) null);
    }

    public final String eszJ2B0a(String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        if (!StringsKt.startsWith$default(string, "//", false, 2, (Object) null)) {
            return string;
        }
        return "https:" + string;
    }

    public final Set ivfTYNl(Set allowedHosts) {
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = allowedHosts.iterator();
        while (it2.hasNext()) {
            String strELbhX59K = Gd.MY3jR.eszJ2B0a.eLbhX59K((String) it2.next());
            if (strELbhX59K != null) {
                arrayList.add(strELbhX59K);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Gd.MY3jR.eszJ2B0a.aXYSYCVY((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }

    public final LNd998w oZ7qYn(String urlString, Set allowedHosts, List bypassUrls) {
        Gd.AAnYcst aAnYcst;
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Intrinsics.checkNotNullParameter(bypassUrls, "bypassUrls");
        if (zDWsfFRp(urlString, bypassUrls)) {
            return LNd998w.ivfTYNl.aXYSYCVY(osx7Pl0E(urlString));
        }
        LNd998w lNd998wDUI84 = dUI84(urlString, allowedHosts);
        if (lNd998wDUI84.eLbhX59K() && (strRjljd6i = (aAnYcst = Gd.AAnYcst.eszJ2B0a).rjljd6i(urlString)) != null && strRjljd6i.length() != 0) {
            Iterator it2 = aAnYcst.zPJpxWz(strRjljd6i).iterator();
            while (it2.hasNext()) {
                String strAXYSYCVY = aXYSYCVY((String) it2.next());
                if (strAXYSYCVY.length() != 0 && eLbhX59K(strAXYSYCVY)) {
                    LNd998w lNd998wDUI85 = dUI84(strAXYSYCVY, allowedHosts);
                    if (!lNd998wDUI85.eLbhX59K()) {
                        return LNd998w.ivfTYNl.eLbhX59K(RFQ3AA8.NESTED_HOST_NOT_ALLOWED, lNd998wDUI85.eszJ2B0a());
                    }
                }
            }
        }
        return lNd998wDUI84;
    }

    public final String osx7Pl0E(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Hd.AAnYcst aAnYcstDUI84 = Gd.AAnYcst.eszJ2B0a.dUI84(eszJ2B0a(urlString));
        if (aAnYcstDUI84 instanceof Hd.AAnYcst.MY3jR) {
            return ((Hd.AAnYcst.MY3jR) aAnYcstDUI84).eszJ2B0a().eszJ2B0a();
        }
        if (aAnYcstDUI84 instanceof Hd.AAnYcst.C0072AAnYcst) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean zDWsfFRp(String str, List list) {
        char cCharAt;
        if (list.isEmpty()) {
            return false;
        }
        String lowerCase = eszJ2B0a(str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase2 = eszJ2B0a((String) it2.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.length() != 0 && StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null) && (lowerCase.length() == lowerCase2.length() || (cCharAt = lowerCase.charAt(lowerCase2.length())) == '#' || cCharAt == '/' || cCharAt == '?')) {
                return true;
            }
        }
        return false;
    }
}
