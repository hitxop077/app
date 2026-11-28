package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements CharSequence {
    public final List gmzPK;
    public final String njNibPNp;
    public final List vo5p9AUA;
    public final List zYD7SXW6;
    public static final AAnYcst xINpNt2d = new AAnYcst(null);
    public static final androidx.compose.runtime.saveable.JQAVH fdmP9GD = ZKBAd.oZ7qYn();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.text.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0539LNd998w implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((RFQ3AA8) obj).osx7Pl0E()), Integer.valueOf(((RFQ3AA8) obj2).osx7Pl0E()));
        }
    }

    public LNd998w(String str, List list, List list2, List list3) {
        List listSortedWith;
        this.njNibPNp = str;
        this.vo5p9AUA = list;
        this.gmzPK = list2;
        this.zYD7SXW6 = list3;
        if (list2 == null || (listSortedWith = CollectionsKt.sortedWith(list2, new C0539LNd998w())) == null) {
            return;
        }
        int size = listSortedWith.size();
        int iZDWsfFRp = -1;
        for (int i10 = 0; i10 < size; i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) listSortedWith.get(i10);
            if (rfq3aa8.osx7Pl0E() < iZDWsfFRp) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (rfq3aa8.zDWsfFRp() > this.njNibPNp.length()) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + rfq3aa8.osx7Pl0E() + ", " + rfq3aa8.zDWsfFRp() + ") is out of boundary").toString());
            }
            iZDWsfFRp = rfq3aa8.zDWsfFRp();
        }
    }

    public final List aXYSYCVY() {
        return this.zYD7SXW6;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return eszJ2B0a(i10);
    }

    public final List dUI84() {
        List list = this.vo5p9AUA;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public int eLbhX59K() {
        return this.njNibPNp.length();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.njNibPNp, lNd998w.njNibPNp) && Intrinsics.areEqual(this.vo5p9AUA, lNd998w.vo5p9AUA) && Intrinsics.areEqual(this.gmzPK, lNd998w.gmzPK) && Intrinsics.areEqual(this.zYD7SXW6, lNd998w.zYD7SXW6);
    }

    public char eszJ2B0a(int i10) {
        return this.njNibPNp.charAt(i10);
    }

    public int hashCode() {
        int iHashCode = this.njNibPNp.hashCode() * 31;
        List list = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.gmzPK;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.zYD7SXW6;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final List ivfTYNl() {
        List list = this.gmzPK;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public LNd998w subSequence(int i10, int i11) {
        if (i10 <= i11) {
            if (i10 == 0 && i11 == this.njNibPNp.length()) {
                return this;
            }
            String strSubstring = this.njNibPNp.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new LNd998w(strSubstring, N1vNRFSd.oZ7qYn(this.vo5p9AUA, i10, i11), N1vNRFSd.oZ7qYn(this.gmzPK, i10, i11), N1vNRFSd.oZ7qYn(this.zYD7SXW6, i10, i11));
        }
        throw new IllegalArgumentException(("start (" + i10 + ") should be less or equal to end (" + i11 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return eLbhX59K();
    }

    public final boolean mTWLV(String str, int i10, int i11) {
        List list = this.zYD7SXW6;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i12);
                if ((rfq3aa8.ivfTYNl() instanceof String) && Intrinsics.areEqual(str, rfq3aa8.dUI84()) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List oZ7qYn() {
        return this.vo5p9AUA;
    }

    public final List osx7Pl0E() {
        return this.gmzPK;
    }

    public final List q1ORKN(int i10, int i11) {
        List listEmptyList;
        List list = this.zYD7SXW6;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if ((rfq3aa8.ivfTYNl() instanceof AL02fFI) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listEmptyList;
    }

    public final String qLLw0g() {
        return this.njNibPNp;
    }

    public final LNd998w rJCQt16(LNd998w lNd998w) {
        MY3jR mY3jR = new MY3jR(this);
        mY3jR.oZ7qYn(lNd998w);
        return mY3jR.rJCQt16();
    }

    public final List rjljd6i(int i10, int i11) {
        List listEmptyList;
        List list = this.zYD7SXW6;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if ((rfq3aa8.ivfTYNl() instanceof String) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    public final LNd998w rtsRj(long j10) {
        return subSequence(Kuh1mAB7.q1ORKN(j10), Kuh1mAB7.qLLw0g(j10));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.njNibPNp;
    }

    public final List uTIfLNK0(int i10, int i11) {
        List listEmptyList;
        List list = this.zYD7SXW6;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if ((rfq3aa8.ivfTYNl() instanceof VX4rr) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listEmptyList;
    }

    public final boolean uYRSwDm(LNd998w lNd998w) {
        return Intrinsics.areEqual(this.zYD7SXW6, lNd998w.zYD7SXW6);
    }

    public final boolean yxejkub(int i10, int i11) {
        List list = this.zYD7SXW6;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i12);
                if ((rfq3aa8.ivfTYNl() instanceof Bv3FS) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final List zDWsfFRp(int i10, int i11) {
        List listEmptyList;
        List list = this.zYD7SXW6;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if ((rfq3aa8.ivfTYNl() instanceof Bv3FS) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listEmptyList;
    }

    public final List zPJpxWz(String str, int i10, int i11) {
        List listEmptyList;
        List list = this.zYD7SXW6;
        if (list != null) {
            listEmptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if ((rfq3aa8.ivfTYNl() instanceof String) && Intrinsics.areEqual(str, rfq3aa8.dUI84()) && N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                    listEmptyList.add(obj);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listEmptyList;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final Object eszJ2B0a;
        public final String zDWsfFRp;

        public RFQ3AA8(Object obj, int i10, int i11, String str) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = str;
            if (i10 > i11) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String dUI84() {
            return this.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
        }

        public final Object ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final int osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "Range(item=" + this.eszJ2B0a + ", start=" + this.aXYSYCVY + ", end=" + this.eLbhX59K + ", tag=" + this.zDWsfFRp + ')';
        }

        public final int zDWsfFRp() {
            return this.eLbhX59K;
        }

        public RFQ3AA8(Object obj, int i10, int i11) {
            this(obj, i10, i11, "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Appendable {
        public final List gmzPK;
        public final StringBuilder njNibPNp;
        public final List vo5p9AUA;
        public final List xINpNt2d;
        public final List zYD7SXW6;

        public MY3jR(int i10) {
            this.njNibPNp = new StringBuilder(i10);
            this.vo5p9AUA = new ArrayList();
            this.gmzPK = new ArrayList();
            this.zYD7SXW6 = new ArrayList();
            this.xINpNt2d = new ArrayList();
        }

        public final void aXYSYCVY(String str, String str2, int i10, int i11) {
            this.zYD7SXW6.add(new C0540MY3jR(str2, i10, i11, str));
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public MY3jR append(CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof LNd998w) {
                rjljd6i((LNd998w) charSequence, i10, i11);
                return this;
            }
            this.njNibPNp.append(charSequence, i10, i11);
            return this;
        }

        public final void eLbhX59K(LksRT6 lksRT6, int i10, int i11) {
            this.gmzPK.add(new C0540MY3jR(lksRT6, i10, i11, null, 8, null));
        }

        public final void eszJ2B0a(Bv3FS.AAnYcst aAnYcst, int i10, int i11) {
            this.zYD7SXW6.add(new C0540MY3jR(aAnYcst, i10, i11, null, 8, null));
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public MY3jR append(char c10) {
            this.njNibPNp.append(c10);
            return this;
        }

        public final int mTWLV(EY5bX eY5bX) {
            C0540MY3jR c0540MY3jR = new C0540MY3jR(eY5bX, this.njNibPNp.length(), 0, null, 12, null);
            this.xINpNt2d.add(c0540MY3jR);
            this.vo5p9AUA.add(c0540MY3jR);
            return this.xINpNt2d.size() - 1;
        }

        public final void oZ7qYn(LNd998w lNd998w) {
            int length = this.njNibPNp.length();
            this.njNibPNp.append(lNd998w.qLLw0g());
            List listOZ7qYn = lNd998w.oZ7qYn();
            if (listOZ7qYn != null) {
                int size = listOZ7qYn.size();
                for (int i10 = 0; i10 < size; i10++) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) listOZ7qYn.get(i10);
                    zDWsfFRp((EY5bX) rfq3aa8.ivfTYNl(), rfq3aa8.osx7Pl0E() + length, rfq3aa8.zDWsfFRp() + length);
                }
            }
            List listOsx7Pl0E = lNd998w.osx7Pl0E();
            if (listOsx7Pl0E != null) {
                int size2 = listOsx7Pl0E.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) listOsx7Pl0E.get(i11);
                    eLbhX59K((LksRT6) rfq3aa9.ivfTYNl(), rfq3aa9.osx7Pl0E() + length, rfq3aa9.zDWsfFRp() + length);
                }
            }
            List listAXYSYCVY = lNd998w.aXYSYCVY();
            if (listAXYSYCVY != null) {
                int size3 = listAXYSYCVY.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    RFQ3AA8 rfq3aa10 = (RFQ3AA8) listAXYSYCVY.get(i12);
                    this.zYD7SXW6.add(new C0540MY3jR(rfq3aa10.ivfTYNl(), rfq3aa10.osx7Pl0E() + length, rfq3aa10.zDWsfFRp() + length, rfq3aa10.dUI84()));
                }
            }
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public MY3jR append(CharSequence charSequence) {
            if (charSequence instanceof LNd998w) {
                oZ7qYn((LNd998w) charSequence);
                return this;
            }
            this.njNibPNp.append(charSequence);
            return this;
        }

        public final void q1ORKN() {
            if (this.xINpNt2d.isEmpty()) {
                throw new IllegalStateException("Nothing to pop.");
            }
            List list = this.xINpNt2d;
            ((C0540MY3jR) list.remove(list.size() - 1)).eszJ2B0a(this.njNibPNp.length());
        }

        public final int qLLw0g() {
            return this.njNibPNp.length();
        }

        public final LNd998w rJCQt16() {
            String string = this.njNibPNp.toString();
            List list = this.vo5p9AUA;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((C0540MY3jR) list.get(i10)).aXYSYCVY(this.njNibPNp.length()));
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            List list2 = this.gmzPK;
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(((C0540MY3jR) list2.get(i11)).aXYSYCVY(this.njNibPNp.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            List list3 = this.zYD7SXW6;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList3.add(((C0540MY3jR) list3.get(i12)).aXYSYCVY(this.njNibPNp.length()));
            }
            return new LNd998w(string, arrayList, arrayList2, arrayList3.isEmpty() ? null : arrayList3);
        }

        public final void rjljd6i(LNd998w lNd998w, int i10, int i11) {
            int length = this.njNibPNp.length();
            this.njNibPNp.append((CharSequence) lNd998w.qLLw0g(), i10, i11);
            List listQLLw0g = N1vNRFSd.qLLw0g(lNd998w, i10, i11);
            if (listQLLw0g != null) {
                int size = listQLLw0g.size();
                for (int i12 = 0; i12 < size; i12++) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) listQLLw0g.get(i12);
                    zDWsfFRp((EY5bX) rfq3aa8.ivfTYNl(), rfq3aa8.osx7Pl0E() + length, rfq3aa8.zDWsfFRp() + length);
                }
            }
            List listZPJpxWz = N1vNRFSd.zPJpxWz(lNd998w, i10, i11);
            if (listZPJpxWz != null) {
                int size2 = listZPJpxWz.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) listZPJpxWz.get(i13);
                    eLbhX59K((LksRT6) rfq3aa9.ivfTYNl(), rfq3aa9.osx7Pl0E() + length, rfq3aa9.zDWsfFRp() + length);
                }
            }
            List listRjljd6i = N1vNRFSd.rjljd6i(lNd998w, i10, i11);
            if (listRjljd6i != null) {
                int size3 = listRjljd6i.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    RFQ3AA8 rfq3aa10 = (RFQ3AA8) listRjljd6i.get(i14);
                    this.zYD7SXW6.add(new C0540MY3jR(rfq3aa10.ivfTYNl(), rfq3aa10.osx7Pl0E() + length, rfq3aa10.zDWsfFRp() + length, rfq3aa10.dUI84()));
                }
            }
        }

        public final void uTIfLNK0(int i10) {
            if (i10 < this.xINpNt2d.size()) {
                while (this.xINpNt2d.size() - 1 >= i10) {
                    q1ORKN();
                }
            } else {
                throw new IllegalStateException((i10 + " should be less than " + this.xINpNt2d.size()).toString());
            }
        }

        public final int uYRSwDm(Bv3FS bv3FS) {
            C0540MY3jR c0540MY3jR = new C0540MY3jR(bv3FS, this.njNibPNp.length(), 0, null, 12, null);
            this.xINpNt2d.add(c0540MY3jR);
            this.zYD7SXW6.add(c0540MY3jR);
            return this.xINpNt2d.size() - 1;
        }

        public final int yxejkub(String str, String str2) {
            C0540MY3jR c0540MY3jR = new C0540MY3jR(str2, this.njNibPNp.length(), 0, str, 4, null);
            this.xINpNt2d.add(c0540MY3jR);
            this.zYD7SXW6.add(c0540MY3jR);
            return this.xINpNt2d.size() - 1;
        }

        public final void zDWsfFRp(EY5bX eY5bX, int i10, int i11) {
            this.vo5p9AUA.add(new C0540MY3jR(eY5bX, i10, i11, null, 8, null));
        }

        public final void zPJpxWz(String str) {
            this.njNibPNp.append(str);
        }

        /* JADX INFO: renamed from: androidx.compose.ui.text.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0540MY3jR {
            public final int aXYSYCVY;
            public int eLbhX59K;
            public final Object eszJ2B0a;
            public final String zDWsfFRp;

            public C0540MY3jR(Object obj, int i10, int i11, String str) {
                this.eszJ2B0a = obj;
                this.aXYSYCVY = i10;
                this.eLbhX59K = i11;
                this.zDWsfFRp = str;
            }

            public final RFQ3AA8 aXYSYCVY(int i10) {
                int i11 = this.eLbhX59K;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (i10 != Integer.MIN_VALUE) {
                    return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, i10, this.zDWsfFRp);
                }
                throw new IllegalStateException("Item.end should be set first");
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0540MY3jR)) {
                    return false;
                }
                C0540MY3jR c0540MY3jR = (C0540MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c0540MY3jR.eszJ2B0a) && this.aXYSYCVY == c0540MY3jR.aXYSYCVY && this.eLbhX59K == c0540MY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, c0540MY3jR.zDWsfFRp);
            }

            public final void eszJ2B0a(int i10) {
                this.eLbhX59K = i10;
            }

            public int hashCode() {
                Object obj = this.eszJ2B0a;
                return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode();
            }

            public String toString() {
                return "MutableRange(item=" + this.eszJ2B0a + ", start=" + this.aXYSYCVY + ", end=" + this.eLbhX59K + ", tag=" + this.zDWsfFRp + ')';
            }

            public /* synthetic */ C0540MY3jR(Object obj, int i10, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i10, (i12 & 4) != 0 ? Integer.MIN_VALUE : i11, (i12 & 8) != 0 ? "" : str);
            }
        }

        public /* synthetic */ MY3jR(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public MY3jR(String str) {
            this(0, 1, null);
            zPJpxWz(str);
        }

        public MY3jR(LNd998w lNd998w) {
            this(0, 1, null);
            oZ7qYn(lNd998w);
        }
    }

    public /* synthetic */ LNd998w(String str, List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2, (i10 & 8) != 0 ? null : list3);
    }

    public /* synthetic */ LNd998w(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LNd998w(String str, List list, List list2) {
        List list3 = list;
        List list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }
}
