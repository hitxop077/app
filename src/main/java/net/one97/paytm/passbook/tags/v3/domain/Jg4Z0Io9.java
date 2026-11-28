package net.one97.paytm.passbook.tags.v3.domain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Jg4Z0Io9 {
    public static final boolean dUI84(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
        return StringsKt.equals(StringsKt.trim((CharSequence) aAnYcst.osx7Pl0E()).toString(), "SYSTEM_TAG", true);
    }

    public static final String oZ7qYn(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
        return Sh.RFQ3AA8.aXYSYCVY(StringsKt.trim((CharSequence) aAnYcst.zDWsfFRp()).toString()).aXYSYCVY();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x014a A[EDGE_INSN: B:49:0x014a->B:50:0x014b BREAK  A[LOOP:2: B:44:0x0125->B:197:?]] */
    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd) {
        List arrayList;
        List arrayList2;
        boolean z10;
        Object next;
        String strZDWsfFRp;
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA;
        String strZDWsfFRp2;
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA2;
        String strZDWsfFRp3;
        Object next2;
        Object next3;
        String string = StringsKt.trim((CharSequence) n1vNRFSd.n84TFkA9()).toString();
        String strEszJ2B0a = Sh.AAnYcst.eszJ2B0a(n1vNRFSd.n84TFkA9());
        Locale locale = Locale.ROOT;
        String lowerCase = strEszJ2B0a.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = Sh.AAnYcst.eszJ2B0a(string).toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        boolean z11 = lowerCase.length() > 0;
        List listPlus = CollectionsKt.plus((Collection) n1vNRFSd.osx7Pl0E(), (Iterable) n1vNRFSd.oyaOvpOs());
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listPlus) {
            if (!dUI84((net.one97.paytm.passbook.tags.v3.AAnYcst) obj)) {
                arrayList3.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            String lowerCase3 = ((net.one97.paytm.passbook.tags.v3.AAnYcst) obj2).zDWsfFRp().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (hashSet.add(lowerCase3)) {
                arrayList4.add(obj2);
            }
        }
        if (z11) {
            arrayList = new ArrayList();
            for (Object obj3 : arrayList4) {
                String lowerCase4 = Sh.AAnYcst.eszJ2B0a(oZ7qYn((net.one97.paytm.passbook.tags.v3.AAnYcst) obj3)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (StringsKt.startsWith$default(lowerCase4, lowerCase, false, 2, (Object) null)) {
                    arrayList.add(obj3);
                }
            }
        } else {
            arrayList = arrayList4;
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = n1vNRFSd.eLbhX59K();
        if (z11) {
            arrayList2 = new ArrayList();
            for (Object obj4 : aAnYcstELbhX59K) {
                String lowerCase5 = Sh.AAnYcst.eszJ2B0a(oZ7qYn((net.one97.paytm.passbook.tags.v3.AAnYcst) obj4)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                if (StringsKt.startsWith$default(lowerCase5, lowerCase, false, 2, (Object) null)) {
                    arrayList2.add(obj4);
                }
            }
        } else {
            arrayList2 = aAnYcstELbhX59K;
        }
        if (string.length() <= 0) {
            z10 = false;
            break;
        }
        List listPlus2 = CollectionsKt.plus((Collection) arrayList4, (Iterable) aAnYcstELbhX59K);
        if (!(listPlus2 instanceof Collection) || !listPlus2.isEmpty()) {
            Iterator it2 = listPlus2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                String lowerCase6 = Sh.AAnYcst.eszJ2B0a(((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next()).zDWsfFRp()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase6, lowerCase2)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        boolean z12 = (z11 && z10) ? false : true;
        boolean z13 = (arrayList.isEmpty() && arrayList2.isEmpty()) ? false : true;
        if (!z11 && n1vNRFSd.eImdmIyv()) {
            Iterator it3 = arrayList.iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (!((net.one97.paytm.passbook.tags.v3.AAnYcst) next3).dUI84());
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst = (net.one97.paytm.passbook.tags.v3.AAnYcst) next3;
            if (aAnYcst != null) {
                List listListOf = CollectionsKt.listOf(aAnYcst);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : arrayList) {
                    if (!StringsKt.equals(((net.one97.paytm.passbook.tags.v3.AAnYcst) obj5).zDWsfFRp(), aAnYcst.zDWsfFRp(), true)) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList5);
            }
        }
        if (!z11 && n1vNRFSd.c1pvtY()) {
            List list = arrayList2;
            Iterator it4 = list.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!((net.one97.paytm.passbook.tags.v3.AAnYcst) next2).dUI84());
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst2 = (net.one97.paytm.passbook.tags.v3.AAnYcst) next2;
            if (aAnYcst2 != null) {
                List listListOf2 = CollectionsKt.listOf(aAnYcst2);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : list) {
                    if (!StringsKt.equals(((net.one97.paytm.passbook.tags.v3.AAnYcst) obj6).zDWsfFRp(), aAnYcst2.zDWsfFRp(), true)) {
                        arrayList6.add(obj6);
                    }
                }
                arrayList2 = CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList6);
            }
        }
        Iterator it5 = aAnYcstELbhX59K.iterator();
        int i10 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i10 = -1;
                break;
            }
            if (((net.one97.paytm.passbook.tags.v3.AAnYcst) it5.next()).dUI84()) {
                break;
            }
            i10++;
        }
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst3 = (net.one97.paytm.passbook.tags.v3.AAnYcst) CollectionsKt.getOrNull(aAnYcstELbhX59K, i10);
        boolean z14 = (aAnYcst3 == null || (aAnYcstJAM6dcNA2 = n1vNRFSd.jAM6dcNA()) == null || (strZDWsfFRp3 = aAnYcstJAM6dcNA2.zDWsfFRp()) == null || !StringsKt.equals(strZDWsfFRp3, aAnYcst3.zDWsfFRp(), true)) ? false : true;
        Iterator it6 = arrayList.iterator();
        int i11 = 0;
        while (true) {
            if (!it6.hasNext()) {
                i11 = -1;
                break;
            }
            if (((net.one97.paytm.passbook.tags.v3.AAnYcst) it6.next()).dUI84()) {
                break;
            }
            i11++;
        }
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst4 = (net.one97.paytm.passbook.tags.v3.AAnYcst) CollectionsKt.getOrNull(arrayList, i11);
        boolean z15 = (aAnYcst4 == null || (aAnYcstJAM6dcNA = n1vNRFSd.jAM6dcNA()) == null || (strZDWsfFRp2 = aAnYcstJAM6dcNA.zDWsfFRp()) == null || !StringsKt.equals(strZDWsfFRp2, aAnYcst4.zDWsfFRp(), true)) ? false : true;
        Iterator it7 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) n1vNRFSd.osx7Pl0E(), (Iterable) n1vNRFSd.eLbhX59K()), (Iterable) n1vNRFSd.oyaOvpOs()).iterator();
        do {
            if (!it7.hasNext()) {
                next = null;
                break;
            }
            next = it7.next();
        } while (!((net.one97.paytm.passbook.tags.v3.AAnYcst) next).dUI84());
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst5 = (net.one97.paytm.passbook.tags.v3.AAnYcst) next;
        String strZDWsfFRp4 = aAnYcst5 != null ? aAnYcst5.zDWsfFRp() : null;
        boolean z16 = n1vNRFSd.zDWsfFRp() && n1vNRFSd.rJCQt16() && i10 >= 0 && !z14;
        boolean z17 = n1vNRFSd.zDWsfFRp() && n1vNRFSd.rJCQt16() && i11 >= 0 && !z15;
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA3 = n1vNRFSd.jAM6dcNA();
        String str = (aAnYcstJAM6dcNA3 == null || (strZDWsfFRp = aAnYcstJAM6dcNA3.zDWsfFRp()) == null || !(strZDWsfFRp4 == null || StringsKt.isBlank(strZDWsfFRp4) || StringsKt.equals(strZDWsfFRp, strZDWsfFRp4, true))) ? null : strZDWsfFRp;
        int i12 = i10 >= 0 ? i10 / 4 : -1;
        int i13 = i10 >= 0 ? i10 % 4 : -1;
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(n1vNRFSd, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, mY3jR.eszJ2B0a(arrayList), mY3jR.eszJ2B0a(arrayList2), z11, z13, z12, false, false, null, false, i10, i11, strZDWsfFRp4, str, i12, i13, z16, z17, false, false, false, 126091263, 56, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.AAnYcst rjljd6i(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, String str) {
        boolean zEquals = StringsKt.equals(aAnYcst.zDWsfFRp(), str, true);
        return zEquals == aAnYcst.dUI84() ? aAnYcst : net.one97.paytm.passbook.tags.v3.AAnYcst.aXYSYCVY(aAnYcst, null, zEquals, null, null, null, 29, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.AAnYcst zPJpxWz(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, net.one97.paytm.passbook.tags.v3.RFQ3AA8 rfq3aa8) {
        return net.one97.paytm.passbook.tags.v3.AAnYcst.aXYSYCVY(aAnYcst, null, false, null, null, rfq3aa8, 15, null);
    }

    public static final String osx7Pl0E(net.one97.paytm.passbook.tags.v3.RFQ3AA8 rfq3aa8) {
        String lowerCase = rfq3aa8.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, aOrlEQzSQza.hhq);
        return lowerCase;
    }
}
