package net.one97.paytm.passbook.consolidatedtags.domain.usecase;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.GTMLoader;
import p170fh.UserTagAmountSummary;
import p170fh.UserTagSummary;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        public AAnYcst() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Double.valueOf(N1vNRFSd.this.dUI84((UserTagSummary) obj2)), Double.valueOf(N1vNRFSd.this.dUI84((UserTagSummary) obj)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return GTMLoader.eszJ2B0a.rxiMtKDl();
        }

        public final boolean eLbhX59K(String str) {
            return Intrinsics.areEqual(str != null ? StringsKt.trim((CharSequence) str).toString() : null, eszJ2B0a());
        }

        public final String eszJ2B0a() {
            return GTMLoader.eszJ2B0a.elpzZmY();
        }

        public final boolean zDWsfFRp(String str) {
            return Intrinsics.areEqual(str != null ? StringsKt.trim((CharSequence) str).toString() : null, aXYSYCVY());
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        public RFQ3AA8() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Double.valueOf(N1vNRFSd.this.osx7Pl0E((UserTagSummary) obj2)), Double.valueOf(N1vNRFSd.this.osx7Pl0E((UserTagSummary) obj)));
        }
    }

    public final double dUI84(UserTagSummary userTagSummary) {
        Double doubleOrNull;
        String spentAmt = userTagSummary.getSpentAmt();
        if (spentAmt == null || (doubleOrNull = StringsKt.toDoubleOrNull(spentAmt)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public final List eLbhX59K(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).doubleValue() > 0.0d) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List listTake = CollectionsKt.take(arrayList, 7);
        List listDrop = CollectionsKt.drop(arrayList, 7);
        List mutableList = CollectionsKt.toMutableList((Collection) listTake);
        List list2 = listDrop;
        if (!list2.isEmpty()) {
            mutableList.add(Double.valueOf(CollectionsKt.sumOfDouble(listDrop)));
        }
        List listEszJ2B0a = p262ih.MY3jR.eszJ2B0a.eszJ2B0a(mutableList, CollectionsKt.sumOfDouble(mutableList));
        IntRange indices = CollectionsKt.getIndices(mutableList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it2 = indices.iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            arrayList2.add(new net.one97.paytm.passbook.consolidatedtags.domain.usecase.AAnYcst((list2.isEmpty() || iNextInt != CollectionsKt.getLastIndex(mutableList)) ? iNextInt : 7, ((Number) ((iNextInt < 0 || iNextInt >= listEszJ2B0a.size()) ? 0 : listEszJ2B0a.get(iNextInt))).intValue()));
        }
        return arrayList2;
    }

    public final XbU7b ivfTYNl(List userTagsSummary, UserTagAmountSummary userTagAmountSummary) {
        Object next;
        String strAXYSYCVY;
        double dDoubleValue;
        double dDoubleValue2;
        Object obj;
        int receivedTxnCount;
        Double totalReceivedAmt;
        Double totalSpentAmt;
        Double totalInvestedAmt;
        Intrinsics.checkNotNullParameter(userTagsSummary, "userTagsSummary");
        List list = userTagsSummary;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (eszJ2B0a.zDWsfFRp(((UserTagSummary) obj2).getTag())) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((UserTagSummary) it2.next()).getTag());
        }
        Set set = CollectionsKt.toSet(arrayList2);
        Iterator it3 = arrayList.iterator();
        double d10 = 0.0d;
        double dDoubleValue3 = 0.0d;
        while (it3.hasNext()) {
            dDoubleValue3 += dUI84((UserTagSummary) it3.next());
        }
        if (userTagAmountSummary != null && (totalInvestedAmt = userTagAmountSummary.getTotalInvestedAmt()) != null) {
            dDoubleValue3 = totalInvestedAmt.doubleValue();
        }
        Iterator it4 = arrayList.iterator();
        double dOsx7Pl0E = 0.0d;
        while (it4.hasNext()) {
            dOsx7Pl0E += osx7Pl0E((UserTagSummary) it4.next());
        }
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                double dDUI84 = dUI84((UserTagSummary) next);
                while (true) {
                    Object next2 = it5.next();
                    Iterator it6 = it5;
                    double dDUI85 = dUI84((UserTagSummary) next2);
                    if (Double.compare(dDUI84, dDUI85) < 0) {
                        dDUI84 = dDUI85;
                        next = next2;
                    }
                    if (!it6.hasNext()) {
                        break;
                    }
                    it5 = it6;
                }
            }
        } else {
            next = null;
        }
        UserTagSummary userTagSummary = (UserTagSummary) next;
        if (userTagSummary == null || (strAXYSYCVY = userTagSummary.getTag()) == null) {
            strAXYSYCVY = eszJ2B0a.aXYSYCVY();
        }
        String str = strAXYSYCVY;
        if (userTagAmountSummary == null || (totalSpentAmt = userTagAmountSummary.getTotalSpentAmt()) == null) {
            Iterator it7 = list.iterator();
            double dDUI86 = 0.0d;
            while (it7.hasNext()) {
                dDUI86 += dUI84((UserTagSummary) it7.next());
            }
            dDoubleValue = dDUI86;
        } else {
            dDoubleValue = totalSpentAmt.doubleValue();
        }
        if (userTagAmountSummary == null || (totalReceivedAmt = userTagAmountSummary.getTotalReceivedAmt()) == null) {
            Iterator it8 = list.iterator();
            double dOsx7Pl0E2 = 0.0d;
            while (it8.hasNext()) {
                dOsx7Pl0E2 += osx7Pl0E((UserTagSummary) it8.next());
            }
            dDoubleValue2 = dOsx7Pl0E2;
        } else {
            dDoubleValue2 = totalReceivedAmt.doubleValue();
        }
        double dMax = Math.max(0.0d, dDoubleValue - dDoubleValue3);
        double dMax2 = Math.max(0.0d, dDoubleValue2 - dOsx7Pl0E);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            UserTagSummary userTagSummary2 = (UserTagSummary) obj3;
            double d11 = d10;
            if (!set.contains(userTagSummary2.getTag()) && dUI84(userTagSummary2) > d11) {
                arrayList3.add(obj3);
            }
            d10 = d11;
        }
        double d12 = d10;
        List listSortedWith = CollectionsKt.sortedWith(arrayList3, new AAnYcst());
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            UserTagSummary userTagSummary3 = (UserTagSummary) obj4;
            if (!set.contains(userTagSummary3.getTag()) && dUI84(userTagSummary3) <= d12 && osx7Pl0E(userTagSummary3) > d12) {
                arrayList4.add(obj4);
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList4, new RFQ3AA8());
        Iterator it9 = list.iterator();
        while (true) {
            if (!it9.hasNext()) {
                obj = null;
                break;
            }
            Object next3 = it9.next();
            UserTagSummary userTagSummary4 = (UserTagSummary) next3;
            if (eszJ2B0a.eLbhX59K(userTagSummary4.getTag()) && !set.contains(userTagSummary4.getTag()) && dUI84(userTagSummary4) == d12 && osx7Pl0E(userTagSummary4) == d12) {
                obj = next3;
                break;
            }
        }
        UserTagSummary userTagSummary5 = (UserTagSummary) obj;
        Iterator it10 = arrayList.iterator();
        double dOsx7Pl0E3 = d12;
        while (it10.hasNext()) {
            dOsx7Pl0E3 += osx7Pl0E((UserTagSummary) it10.next());
        }
        int i10 = (dDoubleValue3 > d12 || dOsx7Pl0E3 > d12) ? 1 : 0;
        if (dDoubleValue3 > d12) {
            dOsx7Pl0E3 = dDoubleValue3;
        }
        if (dDoubleValue3 > d12) {
            Iterator it11 = arrayList.iterator();
            receivedTxnCount = 0;
            while (it11.hasNext()) {
                receivedTxnCount += ((UserTagSummary) it11.next()).getSpentTxnCount();
            }
        } else {
            Iterator it12 = arrayList.iterator();
            receivedTxnCount = 0;
            while (it12.hasNext()) {
                receivedTxnCount += ((UserTagSummary) it12.next()).getReceivedTxnCount();
            }
        }
        int i11 = receivedTxnCount;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        p262ih.MY3jR mY3jR = p262ih.MY3jR.eszJ2B0a;
        List list2 = listSortedWith;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it13 = list2.iterator();
        while (it13.hasNext()) {
            arrayList5.add(Double.valueOf(dUI84((UserTagSummary) it13.next())));
        }
        List listELbhX59K = mY3jR.eLbhX59K(arrayList5);
        Iterator it14 = list2.iterator();
        int i12 = 0;
        while (it14.hasNext()) {
            Object next4 = it14.next();
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserTagSummary userTagSummary6 = (UserTagSummary) next4;
            Iterator it15 = it14;
            listCreateListBuilder.add(new LNd998w(userTagSummary6.getTag(), ((Number) ((i12 < 0 || i12 >= listELbhX59K.size()) ? 0 : listELbhX59K.get(i12))).intValue(), i12, net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT, userTagSummary6.getSpentTxnCount()));
            i12 = i13;
            it14 = it15;
        }
        if (userTagSummary5 != null) {
            listCreateListBuilder.add(new LNd998w(userTagSummary5.getTag(), 0, listSortedWith.size(), net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT, 0));
        }
        if (i10 != 0) {
            listCreateListBuilder.add(new LNd998w(str, p262ih.MY3jR.eszJ2B0a.aXYSYCVY(dOsx7Pl0E3), listSortedWith.size() + (userTagSummary5 != null ? 1 : 0), net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.INVESTMENT, i11));
        }
        p262ih.MY3jR mY3jR2 = p262ih.MY3jR.eszJ2B0a;
        List list3 = listSortedWith2;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it16 = list3.iterator();
        while (it16.hasNext()) {
            arrayList6.add(Double.valueOf(osx7Pl0E((UserTagSummary) it16.next())));
        }
        List listELbhX59K2 = mY3jR2.eLbhX59K(arrayList6);
        int size = listSortedWith.size() + (userTagSummary5 != null ? 1 : 0) + i10;
        int i14 = 0;
        for (Object obj5 : list3) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserTagSummary userTagSummary7 = (UserTagSummary) obj5;
            listCreateListBuilder.add(new LNd998w(userTagSummary7.getTag(), ((Number) ((i14 < 0 || i14 >= listELbhX59K2.size()) ? 0 : listELbhX59K2.get(i14))).intValue(), size + i14, net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.RECEIVED, userTagSummary7.getReceivedTxnCount()));
            i14 = i15;
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        p262ih.MY3jR mY3jR3 = p262ih.MY3jR.eszJ2B0a;
        int iAXYSYCVY = mY3jR3.aXYSYCVY(dMax);
        int iAXYSYCVY2 = mY3jR3.aXYSYCVY(dMax2);
        int iAXYSYCVY3 = mY3jR3.aXYSYCVY(dDoubleValue3);
        List list4 = listSortedWith;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it17 = list4.iterator();
        while (it17.hasNext()) {
            arrayList7.add(Double.valueOf(dUI84((UserTagSummary) it17.next())));
        }
        return new XbU7b(iAXYSYCVY, iAXYSYCVY2, iAXYSYCVY3, eLbhX59K(arrayList7), listBuild);
    }

    public final double osx7Pl0E(UserTagSummary userTagSummary) {
        Double doubleOrNull;
        String receivedAmt = userTagSummary.getReceivedAmt();
        if (receivedAmt == null || (doubleOrNull = StringsKt.toDoubleOrNull(receivedAmt)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    public final XbU7b zDWsfFRp(List userTagsSummary, UserTagAmountSummary userTagAmountSummary) {
        double dDoubleValue;
        Double totalInvestedAmt;
        Double totalReceivedAmt;
        Double totalSpentAmt;
        Intrinsics.checkNotNullParameter(userTagsSummary, "userTagsSummary");
        List list = userTagsSummary;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (true) {
            dDoubleValue = 0.0d;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserTagSummary userTagSummary = (UserTagSummary) next;
            double dDUI84 = dUI84(userTagSummary);
            double dOsx7Pl0E = osx7Pl0E(userTagSummary);
            net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8 rfq3aa8 = eszJ2B0a.zDWsfFRp(userTagSummary.getTag()) ? net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.INVESTMENT : (dDUI84 > 0.0d || dOsx7Pl0E <= 0.0d) ? net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT : net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.RECEIVED;
            boolean z10 = rfq3aa8 == net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.INVESTMENT && dDUI84 <= 0.0d && dOsx7Pl0E > 0.0d;
            net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8 rfq3aa9 = net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.RECEIVED;
            if (rfq3aa8 == rfq3aa9 || z10) {
                dDUI84 = dOsx7Pl0E;
            }
            int receivedTxnCount = (rfq3aa8 == rfq3aa9 || z10) ? userTagSummary.getReceivedTxnCount() : userTagSummary.getSpentTxnCount();
            arrayList.add(new LNd998w(userTagSummary.getTag(), p262ih.MY3jR.eszJ2B0a.aXYSYCVY(dDUI84), i10, rfq3aa8, receivedTxnCount));
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            LNd998w lNd998w = (LNd998w) obj;
            if (lNd998w.eLbhX59K() == net.one97.paytm.passbook.consolidatedtags.domain.usecase.RFQ3AA8.SPENT && lNd998w.eszJ2B0a() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(((LNd998w) it3.next()).eszJ2B0a()));
        }
        int iDoubleValue = (int) ((userTagAmountSummary == null || (totalSpentAmt = userTagAmountSummary.getTotalSpentAmt()) == null) ? 0.0d : totalSpentAmt.doubleValue());
        int iDoubleValue2 = (int) ((userTagAmountSummary == null || (totalReceivedAmt = userTagAmountSummary.getTotalReceivedAmt()) == null) ? 0.0d : totalReceivedAmt.doubleValue());
        if (userTagAmountSummary != null && (totalInvestedAmt = userTagAmountSummary.getTotalInvestedAmt()) != null) {
            dDoubleValue = totalInvestedAmt.doubleValue();
        }
        return new XbU7b(iDoubleValue, iDoubleValue2, (int) dDoubleValue, eLbhX59K(arrayList3), arrayList);
    }
}
