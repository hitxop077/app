package p356li;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;
import net.one97.paytm.passbook.uthlisting.spendbar.model.SpendBarSegment;
import net.one97.paytm.passbook.uthlisting.spendbar.model.SpendCategoryEntry;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: li.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1548MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Double.valueOf(((SpendCategoryEntry) obj2).getAmount()), Double.valueOf(((SpendCategoryEntry) obj).getAmount()));
        }
    }

    public final float aXYSYCVY(double d10, double d11) {
        if (d11 <= 0.0d) {
            return 0.0f;
        }
        return RangesKt.coerceIn((float) (d10 / d11), 0.0f, 1.0f);
    }

    public final MonthlySpendBar eszJ2B0a(List categories, boolean z10, boolean z11, String othersLabel) {
        List listBuild;
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(othersLabel, "othersLabel");
        if (!z10 || !z11) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : categories) {
            if (((SpendCategoryEntry) obj).getAmount() > 0.0d) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new C1548MY3jR());
        if (listSortedWith.isEmpty()) {
            return null;
        }
        List list = listSortedWith;
        Iterator it2 = list.iterator();
        double amount = 0.0d;
        while (it2.hasNext()) {
            amount += ((SpendCategoryEntry) it2.next()).getAmount();
        }
        if (amount <= 0.0d) {
            return null;
        }
        int i10 = 0;
        if (listSortedWith.size() < 5) {
            listBuild = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it3 = list.iterator();
            while (true) {
                int i11 = i10;
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                i10 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendCategoryEntry spendCategoryEntry = (SpendCategoryEntry) next;
                listBuild.add(new SpendBarSegment(spendCategoryEntry.getLabel(), spendCategoryEntry.getAmount(), eszJ2B0a.aXYSYCVY(spendCategoryEntry.getAmount(), amount), i11, false, 16, null));
            }
        } else {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            int i12 = 0;
            for (Object obj2 : CollectionsKt.take(list, 3)) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendCategoryEntry spendCategoryEntry2 = (SpendCategoryEntry) obj2;
                listCreateListBuilder.add(new SpendBarSegment(spendCategoryEntry2.getLabel(), spendCategoryEntry2.getAmount(), eszJ2B0a.aXYSYCVY(spendCategoryEntry2.getAmount(), amount), i12, false, 16, null));
                i12 = i13;
            }
            Iterator it4 = CollectionsKt.drop(list, 3).iterator();
            double amount2 = 0.0d;
            while (it4.hasNext()) {
                amount2 += ((SpendCategoryEntry) it4.next()).getAmount();
            }
            listCreateListBuilder.add(new SpendBarSegment(othersLabel, amount2, eszJ2B0a.aXYSYCVY(amount2, amount), 3, true));
            listBuild = CollectionsKt.build(listCreateListBuilder);
        }
        return new MonthlySpendBar(amount, listBuild);
    }
}
