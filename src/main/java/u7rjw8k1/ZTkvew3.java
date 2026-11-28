package u7rjw8k1;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZTkvew3 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public boolean mTWLV;
    public final Lazy oZ7qYn;
    public final Lazy q1ORKN;
    public final Lazy qLLw0g;
    public boolean rjljd6i;
    public final Lazy uTIfLNK0;
    public String uYRSwDm;
    public final Lazy yxejkub;
    public final Lazy zPJpxWz;
    public static final AAnYcst rJCQt16 = new AAnYcst(null);
    public static final Regex jAM6dcNA = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Regex rtsRj = new Regex("\\{(.+?)\\}");
    public static final Regex oyaOvpOs = new Regex("http[s]?://");
    public static final Regex n84TFkA9 = new Regex(".*");
    public static final Regex bsO5Vo = new Regex("([^/]*?|)");
    public static final Regex sMxPLer = new Regex("^[^?#]+\\?([^#]*).*");
    public final List zDWsfFRp = new ArrayList();
    public final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ZTkvew3.bzHsCEa(this.njNibPNp);
        }
    });
    public final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.O0DWnU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ZTkvew3.d3penA(this.njNibPNp));
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final List aXYSYCVY = new ArrayList();
        public String eszJ2B0a;

        public final List aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final void eszJ2B0a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.aXYSYCVY.add(name);
        }

        public final void zDWsfFRp(String str) {
            this.eszJ2B0a = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C2278MY3jR zDWsfFRp = new C2278MY3jR(null);
        public String aXYSYCVY;
        public String eLbhX59K;
        public String eszJ2B0a;

        /* JADX INFO: renamed from: u7rjw8k1.ZTkvew3$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2278MY3jR {
            public /* synthetic */ C2278MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C2278MY3jR() {
            }
        }

        public final MY3jR aXYSYCVY(String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.aXYSYCVY = action;
            return this;
        }

        public final MY3jR eLbhX59K(String mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.eLbhX59K = mimeType;
            return this;
        }

        public final ZTkvew3 eszJ2B0a() {
            return new ZTkvew3(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public final MY3jR zDWsfFRp(String uriPattern) {
            Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
            this.eszJ2B0a = uriPattern;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparable {
        public String njNibPNp;
        public String vo5p9AUA;

        public RFQ3AA8(String mimeType) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            List<String> listSplit = new Regex("/").split(mimeType, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            this.njNibPNp = (String) listEmptyList.get(0);
            this.vo5p9AUA = (String) listEmptyList.get(1);
        }

        public final String dUI84() {
            return this.njNibPNp;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(RFQ3AA8 other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i10 = Intrinsics.areEqual(this.njNibPNp, other.njNibPNp) ? 2 : 0;
            return Intrinsics.areEqual(this.vo5p9AUA, other.vo5p9AUA) ? i10 + 1 : i10;
        }

        public final String osx7Pl0E() {
            return this.vo5p9AUA;
        }
    }

    public ZTkvew3(String str, String str2, String str3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.oZ7qYn = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u7rjw8k1.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.jNLC3lHE(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u7rjw8k1.YcaGN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.q1ORKN(this.njNibPNp);
            }
        });
        this.qLLw0g = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u7rjw8k1.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.uTIfLNK0(this.njNibPNp);
            }
        });
        this.q1ORKN = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: u7rjw8k1.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.yxejkub(this.njNibPNp);
            }
        });
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.uYRSwDm(this.njNibPNp);
            }
        });
        this.yxejkub = LazyKt.lazy(new Function0() { // from class: u7rjw8k1.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZTkvew3.aNB31q(this.njNibPNp);
            }
        });
        yiLiUsMh();
        hOK23P5();
    }

    public static final Regex aNB31q(ZTkvew3 zTkvew3) {
        String str = zTkvew3.uYRSwDm;
        if (str != null) {
            return new Regex(str);
        }
        return null;
    }

    public static final Regex bzHsCEa(ZTkvew3 zTkvew3) {
        String str = zTkvew3.ivfTYNl;
        if (str != null) {
            return new Regex(str, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    public static final boolean d3penA(ZTkvew3 zTkvew3) {
        String str = zTkvew3.eszJ2B0a;
        return str != null && sMxPLer.matches(str);
    }

    public static final Map jNLC3lHE(ZTkvew3 zTkvew3) {
        return zTkvew3.gOqrBax();
    }

    public static final Pair q1ORKN(ZTkvew3 zTkvew3) {
        return zTkvew3.m7KrVcu();
    }

    public static final boolean sMxPLer(Bundle bundle, String argName) {
        Intrinsics.checkNotNullParameter(argName, "argName");
        return !sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), argName);
    }

    public static final List uTIfLNK0(ZTkvew3 zTkvew3) {
        List list;
        Pair pairRtsRj = zTkvew3.rtsRj();
        return (pairRtsRj == null || (list = (List) pairRtsRj.getFirst()) == null) ? new ArrayList() : list;
    }

    public static final Regex uYRSwDm(ZTkvew3 zTkvew3) {
        String strN84TFkA9 = zTkvew3.n84TFkA9();
        if (strN84TFkA9 != null) {
            return new Regex(strN84TFkA9, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    public static final String yxejkub(ZTkvew3 zTkvew3) {
        Pair pairRtsRj = zTkvew3.rtsRj();
        if (pairRtsRj != null) {
            return (String) pairRtsRj.getSecond();
        }
        return null;
    }

    public final Bundle bsO5Vo(Uri deepLink, Map arguments) {
        MatchResult matchResultMatchEntire;
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Regex regexGA0EO = gA0EO();
        if (regexGA0EO == null || (matchResultMatchEntire = regexGA0EO.matchEntire(deepLink.toString())) == null) {
            return null;
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        final Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        if (!eImdmIyv(matchResultMatchEntire, bundleAXYSYCVY, arguments)) {
            return null;
        }
        if (ceTXybVl() && !mK94T(deepLink, bundleAXYSYCVY, arguments)) {
            return null;
        }
        eTQUrp(deepLink.getFragment(), bundleAXYSYCVY, arguments);
        if (XR9Xco.eszJ2B0a(arguments, new Function1() { // from class: u7rjw8k1.ECK8f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ZTkvew3.sMxPLer(bundleAXYSYCVY, (String) obj));
            }
        }).isEmpty()) {
            return bundleAXYSYCVY;
        }
        return null;
    }

    public final Bundle c1pvtY(Uri uri, Map arguments) {
        Pair[] pairArr;
        Regex regexGA0EO;
        MatchResult matchResultMatchEntire;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        if (uri != null && (regexGA0EO = gA0EO()) != null && (matchResultMatchEntire = regexGA0EO.matchEntire(uri.toString())) != null) {
            eImdmIyv(matchResultMatchEntire, bundleAXYSYCVY, arguments);
            if (ceTXybVl()) {
                mK94T(uri, bundleAXYSYCVY, arguments);
            }
        }
        return bundleAXYSYCVY;
    }

    public final boolean ceTXybVl() {
        return ((Boolean) this.dUI84.getValue()).booleanValue();
    }

    public final boolean eImdmIyv(MatchResult matchResult, Bundle bundle, Map map) {
        String value;
        List list = this.zDWsfFRp;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            MatchGroup matchGroup = matchResult.getGroups().get(i11);
            String strEszJ2B0a = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : AjKBk.eszJ2B0a.eszJ2B0a(value);
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            try {
                fIz14cTt(bundle, str, strEszJ2B0a, (Jg4Z0Io9) map.get(str));
                arrayList.add(Unit.INSTANCE);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final void eTQUrp(String str, Bundle bundle, Map map) {
        MatchResult matchResultMatchEntire;
        String value;
        Regex regexOyaOvpOs = oyaOvpOs();
        if (regexOyaOvpOs == null || (matchResultMatchEntire = regexOyaOvpOs.matchEntire(String.valueOf(str))) == null) {
            return;
        }
        List listJAM6dcNA = jAM6dcNA();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listJAM6dcNA, 10));
        int i10 = 0;
        for (Object obj : listJAM6dcNA) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(i11);
            String strEszJ2B0a = (matchGroup == null || (value = matchGroup.getValue()) == null) ? null : AjKBk.eszJ2B0a.eszJ2B0a(value);
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            try {
                fIz14cTt(bundle, str2, strEszJ2B0a, (Jg4Z0Io9) map.get(str2));
                arrayList.add(Unit.INSTANCE);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    public final boolean egsKh() {
        return this.mTWLV;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ZTkvew3)) {
            ZTkvew3 zTkvew3 = (ZTkvew3) obj;
            if (Intrinsics.areEqual(this.eszJ2B0a, zTkvew3.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, zTkvew3.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, zTkvew3.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f4bPf(String str) {
        String str2 = this.aXYSYCVY;
        if (str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(str2, str);
    }

    public final void fIz14cTt(Bundle bundle, String str, String str2, Jg4Z0Io9 jg4Z0Io9) {
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.eszJ2B0a().zDWsfFRp(bundle, str, str2);
        } else {
            sw8h7mi.Lx1jI.mTWLV(sw8h7mi.Lx1jI.eszJ2B0a(bundle), str, str2);
        }
    }

    public final Map fk0tr() {
        return (Map) this.oZ7qYn.getValue();
    }

    public final Regex gA0EO() {
        return (Regex) this.osx7Pl0E.getValue();
    }

    public final Map gOqrBax() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ceTXybVl()) {
            AjKBk ajKBk = AjKBk.eszJ2B0a;
            String str = this.eszJ2B0a;
            Intrinsics.checkNotNull(str);
            Uri uriZDWsfFRp = ajKBk.zDWsfFRp(str);
            for (String str2 : uriZDWsfFRp.getQueryParameterNames()) {
                StringBuilder sb2 = new StringBuilder();
                List<String> queryParameters = uriZDWsfFRp.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + str2 + " must only be present once in " + this.eszJ2B0a + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) CollectionsKt.firstOrNull((List) queryParameters);
                if (str3 == null) {
                    this.rjljd6i = true;
                    str3 = str2;
                }
                int last = 0;
                LNd998w lNd998w = new LNd998w();
                for (MatchResult matchResultFind$default = Regex.find$default(rtsRj, str3, 0, 2, null); matchResultFind$default != null; matchResultFind$default = matchResultFind$default.next()) {
                    MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
                    Intrinsics.checkNotNull(matchGroup);
                    lNd998w.eszJ2B0a(matchGroup.getValue());
                    if (matchResultFind$default.getRange().getFirst() > last) {
                        String strSubstring = str3.substring(last, matchResultFind$default.getRange().getFirst());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(Regex.INSTANCE.escape(strSubstring));
                    }
                    sb2.append("([\\s\\S]+?)?");
                    last = matchResultFind$default.getRange().getLast() + 1;
                }
                if (last < str3.length()) {
                    Regex.Companion companion = Regex.INSTANCE;
                    String strSubstring2 = str3.substring(last);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(companion.escape(strSubstring2));
                }
                sb2.append("$");
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                lNd998w.zDWsfFRp(kOOHmYh(string));
                linkedHashMap.put(str2, lNd998w);
            }
        }
        return linkedHashMap;
    }

    public final void hOK23P5() {
        if (this.eLbhX59K == null) {
            return;
        }
        if (!new Regex("^[\\s\\S]+/[\\s\\S]+$").matches(this.eLbhX59K)) {
            throw new IllegalArgumentException(("The given mimeType " + this.eLbhX59K + " does not match to required \"type/subtype\" format").toString());
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eLbhX59K);
        this.uYRSwDm = StringsKt.replace$default("^(" + rfq3aa8.dUI84() + "|[*]+)/(" + rfq3aa8.osx7Pl0E() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, (Object) null);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.eLbhX59K;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final List jAM6dcNA() {
        return (List) this.qLLw0g.getValue();
    }

    public final Regex jdF33N() {
        return (Regex) this.yxejkub.getValue();
    }

    public final String kOOHmYh(String str) {
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "\\Q", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) "\\E", false, 2, (Object) null)) {
            return StringsKt.replace$default(str, ".*", "\\E.*\\Q", false, 4, (Object) null);
        }
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "\\.\\*", false, 2, (Object) null) ? StringsKt.replace$default(str, "\\.\\*", ".*", false, 4, (Object) null) : str;
    }

    public final Pair m7KrVcu() {
        String str = this.eszJ2B0a;
        if (str == null) {
            return null;
        }
        AjKBk ajKBk = AjKBk.eszJ2B0a;
        if (ajKBk.zDWsfFRp(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = ajKBk.zDWsfFRp(this.eszJ2B0a).getFragment();
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNull(fragment);
        zPJpxWz(fragment, arrayList, sb2);
        return TuplesKt.to(arrayList, sb2.toString());
    }

    public final boolean mK94T(Uri uri, Bundle bundle, Map map) {
        String query;
        for (Map.Entry entry : fk0tr().entrySet()) {
            String str = (String) entry.getKey();
            LNd998w lNd998w = (LNd998w) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.rjljd6i && (query = uri.getQuery()) != null && !Intrinsics.areEqual(query, uri.toString())) {
                queryParameters = CollectionsKt.listOf(query);
            }
            if (!rrOpSI(queryParameters, lNd998w, bundle, map)) {
                return false;
            }
        }
        return true;
    }

    public final String mTWLV() {
        return this.aXYSYCVY;
    }

    public final boolean myMyVU(String str) {
        if (this.eLbhX59K == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        Regex regexJdF33N = jdF33N();
        Intrinsics.checkNotNull(regexJdF33N);
        return regexJdF33N.matches(str);
    }

    public final String n84TFkA9() {
        return (String) this.q1ORKN.getValue();
    }

    public final String nyeBEo() {
        return this.eLbhX59K;
    }

    public final Regex oyaOvpOs() {
        return (Regex) this.uTIfLNK0.getValue();
    }

    public final int qLLw0g(Uri uri) {
        if (uri == null || this.eszJ2B0a == null) {
            return 0;
        }
        return CollectionsKt.intersect(uri.getPathSegments(), AjKBk.eszJ2B0a.zDWsfFRp(this.eszJ2B0a).getPathSegments()).size();
    }

    public final List rJCQt16() {
        List list = this.zDWsfFRp;
        Collection collectionValues = fk0tr().values();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((LNd998w) it2.next()).aXYSYCVY());
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) list, (Iterable) arrayList), (Iterable) jAM6dcNA());
    }

    public final boolean rrOpSI(List list, LNd998w lNd998w, Bundle bundle, Map map) {
        Pair[] pairArr;
        Object objValueOf;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        sw8h7mi.Lx1jI.eszJ2B0a(bundleAXYSYCVY);
        Iterator it2 = lNd998w.aXYSYCVY().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str = (String) it2.next();
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) map.get(str);
            ROakya rOakyaEszJ2B0a = jg4Z0Io9 != null ? jg4Z0Io9.eszJ2B0a() : null;
            if ((rOakyaEszJ2B0a instanceof W7Cnq5) && !jg4Z0Io9.aXYSYCVY()) {
                W7Cnq5 w7Cnq5 = (W7Cnq5) rOakyaEszJ2B0a;
                w7Cnq5.oZ7qYn(bundleAXYSYCVY, str, w7Cnq5.qLLw0g());
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            String strELbhX59K = lNd998w.eLbhX59K();
            MatchResult matchResultMatchEntire = strELbhX59K != null ? new Regex(strELbhX59K).matchEntire(str2) : null;
            if (matchResultMatchEntire == null) {
                return false;
            }
            List listAXYSYCVY = lNd998w.aXYSYCVY();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAXYSYCVY, 10));
            int i10 = 0;
            for (Object obj : listAXYSYCVY) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj;
                MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(i11);
                String value = matchGroup != null ? matchGroup.getValue() : null;
                if (value == null) {
                    value = "";
                }
                Jg4Z0Io9 jg4Z0Io10 = (Jg4Z0Io9) map.get(str3);
                try {
                    if (sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleAXYSYCVY), str3)) {
                        objValueOf = Boolean.valueOf(sVizei(bundleAXYSYCVY, str3, value, jg4Z0Io10));
                    } else {
                        fIz14cTt(bundleAXYSYCVY, str3, value, jg4Z0Io10);
                        objValueOf = Unit.INSTANCE;
                    }
                } catch (IllegalArgumentException unused) {
                    objValueOf = Unit.INSTANCE;
                }
                arrayList2.add(objValueOf);
                i10 = i11;
            }
        }
        sw8h7mi.Lx1jI.aXYSYCVY(sw8h7mi.Lx1jI.eszJ2B0a(bundle), bundleAXYSYCVY);
        return true;
    }

    public final Pair rtsRj() {
        return (Pair) this.zPJpxWz.getValue();
    }

    public final boolean sVizei(Bundle bundle, String str, String str2, Jg4Z0Io9 jg4Z0Io9) {
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), str)) {
            return true;
        }
        if (jg4Z0Io9 == null) {
            return false;
        }
        ROakya rOakyaEszJ2B0a = jg4Z0Io9.eszJ2B0a();
        rOakyaEszJ2B0a.ivfTYNl(bundle, str, str2, rOakyaEszJ2B0a.eszJ2B0a(bundle, str));
        return false;
    }

    public final boolean sgXstV(Uri uri) {
        if (gA0EO() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        Regex regexGA0EO = gA0EO();
        Intrinsics.checkNotNull(regexGA0EO);
        return regexGA0EO.matches(uri.toString());
    }

    public final int wtGiK9b(String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (this.eLbhX59K == null) {
            return -1;
        }
        Regex regexJdF33N = jdF33N();
        Intrinsics.checkNotNull(regexJdF33N);
        if (regexJdF33N.matches(mimeType)) {
            return new RFQ3AA8(this.eLbhX59K).compareTo(new RFQ3AA8(mimeType));
        }
        return -1;
    }

    public final boolean ydGaB1bU(ZnYtB8l deepLinkRequest) {
        Intrinsics.checkNotNullParameter(deepLinkRequest, "deepLinkRequest");
        return sgXstV(deepLinkRequest.eLbhX59K()) && f4bPf(deepLinkRequest.eszJ2B0a()) && myMyVU(deepLinkRequest.aXYSYCVY());
    }

    public final void yiLiUsMh() {
        if (this.eszJ2B0a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("^");
        if (!jAM6dcNA.containsMatchIn(this.eszJ2B0a)) {
            sb2.append(oyaOvpOs.getPattern());
        }
        boolean z10 = false;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\?|#|$)"), this.eszJ2B0a, 0, 2, null);
        if (matchResultFind$default != null) {
            String strSubstring = this.eszJ2B0a.substring(0, matchResultFind$default.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            zPJpxWz(strSubstring, this.zDWsfFRp, sb2);
            if (!n84TFkA9.containsMatchIn(sb2) && !bsO5Vo.containsMatchIn(sb2)) {
                z10 = true;
            }
            this.mTWLV = z10;
            sb2.append("($|(\\?(.)*)|(#(.)*))");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.ivfTYNl = kOOHmYh(string);
    }

    public final String z3luKc() {
        return this.eszJ2B0a;
    }

    public final void zPJpxWz(String str, List list, StringBuilder sb2) {
        int last = 0;
        for (MatchResult matchResultFind$default = Regex.find$default(rtsRj, str, 0, 2, null); matchResultFind$default != null; matchResultFind$default = matchResultFind$default.next()) {
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            Intrinsics.checkNotNull(matchGroup);
            list.add(matchGroup.getValue());
            if (matchResultFind$default.getRange().getFirst() > last) {
                Regex.Companion companion = Regex.INSTANCE;
                String strSubstring = str.substring(last, matchResultFind$default.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(companion.escape(strSubstring));
            }
            sb2.append(bsO5Vo.getPattern());
            last = matchResultFind$default.getRange().getLast() + 1;
        }
        if (last < str.length()) {
            Regex.Companion companion2 = Regex.INSTANCE;
            String strSubstring2 = str.substring(last);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(companion2.escape(strSubstring2));
        }
    }
}
