package net.one97.paytm.passbook.utility;

import Mg.PaymentHistoryTransactionItems;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS extends p497q7.Lx1jI {
    public static final Bv3FS rtsRj = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getTxnDate(), ((PaymentHistoryTransactionItems) obj).getTxnDate());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        public final /* synthetic */ SimpleDateFormat njNibPNp;

        public LNd998w(SimpleDateFormat simpleDateFormat) {
            this.njNibPNp = simpleDateFormat;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Date date;
            Date date2;
            String txnDate;
            String txnDate2;
            Mg.JmXmcSi jmXmcSiELbhX59K = ((Mg.U080F) obj2).eLbhX59K();
            Mg.W7Cnq5 w7Cnq5 = jmXmcSiELbhX59K instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K : null;
            if (w7Cnq5 == null || (txnDate2 = w7Cnq5.getTxnDate()) == null || (date = this.njNibPNp.parse(txnDate2)) == null) {
                date = new Date(0L);
            }
            Mg.JmXmcSi jmXmcSiELbhX59K2 = ((Mg.U080F) obj).eLbhX59K();
            Mg.W7Cnq5 w7Cnq6 = jmXmcSiELbhX59K2 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K2 : null;
            if (w7Cnq6 == null || (txnDate = w7Cnq6.getTxnDate()) == null || (date2 = this.njNibPNp.parse(txnDate)) == null) {
                date2 = new Date(0L);
            }
            return ComparisonsKt.compareValues(date, date2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        public final /* synthetic */ SimpleDateFormat njNibPNp;

        public MY3jR(SimpleDateFormat simpleDateFormat) {
            this.njNibPNp = simpleDateFormat;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Date date;
            Date date2;
            String txnDate;
            String txnDate2;
            Mg.JmXmcSi jmXmcSi = (Mg.JmXmcSi) obj2;
            Mg.W7Cnq5 w7Cnq5 = jmXmcSi instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSi : null;
            if (w7Cnq5 == null || (txnDate2 = w7Cnq5.getTxnDate()) == null || (date = this.njNibPNp.parse(txnDate2)) == null) {
                date = new Date(0L);
            }
            Mg.JmXmcSi jmXmcSi2 = (Mg.JmXmcSi) obj;
            Mg.W7Cnq5 w7Cnq6 = jmXmcSi2 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSi2 : null;
            if (w7Cnq6 == null || (txnDate = w7Cnq6.getTxnDate()) == null || (date2 = this.njNibPNp.parse(txnDate)) == null) {
                date2 = new Date(0L);
            }
            return ComparisonsKt.compareValues(date, date2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        public final /* synthetic */ Comparator njNibPNp;

        public RFQ3AA8(Comparator comparator) {
            this.njNibPNp = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.njNibPNp.compare(obj, obj2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getDocUpdatedDate(), ((PaymentHistoryTransactionItems) obj).getDocUpdatedDate());
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    public final CopyOnWriteArrayList vZVj6pRS(CopyOnWriteArrayList tempUthList) {
        String string;
        Intrinsics.checkNotNullParameter(tempUthList, "tempUthList");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : tempUthList) {
                if (((Mg.U080F) obj).eLbhX59K() instanceof Mg.XbU7b) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : tempUthList) {
                if (((Mg.U080F) obj2).eLbhX59K() instanceof Mg.RFQ3AA8) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : tempUthList) {
                if (((Mg.U080F) obj3).eLbhX59K() instanceof Mg.W7Cnq5) {
                    arrayList3.add(obj3);
                }
            }
            if (arrayList3.isEmpty()) {
                return tempUthList;
            }
            List<Mg.U080F> listSortedWith = CollectionsKt.sortedWith(arrayList3, new LNd998w(RNKsLmd.eszJ2B0a.fIz14cTt("MMMM yyyy")));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : tempUthList) {
                if (((Mg.U080F) obj4).eLbhX59K() instanceof PaymentHistoryTransactionItems) {
                    arrayList4.add(obj4);
                }
            }
            List<Mg.U080F> listEszJ2B0a = p477pi.JQAVH.eszJ2B0a(arrayList4);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Mg.U080F u080f : listEszJ2B0a) {
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                Long txnDate = ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).getTxnDate();
                if (txnDate != null) {
                    string = StringsKt.trim((CharSequence) JQAVH.rtsRj.cD2sVQK(txnDate.longValue(), "MMMM yyyy")).toString();
                    if (string == null) {
                        string = "";
                    }
                } else {
                    string = "";
                }
                List arrayList5 = (List) linkedHashMap.get(string);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(u080f);
                linkedHashMap.put(string, arrayList5);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(arrayList);
            copyOnWriteArrayList.addAll(arrayList2);
            for (Mg.U080F u080f2 : listSortedWith) {
                Mg.JmXmcSi jmXmcSiELbhX59K2 = u080f2.eLbhX59K();
                Intrinsics.checkNotNull(jmXmcSiELbhX59K2, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionHeader");
                String txnDate2 = ((Mg.W7Cnq5) jmXmcSiELbhX59K2).getTxnDate();
                List list = (List) linkedHashMap.get(txnDate2);
                if (list != null) {
                    copyOnWriteArrayList.add(u080f2);
                    copyOnWriteArrayList.addAll(list);
                }
                linkedHashMap.remove(txnDate2);
            }
            return copyOnWriteArrayList;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return tempUthList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    public final List yTRok27e(List tempUthList) {
        String string;
        Intrinsics.checkNotNullParameter(tempUthList, "tempUthList");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : tempUthList) {
                if (obj instanceof Mg.W7Cnq5) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return tempUthList;
            }
            List<Mg.W7Cnq5> listSortedWith = CollectionsKt.sortedWith(arrayList, new MY3jR(RNKsLmd.eszJ2B0a.fIz14cTt("MMMM yyyy")));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : tempUthList) {
                if (obj2 instanceof PaymentHistoryTransactionItems) {
                    arrayList2.add(obj2);
                }
            }
            List<PaymentHistoryTransactionItems> listSortedWith2 = CollectionsKt.sortedWith(arrayList2, new RFQ3AA8(new AAnYcst()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (PaymentHistoryTransactionItems paymentHistoryTransactionItems : listSortedWith2) {
                Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                if (txnDate != null) {
                    string = StringsKt.trim((CharSequence) JQAVH.rtsRj.cD2sVQK(txnDate.longValue(), "MMMM yyyy")).toString();
                    if (string == null) {
                        string = "";
                    }
                } else {
                    string = "";
                }
                List arrayList3 = (List) linkedHashMap.get(string);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                arrayList3.add(paymentHistoryTransactionItems);
                linkedHashMap.put(string, arrayList3);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Mg.W7Cnq5 w7Cnq5 : listSortedWith) {
                String txnDate2 = w7Cnq5.getTxnDate();
                List list = (List) linkedHashMap.get(txnDate2);
                if (list != null) {
                    arrayList4.add(w7Cnq5);
                    arrayList4.addAll(list);
                }
                linkedHashMap.remove(txnDate2);
            }
            return arrayList4;
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return tempUthList;
        }
    }
}
