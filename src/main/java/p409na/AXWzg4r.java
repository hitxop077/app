package p409na;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AXWzg4r {
    public static final int dUI84(String str, int i10, Lazy lazy, boolean z10) {
        Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: na.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.oZ7qYn();
            }
        });
        Integer numValueOf = z10 ? Integer.valueOf(i10) : null;
        int iRjljd6i = i10;
        while (iRjljd6i <= StringsKt.getLastIndex(str)) {
            char cCharAt = str.charAt(iRjljd6i);
            if (cCharAt == ',') {
                ((ArrayList) lazy.getValue()).add(new Lx1jI(uTIfLNK0(str, i10, numValueOf != null ? numValueOf.intValue() : iRjljd6i), uYRSwDm(lazy2)));
                return iRjljd6i + 1;
            }
            if (cCharAt != ';') {
                iRjljd6i = z10 ? rjljd6i(str, iRjljd6i, lazy2) : iRjljd6i + 1;
            } else {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(iRjljd6i);
                }
                iRjljd6i = rjljd6i(str, iRjljd6i + 1, lazy2);
            }
        }
        ((ArrayList) lazy.getValue()).add(new Lx1jI(uTIfLNK0(str, i10, numValueOf != null ? numValueOf.intValue() : iRjljd6i), uYRSwDm(lazy2)));
        return iRjljd6i;
    }

    public static final boolean eLbhX59K(String str, int i10) {
        int i11 = i10 + 1;
        while (i11 < str.length() && str.charAt(i11) == ' ') {
            i11++;
        }
        return i11 == str.length() || str.charAt(i11) == ';';
    }

    public static final List ivfTYNl(String str, boolean z10) {
        if (str == null) {
            return CollectionsKt.emptyList();
        }
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: na.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.osx7Pl0E();
            }
        });
        int iDUI84 = 0;
        while (iDUI84 <= StringsKt.getLastIndex(str)) {
            iDUI84 = dUI84(str, iDUI84, lazy, z10);
        }
        return uYRSwDm(lazy);
    }

    public static final ArrayList oZ7qYn() {
        return new ArrayList();
    }

    public static final ArrayList osx7Pl0E() {
        return new ArrayList();
    }

    public static final Pair q1ORKN(String str, int i10) {
        StringBuilder sb2 = new StringBuilder();
        while (i10 <= StringsKt.getLastIndex(str)) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"' && eLbhX59K(str, i10)) {
                return TuplesKt.to(Integer.valueOf(i10 + 1), sb2.toString());
            }
            if (cCharAt != '\\' || i10 >= StringsKt.getLastIndex(str) - 2) {
                sb2.append(cCharAt);
                i10++;
            } else {
                sb2.append(str.charAt(i10 + 1));
                i10 += 2;
            }
        }
        Integer numValueOf = Integer.valueOf(i10);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return TuplesKt.to(numValueOf, Typography.quote + string);
    }

    public static final Pair qLLw0g(String str, int i10) {
        if (str.length() == i10) {
            return TuplesKt.to(Integer.valueOf(i10), "");
        }
        if (str.charAt(i10) == '\"') {
            return q1ORKN(str, i10 + 1);
        }
        int i11 = i10;
        while (i11 <= StringsKt.getLastIndex(str)) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == ',' || cCharAt == ';') {
                return TuplesKt.to(Integer.valueOf(i11), uTIfLNK0(str, i10, i11));
            }
            i11++;
        }
        return TuplesKt.to(Integer.valueOf(i11), uTIfLNK0(str, i10, i11));
    }

    public static final int rjljd6i(String str, int i10, Lazy lazy) {
        int i11 = i10;
        while (i11 <= StringsKt.getLastIndex(str)) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == ',' || cCharAt == ';') {
                zPJpxWz(lazy, str, i10, i11, "");
                return i11;
            }
            if (cCharAt == '=') {
                Pair pairQLLw0g = qLLw0g(str, i11 + 1);
                int iIntValue = ((Number) pairQLLw0g.component1()).intValue();
                zPJpxWz(lazy, str, i10, i11, (String) pairQLLw0g.component2());
                return iIntValue;
            }
            i11++;
        }
        zPJpxWz(lazy, str, i10, i11, "");
        return i11;
    }

    public static final String uTIfLNK0(String str, int i10, int i11) {
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trim((CharSequence) strSubstring).toString();
    }

    public static final List uYRSwDm(Lazy lazy) {
        return lazy.isInitialized() ? (List) lazy.getValue() : CollectionsKt.emptyList();
    }

    public static final List zDWsfFRp(String str) {
        return ivfTYNl(str, false);
    }

    public static final void zPJpxWz(Lazy lazy, String str, int i10, int i11, String str2) {
        String strUTIfLNK0 = uTIfLNK0(str, i10, i11);
        if (strUTIfLNK0.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new Bv3FS(strUTIfLNK0, str2));
    }
}
