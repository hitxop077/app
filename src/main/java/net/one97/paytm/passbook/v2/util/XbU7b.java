package net.one97.paytm.passbook.v2.util;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public static final Map aXYSYCVY;
    public static final int eLbhX59K;
    public static final XbU7b eszJ2B0a = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) XbU7b.aXYSYCVY.get(((Instrument) obj).getCardType());
            int iIntValue = IntCompanionObject.MAX_VALUE;
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
            Integer num2 = (Integer) XbU7b.aXYSYCVY.get(((Instrument) obj2).getCardType());
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue));
        }
    }

    static {
        Iterable<IndexedValue> iterableWithIndex = ArraysKt.withIndex(Lx1jI.eszJ2B0a.aXYSYCVY());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to((String) indexedValue.component2(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        aXYSYCVY = linkedHashMap;
        eLbhX59K = 8;
    }

    public final List aXYSYCVY(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() > 1) {
            try {
                return CollectionsKt.sortedWith(list, new MY3jR());
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        return list;
    }
}
