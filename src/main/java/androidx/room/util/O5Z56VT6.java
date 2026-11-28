package androidx.room.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((NUIvmoc.LNd998w) obj).eszJ2B0a, ((NUIvmoc.LNd998w) obj2).eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((NUIvmoc.MY3jR) obj).eszJ2B0a, ((NUIvmoc.MY3jR) obj2).eszJ2B0a);
        }
    }

    public static final boolean aXYSYCVY(String current, String str) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(current, str)) {
            return true;
        }
        if (!eszJ2B0a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Intrinsics.areEqual(StringsKt.trim((CharSequence) strSubstring).toString(), str);
    }

    public static final String dUI84(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    public static final boolean eLbhX59K(NUIvmoc.MY3jR mY3jR, Object obj) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        if (mY3jR == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc.MY3jR)) {
            return false;
        }
        NUIvmoc.MY3jR mY3jR2 = (NUIvmoc.MY3jR) obj;
        if (mY3jR.eszJ2B0a() != mY3jR2.eszJ2B0a() || !Intrinsics.areEqual(mY3jR.eszJ2B0a, mY3jR2.eszJ2B0a) || mY3jR.eLbhX59K != mY3jR2.eLbhX59K) {
            return false;
        }
        String str = mY3jR.ivfTYNl;
        String str2 = mY3jR2.ivfTYNl;
        if (mY3jR.osx7Pl0E == 1 && mY3jR2.osx7Pl0E == 2 && str != null && !aXYSYCVY(str, str2)) {
            return false;
        }
        if (mY3jR.osx7Pl0E == 2 && mY3jR2.osx7Pl0E == 1 && str2 != null && !aXYSYCVY(str2, str)) {
            return false;
        }
        int i10 = mY3jR.osx7Pl0E;
        return (i10 == 0 || i10 != mY3jR2.osx7Pl0E || (str == null ? str2 == null : aXYSYCVY(str, str2))) && mY3jR.dUI84 == mY3jR2.dUI84;
    }

    public static final boolean eszJ2B0a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            int i13 = i12 + 1;
            if (i12 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i11++;
            } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                return false;
            }
            i10++;
            i12 = i13;
        }
        return i11 == 0;
    }

    public static final boolean ivfTYNl(NUIvmoc.LNd998w lNd998w, Object obj) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        if (lNd998w == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc.LNd998w)) {
            return false;
        }
        NUIvmoc.LNd998w lNd998w2 = (NUIvmoc.LNd998w) obj;
        if (lNd998w.aXYSYCVY == lNd998w2.aXYSYCVY && Intrinsics.areEqual(lNd998w.eLbhX59K, lNd998w2.eLbhX59K) && Intrinsics.areEqual(lNd998w.zDWsfFRp, lNd998w2.zDWsfFRp)) {
            return StringsKt.startsWith$default(lNd998w.eszJ2B0a, "index_", false, 2, (Object) null) ? StringsKt.startsWith$default(lNd998w2.eszJ2B0a, "index_", false, 2, (Object) null) : Intrinsics.areEqual(lNd998w.eszJ2B0a, lNd998w2.eszJ2B0a);
        }
        return false;
    }

    public static final String mTWLV(NUIvmoc.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Index {\n            |   name = '");
        sb2.append(lNd998w.eszJ2B0a);
        sb2.append("',\n            |   unique = '");
        sb2.append(lNd998w.aXYSYCVY);
        sb2.append("',\n            |   columns = {");
        uTIfLNK0(lNd998w.eLbhX59K);
        Unit unit = Unit.INSTANCE;
        sb2.append(unit);
        sb2.append("\n            |   orders = {");
        q1ORKN(lNd998w.zDWsfFRp);
        sb2.append(unit);
        sb2.append("\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final int oZ7qYn(NUIvmoc.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return (((((mY3jR.eszJ2B0a.hashCode() * 31) + mY3jR.dUI84) * 31) + (mY3jR.eLbhX59K ? 1231 : 1237)) * 31) + mY3jR.zDWsfFRp;
    }

    public static final boolean osx7Pl0E(NUIvmoc nUIvmoc, Object obj) {
        Set set;
        Intrinsics.checkNotNullParameter(nUIvmoc, "<this>");
        if (nUIvmoc == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc2 = (NUIvmoc) obj;
        if (!Intrinsics.areEqual(nUIvmoc.eszJ2B0a, nUIvmoc2.eszJ2B0a) || !Intrinsics.areEqual(nUIvmoc.aXYSYCVY, nUIvmoc2.aXYSYCVY) || !Intrinsics.areEqual(nUIvmoc.eLbhX59K, nUIvmoc2.eLbhX59K)) {
            return false;
        }
        Set set2 = nUIvmoc.zDWsfFRp;
        if (set2 == null || (set = nUIvmoc2.zDWsfFRp) == null) {
            return true;
        }
        return Intrinsics.areEqual(set2, set);
    }

    public static final void q1ORKN(Collection collection) {
        StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        StringsKt.prependIndent$default(" }", null, 1, null);
    }

    public static final int qLLw0g(NUIvmoc nUIvmoc) {
        Intrinsics.checkNotNullParameter(nUIvmoc, "<this>");
        return (((nUIvmoc.eszJ2B0a.hashCode() * 31) + nUIvmoc.aXYSYCVY.hashCode()) * 31) + nUIvmoc.eLbhX59K.hashCode();
    }

    public static final String rJCQt16(NUIvmoc nUIvmoc) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(nUIvmoc, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |TableInfo {\n            |    name = '");
        sb2.append(nUIvmoc.eszJ2B0a);
        sb2.append("',\n            |    columns = {");
        sb2.append(dUI84(CollectionsKt.sortedWith(nUIvmoc.aXYSYCVY.values(), new MY3jR())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(dUI84(nUIvmoc.eLbhX59K));
        sb2.append("\n            |    indices = {");
        Set set = nUIvmoc.zDWsfFRp;
        if (set == null || (listEmptyList = CollectionsKt.sortedWith(set, new AAnYcst())) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        sb2.append(dUI84(listEmptyList));
        sb2.append("\n            |}\n        ");
        return StringsKt.trimMargin$default(sb2.toString(), null, 1, null);
    }

    public static final int rjljd6i(NUIvmoc.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        return (((((((rfq3aa8.eszJ2B0a.hashCode() * 31) + rfq3aa8.aXYSYCVY.hashCode()) * 31) + rfq3aa8.eLbhX59K.hashCode()) * 31) + rfq3aa8.zDWsfFRp.hashCode()) * 31) + rfq3aa8.ivfTYNl.hashCode();
    }

    public static final void uTIfLNK0(Collection collection) {
        StringsKt.prependIndent$default(CollectionsKt.joinToString$default(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        StringsKt.prependIndent$default("},", null, 1, null);
    }

    public static final String uYRSwDm(NUIvmoc.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Column {\n            |   name = '");
        sb2.append(mY3jR.eszJ2B0a);
        sb2.append("',\n            |   type = '");
        sb2.append(mY3jR.aXYSYCVY);
        sb2.append("',\n            |   affinity = '");
        sb2.append(mY3jR.dUI84);
        sb2.append("',\n            |   notNull = '");
        sb2.append(mY3jR.eLbhX59K);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(mY3jR.zDWsfFRp);
        sb2.append("',\n            |   defaultValue = '");
        String str = mY3jR.ivfTYNl;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final String yxejkub(NUIvmoc.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb2.append(rfq3aa8.eszJ2B0a);
        sb2.append("',\n            |   onDelete = '");
        sb2.append(rfq3aa8.aXYSYCVY);
        sb2.append("',\n            |   onUpdate = '");
        sb2.append(rfq3aa8.eLbhX59K);
        sb2.append("',\n            |   columnNames = {");
        uTIfLNK0(CollectionsKt.sorted(rfq3aa8.zDWsfFRp));
        Unit unit = Unit.INSTANCE;
        sb2.append(unit);
        sb2.append("\n            |   referenceColumnNames = {");
        q1ORKN(CollectionsKt.sorted(rfq3aa8.ivfTYNl));
        sb2.append(unit);
        sb2.append("\n            |}\n        ");
        return StringsKt.prependIndent$default(StringsKt.trimMargin$default(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final boolean zDWsfFRp(NUIvmoc.RFQ3AA8 rfq3aa8, Object obj) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        if (rfq3aa8 == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc.RFQ3AA8)) {
            return false;
        }
        NUIvmoc.RFQ3AA8 rfq3aa9 = (NUIvmoc.RFQ3AA8) obj;
        if (Intrinsics.areEqual(rfq3aa8.eszJ2B0a, rfq3aa9.eszJ2B0a) && Intrinsics.areEqual(rfq3aa8.aXYSYCVY, rfq3aa9.aXYSYCVY) && Intrinsics.areEqual(rfq3aa8.eLbhX59K, rfq3aa9.eLbhX59K) && Intrinsics.areEqual(rfq3aa8.zDWsfFRp, rfq3aa9.zDWsfFRp)) {
            return Intrinsics.areEqual(rfq3aa8.ivfTYNl, rfq3aa9.ivfTYNl);
        }
        return false;
    }

    public static final int zPJpxWz(NUIvmoc.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        return ((((((StringsKt.startsWith$default(lNd998w.eszJ2B0a, "index_", false, 2, (Object) null) ? -1184239155 : lNd998w.eszJ2B0a.hashCode()) * 31) + (lNd998w.aXYSYCVY ? 1 : 0)) * 31) + lNd998w.eLbhX59K.hashCode()) * 31) + lNd998w.zDWsfFRp.hashCode();
    }
}
