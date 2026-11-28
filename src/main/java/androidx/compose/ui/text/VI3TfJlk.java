package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final List aXYSYCVY(List list, int i10, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) obj;
            if (N1vNRFSd.q1ORKN(i10, i11, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            LNd998w.RFQ3AA8 rfq3aa9 = (LNd998w.RFQ3AA8) arrayList.get(i13);
            if (i10 > rfq3aa9.osx7Pl0E() || rfq3aa9.zDWsfFRp() > i11) {
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
            }
            arrayList2.add(new LNd998w.RFQ3AA8(rfq3aa9.ivfTYNl(), rfq3aa9.osx7Pl0E() - i10, rfq3aa9.zDWsfFRp() - i10));
        }
        return arrayList2;
    }
}
