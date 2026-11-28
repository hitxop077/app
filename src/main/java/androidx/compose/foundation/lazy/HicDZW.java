package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final AXWzg4r eszJ2B0a(List list, JmXmcSi jmXmcSi, List list2, int i10, int i11, int i12) {
        int index = ((AXWzg4r) CollectionsKt.first(list)).getIndex();
        int size = list2.size();
        int iIntValue = -1;
        int iIntValue2 = -1;
        int i13 = 0;
        while (i13 < size && ((Number) list2.get(i13)).intValue() <= index) {
            iIntValue2 = ((Number) list2.get(i13)).intValue();
            i13++;
            iIntValue = ((Number) ((i13 < 0 || i13 > CollectionsKt.getLastIndex(list2)) ? -1 : list2.get(i13))).intValue();
        }
        int size2 = list.size();
        int iEszJ2B0a = Integer.MIN_VALUE;
        int iEszJ2B0a2 = Integer.MIN_VALUE;
        int i14 = -1;
        for (int i15 = 0; i15 < size2; i15++) {
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(i15);
            if (aXWzg4r.getIndex() == iIntValue2) {
                iEszJ2B0a = aXWzg4r.eszJ2B0a();
                i14 = i15;
            } else if (aXWzg4r.getIndex() == iIntValue) {
                iEszJ2B0a2 = aXWzg4r.eszJ2B0a();
            }
        }
        if (iIntValue2 == -1) {
            return null;
        }
        AXWzg4r aXWzg4rIvfTYNl = JmXmcSi.ivfTYNl(jmXmcSi, iIntValue2, 0L, 2, null);
        aXWzg4rIvfTYNl.ivfTYNl(true);
        int iMax = iEszJ2B0a != Integer.MIN_VALUE ? Math.max(-i10, iEszJ2B0a) : -i10;
        if (iEszJ2B0a2 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, iEszJ2B0a2 - aXWzg4rIvfTYNl.aXYSYCVY());
        }
        aXWzg4rIvfTYNl.rtsRj(iMax, i11, i12);
        if (i14 != -1) {
            list.set(i14, aXWzg4rIvfTYNl);
            return aXWzg4rIvfTYNl;
        }
        list.add(0, aXWzg4rIvfTYNl);
        return aXWzg4rIvfTYNl;
    }
}
