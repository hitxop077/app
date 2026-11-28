package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final LNd998w eszJ2B0a = new LNd998w("", null, null, 6, null);

    public static final LNd998w dUI84() {
        return eszJ2B0a;
    }

    public static final List oZ7qYn(List list, int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("start (" + i10 + ") should be less than or equal to end (" + i11 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) obj;
            if (q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            LNd998w.RFQ3AA8 rfq3aa9 = (LNd998w.RFQ3AA8) arrayList.get(i13);
            arrayList2.add(new LNd998w.RFQ3AA8(rfq3aa9.ivfTYNl(), Math.max(i10, rfq3aa9.osx7Pl0E()) - i10, Math.min(i11, rfq3aa9.zDWsfFRp()) - i10, rfq3aa9.dUI84()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final boolean osx7Pl0E(int i10, int i11, int i12, int i13) {
        if (i10 <= i12 && i13 <= i11) {
            if (i11 == i13) {
                if ((i12 == i13) == (i10 == i11)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean q1ORKN(int i10, int i11, int i12, int i13) {
        return Math.max(i10, i12) < Math.min(i11, i13) || osx7Pl0E(i10, i11, i12, i13) || osx7Pl0E(i12, i13, i10, i11);
    }

    public static final List qLLw0g(LNd998w lNd998w, int i10, int i11) {
        List listOZ7qYn;
        if (i10 == i11 || (listOZ7qYn = lNd998w.oZ7qYn()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= lNd998w.qLLw0g().length()) {
            return listOZ7qYn;
        }
        ArrayList arrayList = new ArrayList(listOZ7qYn.size());
        int size = listOZ7qYn.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = listOZ7qYn.get(i12);
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) obj;
            if (q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            LNd998w.RFQ3AA8 rfq3aa9 = (LNd998w.RFQ3AA8) arrayList.get(i13);
            arrayList2.add(new LNd998w.RFQ3AA8(rfq3aa9.ivfTYNl(), RangesKt.coerceIn(rfq3aa9.osx7Pl0E(), i10, i11) - i10, RangesKt.coerceIn(rfq3aa9.zDWsfFRp(), i10, i11) - i10));
        }
        return arrayList2;
    }

    public static final List rjljd6i(LNd998w lNd998w, int i10, int i11) {
        List listAXYSYCVY;
        if (i10 == i11 || (listAXYSYCVY = lNd998w.aXYSYCVY()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= lNd998w.qLLw0g().length()) {
            return listAXYSYCVY;
        }
        ArrayList arrayList = new ArrayList(listAXYSYCVY.size());
        int size = listAXYSYCVY.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = listAXYSYCVY.get(i12);
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) obj;
            if (q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            LNd998w.RFQ3AA8 rfq3aa9 = (LNd998w.RFQ3AA8) arrayList.get(i13);
            arrayList2.add(new LNd998w.RFQ3AA8(rfq3aa9.ivfTYNl(), RangesKt.coerceIn(rfq3aa9.osx7Pl0E(), i10, i11) - i10, RangesKt.coerceIn(rfq3aa9.zDWsfFRp(), i10, i11) - i10, rfq3aa9.dUI84()));
        }
        return arrayList2;
    }

    public static final List uTIfLNK0(LNd998w lNd998w, LksRT6 lksRT6) {
        int length = lNd998w.qLLw0g().length();
        List listOsx7Pl0E = lNd998w.osx7Pl0E();
        if (listOsx7Pl0E == null) {
            listOsx7Pl0E = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = listOsx7Pl0E.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) listOsx7Pl0E.get(i10);
            LksRT6 lksRT7 = (LksRT6) rfq3aa8.eszJ2B0a();
            int iAXYSYCVY = rfq3aa8.aXYSYCVY();
            int iELbhX59K = rfq3aa8.eLbhX59K();
            if (iAXYSYCVY != i11) {
                arrayList.add(new LNd998w.RFQ3AA8(lksRT6, i11, iAXYSYCVY));
            }
            arrayList.add(new LNd998w.RFQ3AA8(lksRT6.q1ORKN(lksRT7), iAXYSYCVY, iELbhX59K));
            i10++;
            i11 = iELbhX59K;
        }
        if (i11 != length) {
            arrayList.add(new LNd998w.RFQ3AA8(lksRT6, i11, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new LNd998w.RFQ3AA8(lksRT6, 0, 0));
        }
        return arrayList;
    }

    public static final LNd998w uYRSwDm(LNd998w lNd998w, int i10, int i11) {
        String strSubstring;
        if (i10 != i11) {
            strSubstring = lNd998w.qLLw0g().substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        return new LNd998w(strSubstring, qLLw0g(lNd998w, i10, i11), null, null, 12, null);
    }

    public static final List zPJpxWz(LNd998w lNd998w, int i10, int i11) {
        List listOsx7Pl0E;
        if (i10 == i11 || (listOsx7Pl0E = lNd998w.osx7Pl0E()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= lNd998w.qLLw0g().length()) {
            return listOsx7Pl0E;
        }
        ArrayList arrayList = new ArrayList(listOsx7Pl0E.size());
        int size = listOsx7Pl0E.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = listOsx7Pl0E.get(i12);
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) obj;
            if (q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            LNd998w.RFQ3AA8 rfq3aa9 = (LNd998w.RFQ3AA8) arrayList.get(i13);
            arrayList2.add(new LNd998w.RFQ3AA8(rfq3aa9.ivfTYNl(), RangesKt.coerceIn(rfq3aa9.osx7Pl0E(), i10, i11) - i10, RangesKt.coerceIn(rfq3aa9.zDWsfFRp(), i10, i11) - i10));
        }
        return arrayList2;
    }
}
