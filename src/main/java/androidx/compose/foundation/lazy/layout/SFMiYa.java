package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final List eszJ2B0a(JmXmcSi jmXmcSi, EY5bX eY5bX, JQAVH jqavh) {
        if (!jqavh.zDWsfFRp() && eY5bX.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        IntRange intRange = jqavh.zDWsfFRp() ? new IntRange(jqavh.eLbhX59K(), Math.min(jqavh.aXYSYCVY(), jmXmcSi.getItemCount() - 1)) : IntRange.INSTANCE.getEMPTY();
        int size = eY5bX.size();
        for (int i10 = 0; i10 < size; i10++) {
            EY5bX.MY3jR mY3jR = (EY5bX.MY3jR) eY5bX.get(i10);
            int iEszJ2B0a = Jg4Z0Io9.eszJ2B0a(jmXmcSi, mY3jR.getKey(), mY3jR.getIndex());
            int first = intRange.getFirst();
            if ((iEszJ2B0a > intRange.getLast() || first > iEszJ2B0a) && iEszJ2B0a >= 0 && iEszJ2B0a < jmXmcSi.getItemCount()) {
                arrayList.add(Integer.valueOf(iEszJ2B0a));
            }
        }
        int first2 = intRange.getFirst();
        int last = intRange.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
