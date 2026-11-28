package p409na;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;
import p499qa.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ECK8f {
    public static final UjGBKKw aXYSYCVY(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return CWlPQz9u.q1ORKN(new UjGBKKw(null, null, 0, null, null, null, null, null, false, 511, null), urlString);
    }

    public static final String dUI84(TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<this>");
        return tPlO3.getHost() + ':' + tPlO3.getPort();
    }

    public static final TPlO3 eLbhX59K(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return aXYSYCVY(urlString).aXYSYCVY();
    }

    public static final CharSequence ivfTYNl(Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = (String) it2.getFirst();
        if (it2.getSecond() == null) {
            return str;
        }
        return str + '=' + String.valueOf(it2.getSecond());
    }

    public static final String oZ7qYn(TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<this>");
        int specifiedPort = tPlO3.getSpecifiedPort();
        return (specifiedPort == 0 || specifiedPort == tPlO3.getProtocol().getDefaultPort()) ? tPlO3.getHost() : dUI84(tPlO3);
    }

    public static final void osx7Pl0E(StringBuilder sb2, String str, String str2) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        if (str == null) {
            return;
        }
        sb2.append(str);
        if (str2 != null) {
            sb2.append(':');
            sb2.append(str2);
        }
        sb2.append("@");
    }

    public static final UjGBKKw rjljd6i(UjGBKKw ujGBKKw, UjGBKKw url) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        ujGBKKw.eTQUrp(url.mTWLV());
        ujGBKKw.c1pvtY(url.zPJpxWz());
        ujGBKKw.eImdmIyv(url.uYRSwDm());
        ujGBKKw.bsO5Vo(url.dUI84());
        ujGBKKw.sMxPLer(url.oZ7qYn());
        ujGBKKw.n84TFkA9(url.osx7Pl0E());
        EY5bX eY5bXAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, null);
        AliKj1I.eLbhX59K(eY5bXAXYSYCVY, url.ivfTYNl());
        ujGBKKw.oyaOvpOs(eY5bXAXYSYCVY);
        ujGBKKw.rtsRj(url.zDWsfFRp());
        ujGBKKw.nyeBEo(url.rJCQt16());
        return ujGBKKw;
    }

    public static final void zDWsfFRp(Appendable appendable, String encodedPath, EY5bX encodedQueryParameters, boolean z10) {
        List listListOf;
        Intrinsics.checkNotNullParameter(appendable, "<this>");
        Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
        Intrinsics.checkNotNullParameter(encodedQueryParameters, "encodedQueryParameters");
        if (!StringsKt.isBlank(encodedPath) && !StringsKt.startsWith$default(encodedPath, "/", false, 2, (Object) null)) {
            appendable.append('/');
        }
        appendable.append(encodedPath);
        if (!encodedQueryParameters.isEmpty() || z10) {
            appendable.append("?");
        }
        Set<Map.Entry> setEntries = encodedQueryParameters.entries();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntries) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listListOf = CollectionsKt.listOf(TuplesKt.to(str, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(TuplesKt.to(str, (String) it2.next()));
                }
                listListOf = arrayList2;
            }
            CollectionsKt.addAll(arrayList, listListOf);
        }
        CollectionsKt___CollectionsKt.joinTo(arrayList, appendable, (124 & 2) != 0 ? ", " : "&", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? SFMiYa.ELLIPSIZE : null, (124 & 64) != 0 ? null : new Function1() { // from class: na.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ECK8f.ivfTYNl((Pair) obj);
            }
        });
    }
}
