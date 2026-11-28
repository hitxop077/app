package p596tg;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import p261ig.LNd998w;
import p475pg.Country;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static List eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Gson aXYSYCVY = new Gson();
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            String strEszJ2B0a = ((W7Cnq5) obj).eszJ2B0a();
            Locale locale = Locale.ROOT;
            String lowerCase = strEszJ2B0a.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = ((W7Cnq5) obj2).eszJ2B0a().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return ComparisonsKt.compareValues(lowerCase, lowerCase2);
        }
    }

    public final W7Cnq5 aXYSYCVY(String iso) {
        Object next;
        Intrinsics.checkNotNullParameter(iso, "iso");
        List list = eLbhX59K;
        if (list == null) {
            return LNd998w.eszJ2B0a.aXYSYCVY(iso);
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((W7Cnq5) next).zDWsfFRp(), iso, true));
        W7Cnq5 w7Cnq5 = (W7Cnq5) next;
        return w7Cnq5 == null ? W7Cnq5.oZ7qYn.aXYSYCVY() : w7Cnq5;
    }

    public final List eLbhX59K() {
        List list = eLbhX59K;
        return list != null ? list : osx7Pl0E();
    }

    public final W7Cnq5 eszJ2B0a(String iso) {
        Object next;
        Intrinsics.checkNotNullParameter(iso, "iso");
        Iterator it2 = eLbhX59K().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((W7Cnq5) next).zDWsfFRp(), iso, true));
        W7Cnq5 w7Cnq5 = (W7Cnq5) next;
        return w7Cnq5 == null ? W7Cnq5.oZ7qYn.aXYSYCVY() : w7Cnq5;
    }

    public final List ivfTYNl(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objFromJson = aXYSYCVY.fromJson(str, (Class<Object>) Country[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Object[] objArr = (Object[]) objFromJson;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(W7Cnq5.oZ7qYn.eszJ2B0a((Country) obj));
            }
            objM429constructorimpl = Result.m429constructorimpl(arrayList);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            objM429constructorimpl = null;
        }
        return (List) objM429constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    public final List osx7Pl0E() {
        Set set;
        boolean z10;
        List listZDWsfFRp = zDWsfFRp(LNd998w.bsO5Vo().xAepMXB());
        if (listZDWsfFRp.isEmpty()) {
            listZDWsfFRp = CollectionsKt.listOf(W7Cnq5.oZ7qYn.aXYSYCVY());
        }
        List listSortedWith = CollectionsKt.sortedWith(listZDWsfFRp, new MY3jR());
        List list = eLbhX59K;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((W7Cnq5) it2.next()).zDWsfFRp());
            }
            set = CollectionsKt.toSet(arrayList);
        } else {
            set = null;
        }
        if (set != null) {
            List list3 = listSortedWith;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((W7Cnq5) it3.next()).zDWsfFRp());
            }
            if (Intrinsics.areEqual(set, CollectionsKt.toSet(arrayList2))) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        eLbhX59K = listSortedWith;
        if (z10) {
            listSortedWith.size();
        }
        return listSortedWith;
    }

    public final List zDWsfFRp(String str) {
        List listIvfTYNl;
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        List listIvfTYNl2 = ivfTYNl(str);
        if (listIvfTYNl2 != null) {
            return listIvfTYNl2;
        }
        String strIvfTYNl = p323kg.MY3jR.eszJ2B0a.ivfTYNl("oauthCountryList", OauthModule.q1ORKN().bsO5Vo());
        return (strIvfTYNl == null || StringsKt.isBlank(strIvfTYNl) || Intrinsics.areEqual(strIvfTYNl, str) || (listIvfTYNl = ivfTYNl(strIvfTYNl)) == null) ? CollectionsKt.emptyList() : listIvfTYNl;
    }
}
