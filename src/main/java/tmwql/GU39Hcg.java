package tmwql;

import androidx.compose.ui.layout.IMpOqqn;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import fxz8mb.NUIvmoc;
import fxz8mb.VI3TfJlk;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk(0, 0, 0, 0);
    public static final Regex aXYSYCVY = new Regex("(\\d+)|([,])|([*])|([:])|L|(P\\([^)]*\\))|(C(\\(([^)]*)\\))?)|@");
    public static final Regex eLbhX59K = new Regex("(\\d+)|,|[!P()]|:([^,!)]+)");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((Field) obj).getName(), ((Field) obj2).getName());
        }
    }

    public static final RFQ3AA8 aXYSYCVY(ejcerpj.MY3jR mY3jR) {
        RFQ3AA8 rfq3aa8DUI84;
        ejcerpj.AAnYcst aAnYcst = (ejcerpj.AAnYcst) CollectionsKt.firstOrNull(mY3jR.dUI84());
        return (aAnYcst == null || (rfq3aa8DUI84 = dUI84(aAnYcst, null)) == null) ? AAnYcst.rjljd6i : rfq3aa8DUI84;
    }

    public static final boolean bsO5Vo(Ref.ObjectRef objectRef, String str) {
        MatchResult matchResult = (MatchResult) objectRef.element;
        return matchResult == null || Intrinsics.areEqual(oZ7qYn(matchResult), str);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.text.MatchResult] */
    public static final MatchResult c1pvtY(Ref.ObjectRef objectRef) {
        MatchResult matchResult = (MatchResult) objectRef.element;
        if (matchResult != null) {
            objectRef.element = matchResult.next();
        }
        return (MatchResult) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.CharSequence] */
    public static final RFQ3AA8 dUI84(ejcerpj.AAnYcst aAnYcst, HicDZW hicDZW) throws W7Cnq5 {
        HicDZW hicDZWNyeBEo;
        JQAVH jqavh;
        VI3TfJlk vI3TfJlkELbhX59K;
        Object key = aAnYcst.getKey();
        String strELbhX59K = aAnYcst.eLbhX59K();
        if (strELbhX59K != null) {
            hicDZWNyeBEo = nyeBEo(strELbhX59K, hicDZW);
            jqavh = null;
        } else {
            hicDZWNyeBEo = null;
            jqavh = null;
        }
        Object objWtGiK9b = aAnYcst.wtGiK9b();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CollectionsKt.addAll(arrayList, aAnYcst.getData());
        Iterator it2 = aAnYcst.dUI84().iterator();
        while (it2.hasNext()) {
            arrayList2.add(dUI84((ejcerpj.AAnYcst) it2.next(), hicDZWNyeBEo));
        }
        boolean z10 = objWtGiK9b instanceof IMpOqqn;
        List listEImdmIyv = z10 ? ((IMpOqqn) objWtGiK9b).eImdmIyv() : CollectionsKt.emptyList();
        if (z10) {
            vI3TfJlkELbhX59K = eLbhX59K((IMpOqqn) objWtGiK9b);
        } else if (arrayList2.isEmpty()) {
            vI3TfJlkELbhX59K = eszJ2B0a;
        } else {
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((RFQ3AA8) it3.next()).eszJ2B0a());
            }
            Iterator it4 = arrayList3.iterator();
            if (!it4.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it4.next();
            while (it4.hasNext()) {
                next = gA0EO((VI3TfJlk) it4.next(), (VI3TfJlk) next);
            }
            vI3TfJlkELbhX59K = (VI3TfJlk) next;
        }
        JQAVH jqavhDUI84 = (hicDZWNyeBEo == null || !hicDZWNyeBEo.ivfTYNl() || hicDZW == null) ? jqavh : hicDZW.dUI84();
        if (objWtGiK9b != null) {
            return new LNd998w(key, objWtGiK9b, vI3TfJlkELbhX59K, arrayList, listEImdmIyv, arrayList2);
        }
        Object objIvfTYNl = jqavh;
        VI3TfJlk vI3TfJlk = vI3TfJlkELbhX59K;
        HicDZW hicDZW2 = hicDZWNyeBEo;
        Object objEszJ2B0a = hicDZW2 != null ? hicDZW2.eszJ2B0a() : objIvfTYNl;
        ?? EszJ2B0a = hicDZW2 != null ? hicDZW2.eszJ2B0a() : objIvfTYNl;
        if (EszJ2B0a != 0 && EszJ2B0a.length() != 0 && (vI3TfJlk.zDWsfFRp() - vI3TfJlk.rjljd6i() > 0 || vI3TfJlk.dUI84() - vI3TfJlk.osx7Pl0E() > 0)) {
            objIvfTYNl = aAnYcst.ivfTYNl();
        }
        List listIvfTYNl = ivfTYNl(arrayList, hicDZW2);
        boolean z11 = false;
        if (hicDZW2 != null && hicDZW2.osx7Pl0E()) {
            z11 = true;
        }
        return new tmwql.MY3jR(key, objEszJ2B0a, vI3TfJlk, jqavhDUI84, objIvfTYNl, listIvfTYNl, arrayList, arrayList2, z11);
    }

    public static final int eImdmIyv(String str) throws W7Cnq5 {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new W7Cnq5();
        }
    }

    public static final VI3TfJlk eLbhX59K(IMpOqqn iMpOqqn) {
        Jg4Z0Io9 jg4Z0Io9SMxPLer = iMpOqqn.sMxPLer();
        if (!iMpOqqn.oyaOvpOs() || !jg4Z0Io9SMxPLer.oyaOvpOs()) {
            return new VI3TfJlk(0, 0, iMpOqqn.getWidth(), iMpOqqn.getHeight());
        }
        long jOsx7Pl0E = XR9Xco.osx7Pl0E(jg4Z0Io9SMxPLer);
        long jAXYSYCVY = jg4Z0Io9SMxPLer.aXYSYCVY();
        int iRoundToInt = MathKt.roundToInt(fu36n3.W7Cnq5.uTIfLNK0(jOsx7Pl0E));
        int iRoundToInt2 = MathKt.roundToInt(fu36n3.W7Cnq5.uYRSwDm(jOsx7Pl0E));
        return new VI3TfJlk(iRoundToInt, iRoundToInt2, NUIvmoc.dUI84(jAXYSYCVY) + iRoundToInt, NUIvmoc.osx7Pl0E(jAXYSYCVY) + iRoundToInt2);
    }

    public static final String eTQUrp(String str, String str2, String str3) {
        if (!StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        String strSubstring = str.substring(str2.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static final Field eszJ2B0a(Class cls, String str) {
        Field field;
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                field = null;
                break;
            }
            field = declaredFields[i10];
            if (Intrinsics.areEqual(field.getName(), str)) {
                break;
            }
            i10++;
        }
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        return field;
    }

    public static final VI3TfJlk gA0EO(VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
        VI3TfJlk vI3TfJlk3 = eszJ2B0a;
        if (Intrinsics.areEqual(vI3TfJlk, vI3TfJlk3)) {
            return vI3TfJlk2;
        }
        if (Intrinsics.areEqual(vI3TfJlk2, vI3TfJlk3)) {
            return vI3TfJlk;
        }
        return new VI3TfJlk(Math.min(vI3TfJlk.osx7Pl0E(), vI3TfJlk2.osx7Pl0E()), Math.min(vI3TfJlk.rjljd6i(), vI3TfJlk2.rjljd6i()), Math.max(vI3TfJlk.dUI84(), vI3TfJlk2.dUI84()), Math.max(vI3TfJlk.zDWsfFRp(), vI3TfJlk2.zDWsfFRp()));
    }

    public static final List ivfTYNl(List list, HicDZW hicDZW) {
        int i10;
        Object next;
        Object obj;
        int iIntValue;
        int iIntValue2;
        List listEmptyList;
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                i10 = 2;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (next != null && StringsKt.endsWith$default(next.getClass().getName(), ".RecomposeScopeImpl", false, 2, (Object) null)) {
                    break;
                }
            }
            if (next != null) {
                try {
                    Field fieldEszJ2B0a = eszJ2B0a(next.getClass(), "block");
                    if (fieldEszJ2B0a != null && (obj = fieldEszJ2B0a.get(next)) != null) {
                        Class<?> cls = obj.getClass();
                        Field fieldEszJ2B0a2 = eszJ2B0a(cls, "$$default");
                        Field fieldEszJ2B0a3 = eszJ2B0a(cls, "$$changed");
                        if (fieldEszJ2B0a2 != null) {
                            Object obj2 = fieldEszJ2B0a2.get(obj);
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue = ((Integer) obj2).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (fieldEszJ2B0a3 != null) {
                            Object obj3 = fieldEszJ2B0a3.get(obj);
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue2 = ((Integer) obj3).intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        Field[] declaredFields = cls.getDeclaredFields();
                        ArrayList arrayList = new ArrayList();
                        for (Field field : declaredFields) {
                            if (StringsKt.startsWith$default(field.getName(), "$", false, 2, (Object) null) && !StringsKt.startsWith$default(field.getName(), "$$", false, 2, (Object) null) && !StringsKt.startsWith$default(field.getName(), "$jacoco", false, 2, (Object) null)) {
                                arrayList.add(field);
                            }
                        }
                        List listSortedWith = CollectionsKt.sortedWith(arrayList, new MY3jR());
                        ArrayList arrayList2 = new ArrayList();
                        if (hicDZW == null || (listEmptyList = hicDZW.eLbhX59K()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        int size = listSortedWith.size();
                        int i11 = 0;
                        while (i11 < size) {
                            N1vNRFSd n1vNRFSd = i11 < listEmptyList.size() ? (N1vNRFSd) listEmptyList.get(i11) : new N1vNRFSd(i11, null, i10, null);
                            if (n1vNRFSd.aXYSYCVY() < listSortedWith.size()) {
                                Field field2 = (Field) listSortedWith.get(n1vNRFSd.aXYSYCVY());
                                field2.setAccessible(true);
                                Object obj4 = field2.get(obj);
                                boolean z10 = ((1 << i11) & iIntValue) != 0;
                                int i12 = (i11 * 3) + 1;
                                int i13 = ((7 << i12) & iIntValue2) >> i12;
                                int i14 = i13 & 3;
                                boolean z11 = i14 == 3;
                                boolean z12 = i14 == 0;
                                boolean z13 = (i13 & 4) == 0;
                                String strSubstring = field2.getName().substring(1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                                arrayList2.add(new XbU7b(strSubstring, obj4, z10, z11, z12 && !z10, n1vNRFSd.eszJ2B0a(), z13));
                            }
                            i11++;
                            i10 = 2;
                        }
                        return arrayList2;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    public static final void jAM6dcNA(Ref.IntRef intRef, List list, int i10) {
        int i11 = i10 - intRef.element;
        if (i11 > 0) {
            if (i11 < 4) {
                i11 = 4;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                list.add(Integer.valueOf(intRef.element + i12 + 1));
            }
            intRef.element += i11;
        }
    }

    public static final Lx1jI jdF33N(Ref.ObjectRef objectRef) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        try {
            MatchResult matchResultWtGiK9b = (MatchResult) objectRef.element;
            if (matchResultWtGiK9b == null || !uYRSwDm(matchResultWtGiK9b)) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(mTWLV(matchResultWtGiK9b) + 1);
                matchResultWtGiK9b = wtGiK9b(objectRef);
            }
            if (matchResultWtGiK9b != null && qLLw0g(matchResultWtGiK9b, "@")) {
                MatchResult matchResultWtGiK9b2 = wtGiK9b(objectRef);
                if (matchResultWtGiK9b2 != null && uYRSwDm(matchResultWtGiK9b2)) {
                    numValueOf3 = Integer.valueOf(mTWLV(matchResultWtGiK9b2));
                    MatchResult matchResultWtGiK9b3 = wtGiK9b(objectRef);
                    if (matchResultWtGiK9b3 != null && qLLw0g(matchResultWtGiK9b3, "L")) {
                        MatchResult matchResultWtGiK9b4 = wtGiK9b(objectRef);
                        if (matchResultWtGiK9b4 != null && uYRSwDm(matchResultWtGiK9b4)) {
                            numValueOf2 = Integer.valueOf(mTWLV(matchResultWtGiK9b4));
                        }
                        return null;
                    }
                    numValueOf2 = null;
                }
                return null;
            }
            numValueOf2 = null;
            numValueOf3 = null;
            if (numValueOf != null && numValueOf3 != null && numValueOf2 != null) {
                return new Lx1jI(numValueOf, numValueOf3, numValueOf2);
            }
        } catch (W7Cnq5 unused) {
        }
        return null;
    }

    public static final int mK94T(String str, int i10) throws W7Cnq5 {
        try {
            return Integer.parseInt(str, CharsKt.checkRadix(i10));
        } catch (NumberFormatException unused) {
            throw new W7Cnq5();
        }
    }

    public static final int mTWLV(MatchResult matchResult) {
        return eImdmIyv(matchResult.getGroupValues().get(1));
    }

    public static final int n84TFkA9(Ref.ObjectRef objectRef) throws W7Cnq5 {
        MatchResult matchResult = (MatchResult) objectRef.element;
        if (matchResult == null || !rjljd6i(matchResult)) {
            throw new W7Cnq5();
        }
        c1pvtY(objectRef);
        return eImdmIyv(oZ7qYn(matchResult));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.text.MatchResult] */
    public static final HicDZW nyeBEo(String str, HicDZW hicDZW) throws W7Cnq5 {
        String strSubstring;
        String strZDWsfFRp;
        MatchResult matchResult;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Regex.find$default(aXYSYCVY, str, 0, 2, null);
        ArrayList arrayList = new ArrayList();
        int iAXYSYCVY = -1;
        int size = -1;
        boolean z10 = false;
        boolean z11 = false;
        String strZDWsfFRp2 = null;
        List listRJCQt16 = null;
        do {
            T t10 = objectRef.element;
            if (t10 != 0) {
                Intrinsics.checkNotNull(t10);
                matchResult = (MatchResult) t10;
                if (uYRSwDm(matchResult) || qLLw0g(matchResult, "@")) {
                    Lx1jI lx1jIJdF33N = jdF33N(objectRef);
                    if (lx1jIJdF33N != null) {
                        arrayList.add(lx1jIJdF33N);
                    }
                } else {
                    if (qLLw0g(matchResult, SFMiYa.CREDIT_BANK)) {
                        if (z10) {
                            z11 = true;
                        }
                        wtGiK9b(objectRef);
                    } else if (zPJpxWz(matchResult)) {
                        if (z10) {
                            z11 = true;
                        }
                        strZDWsfFRp2 = zDWsfFRp(matchResult);
                        wtGiK9b(objectRef);
                    } else if (yxejkub(matchResult)) {
                        listRJCQt16 = rJCQt16(oZ7qYn(matchResult));
                        wtGiK9b(objectRef);
                    } else if (qLLw0g(matchResult, ku.XbU7b.ANY_MARKER)) {
                        size = arrayList.size();
                        wtGiK9b(objectRef);
                    } else {
                        if (!qLLw0g(matchResult, ",")) {
                            if (uTIfLNK0(matchResult)) {
                                strSubstring = str.substring(matchResult.getRange().getLast() + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                                String strSubstringAfterLast = StringsKt.substringAfterLast(strSubstring, "#", "");
                                if (strSubstringAfterLast.length() > 0) {
                                    strSubstring = StringsKt.substring(strSubstring, RangesKt.until(0, (strSubstring.length() - strSubstringAfterLast.length()) - 1));
                                    try {
                                        iAXYSYCVY = mK94T(strSubstringAfterLast, 36);
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                            }
                            if (strSubstring == null) {
                                strZDWsfFRp = hicDZW != null ? hicDZW.zDWsfFRp() : null;
                            } else {
                                strZDWsfFRp = strSubstring;
                            }
                            if (strSubstring == null && hicDZW != null) {
                                iAXYSYCVY = hicDZW.aXYSYCVY();
                            }
                            return new HicDZW(strZDWsfFRp2, strZDWsfFRp, iAXYSYCVY, arrayList, size, listRJCQt16, z10, z11);
                        }
                        wtGiK9b(objectRef);
                    }
                    z10 = true;
                }
            }
            strSubstring = null;
            if (strSubstring == null) {
                strZDWsfFRp = hicDZW != null ? hicDZW.zDWsfFRp() : null;
            } else {
                strZDWsfFRp = strSubstring;
            }
            if (strSubstring == null) {
                iAXYSYCVY = hicDZW.aXYSYCVY();
            }
            return new HicDZW(strZDWsfFRp2, strZDWsfFRp, iAXYSYCVY, arrayList, size, listRJCQt16, z10, z11);
        } while (!Intrinsics.areEqual(matchResult, objectRef.element));
        return null;
    }

    public static final String oZ7qYn(MatchResult matchResult) {
        return matchResult.getGroupValues().get(0);
    }

    public static final VI3TfJlk osx7Pl0E() {
        return eszJ2B0a;
    }

    public static final String oyaOvpOs(Ref.ObjectRef objectRef) throws W7Cnq5 {
        MatchResult matchResult = (MatchResult) objectRef.element;
        if (matchResult == null || !q1ORKN(matchResult)) {
            throw new W7Cnq5();
        }
        c1pvtY(objectRef);
        String strSubstring = oZ7qYn(matchResult).substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return eTQUrp(strSubstring, "c#", "androidx.compose.");
    }

    public static final boolean q1ORKN(MatchResult matchResult) {
        return matchResult.getGroups().get(2) != null;
    }

    public static final boolean qLLw0g(MatchResult matchResult, String str) {
        return Intrinsics.areEqual(oZ7qYn(matchResult), str);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, kotlin.text.MatchResult] */
    public static final List rJCQt16(String str) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Regex.find$default(eLbhX59K, str, 0, 2, null);
        List listMutableListOf = CollectionsKt.mutableListOf(0, 1, 2, 3);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = listMutableListOf.size() - 1;
        ArrayList arrayList = new ArrayList();
        try {
            rtsRj(objectRef, "P");
            rtsRj(objectRef, "(");
            while (!bsO5Vo(objectRef, ")")) {
                if (bsO5Vo(objectRef, "!")) {
                    c1pvtY(objectRef);
                    int iN84TFkA9 = n84TFkA9(objectRef);
                    jAM6dcNA(intRef, listMutableListOf, arrayList.size() + iN84TFkA9);
                    for (int i10 = 0; i10 < iN84TFkA9; i10++) {
                        arrayList.add(new N1vNRFSd(((Number) CollectionsKt.first(listMutableListOf)).intValue(), null, 2, null));
                        listMutableListOf.remove(0);
                    }
                } else if (bsO5Vo(objectRef, ",")) {
                    c1pvtY(objectRef);
                } else {
                    int iN84TFkA10 = n84TFkA9(objectRef);
                    arrayList.add(new N1vNRFSd(iN84TFkA10, sMxPLer(objectRef) ? oyaOvpOs(objectRef) : null));
                    jAM6dcNA(intRef, listMutableListOf, iN84TFkA10);
                    listMutableListOf.remove(Integer.valueOf(iN84TFkA10));
                }
            }
            rtsRj(objectRef, ")");
            while (listMutableListOf.size() > 0) {
                arrayList.add(new N1vNRFSd(((Number) CollectionsKt.first(listMutableListOf)).intValue(), null, 2, null));
                listMutableListOf.remove(0);
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return CollectionsKt.emptyList();
        } catch (W7Cnq5 unused2) {
            return CollectionsKt.emptyList();
        }
    }

    public static final boolean rjljd6i(MatchResult matchResult) {
        return matchResult.getGroups().get(1) != null;
    }

    public static final void rtsRj(Ref.ObjectRef objectRef, String str) throws W7Cnq5 {
        MatchResult matchResult = (MatchResult) objectRef.element;
        if (matchResult == null || !Intrinsics.areEqual(oZ7qYn(matchResult), str)) {
            throw new W7Cnq5();
        }
        c1pvtY(objectRef);
    }

    public static final boolean sMxPLer(Ref.ObjectRef objectRef) {
        MatchResult matchResult = (MatchResult) objectRef.element;
        return matchResult != null && q1ORKN(matchResult);
    }

    public static final boolean uTIfLNK0(MatchResult matchResult) {
        return matchResult.getGroups().get(4) != null;
    }

    public static final boolean uYRSwDm(MatchResult matchResult) {
        return matchResult.getGroups().get(1) != null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.text.MatchResult] */
    public static final MatchResult wtGiK9b(Ref.ObjectRef objectRef) {
        MatchResult matchResult = (MatchResult) objectRef.element;
        if (matchResult != null) {
            objectRef.element = matchResult.next();
        }
        return (MatchResult) objectRef.element;
    }

    public static final boolean yxejkub(MatchResult matchResult) {
        return matchResult.getGroups().get(5) != null;
    }

    public static final String zDWsfFRp(MatchResult matchResult) {
        return matchResult.getGroupValues().get(8);
    }

    public static final boolean zPJpxWz(MatchResult matchResult) {
        return matchResult.getGroups().get(6) != null;
    }
}
