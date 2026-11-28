package p262ih;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        public final /* synthetic */ List njNibPNp;

        public AAnYcst(List list) {
            this.njNibPNp = list;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iIntValue = ((Number) obj2).intValue();
            Double dValueOf = Double.valueOf(((Number) this.njNibPNp.get(iIntValue)).doubleValue() - Math.floor(((Number) this.njNibPNp.get(iIntValue)).doubleValue()));
            int iIntValue2 = ((Number) obj).intValue();
            return ComparisonsKt.compareValues(dValueOf, Double.valueOf(((Number) this.njNibPNp.get(iIntValue2)).doubleValue() - Math.floor(((Number) this.njNibPNp.get(iIntValue2)).doubleValue())));
        }
    }

    /* JADX INFO: renamed from: ih.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1413MY3jR implements Comparator {
        public final /* synthetic */ List njNibPNp;

        public C1413MY3jR(List list) {
            this.njNibPNp = list;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iIntValue = ((Number) obj2).intValue();
            Double dValueOf = Double.valueOf(((Number) this.njNibPNp.get(iIntValue)).doubleValue() - Math.floor(((Number) this.njNibPNp.get(iIntValue)).doubleValue()));
            int iIntValue2 = ((Number) obj).intValue();
            return ComparisonsKt.compareValues(dValueOf, Double.valueOf(((Number) this.njNibPNp.get(iIntValue2)).doubleValue() - Math.floor(((Number) this.njNibPNp.get(iIntValue2)).doubleValue())));
        }
    }

    public final int aXYSYCVY(double d10) {
        return MathKt.roundToInt(d10);
    }

    public final List eLbhX59K(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf((long) Math.floor(((Number) it2.next()).doubleValue())));
        }
        int iRoundToLong = (int) (MathKt.roundToLong(CollectionsKt.sumOfDouble(list)) - CollectionsKt.sumOfLong(arrayList));
        List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.getIndices(values), new AAnYcst(values));
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        int i10 = 0;
        int i11 = 0;
        while (iRoundToLong > 0 && !listSortedWith.isEmpty()) {
            int iIntValue = ((Number) listSortedWith.get(i11 % listSortedWith.size())).intValue();
            mutableList.set(iIntValue, Long.valueOf(((Number) mutableList.get(iIntValue)).longValue() + 1));
            iRoundToLong--;
            i11++;
        }
        List listReversed = CollectionsKt.reversed(listSortedWith);
        while (iRoundToLong < 0 && !listReversed.isEmpty()) {
            int iIntValue2 = ((Number) listReversed.get(i10 % listReversed.size())).intValue();
            mutableList.set(iIntValue2, Long.valueOf(((Number) mutableList.get(iIntValue2)).longValue() - 1));
            iRoundToLong++;
            i10++;
        }
        List list2 = mutableList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Integer.valueOf((int) ((Number) it3.next()).longValue()));
        }
        return arrayList2;
    }

    public final List eszJ2B0a(List values, double d10) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int i10 = 0;
        if (d10 <= 0.0d) {
            int size = values.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(0);
            }
            return arrayList;
        }
        List list = values;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf((((Number) it2.next()).doubleValue() / d10) * 100.0d));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Integer.valueOf((int) Math.floor(((Number) it3.next()).doubleValue())));
        }
        int iSumOfInt = 100 - CollectionsKt.sumOfInt(arrayList3);
        List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.getIndices(values), new C1413MY3jR(arrayList2));
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
        while (iSumOfInt > 0 && !listSortedWith.isEmpty()) {
            int iIntValue = ((Number) listSortedWith.get(i10 % listSortedWith.size())).intValue();
            mutableList.set(iIntValue, Integer.valueOf(((Number) mutableList.get(iIntValue)).intValue() + 1));
            iSumOfInt--;
            i10++;
        }
        return mutableList;
    }
}
