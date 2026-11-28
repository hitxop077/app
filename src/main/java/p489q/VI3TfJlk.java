package p489q;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final Set aXYSYCVY = new HashSet();
        public final Set eLbhX59K = new HashSet();
        public final p489q.RFQ3AA8 eszJ2B0a;

        public AAnYcst(p489q.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        public void aXYSYCVY(AAnYcst aAnYcst) {
            this.eLbhX59K.add(aAnYcst);
        }

        public void dUI84(AAnYcst aAnYcst) {
            this.eLbhX59K.remove(aAnYcst);
        }

        public p489q.RFQ3AA8 eLbhX59K() {
            return this.eszJ2B0a;
        }

        public void eszJ2B0a(AAnYcst aAnYcst) {
            this.aXYSYCVY.add(aAnYcst);
        }

        public boolean ivfTYNl() {
            return this.aXYSYCVY.isEmpty();
        }

        public boolean osx7Pl0E() {
            return this.eLbhX59K.isEmpty();
        }

        public Set zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final GMtmhHQ eszJ2B0a;

        public boolean equals(Object obj) {
            if (obj instanceof RFQ3AA8) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if (rfq3aa8.eszJ2B0a.equals(this.eszJ2B0a) && rfq3aa8.aXYSYCVY == this.aXYSYCVY) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.aXYSYCVY).hashCode();
        }

        public RFQ3AA8(GMtmhHQ gMtmhHQ, boolean z10) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = z10;
        }
    }

    public static Set aXYSYCVY(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            if (aAnYcst.osx7Pl0E()) {
                hashSet.add(aAnYcst);
            }
        }
        return hashSet;
    }

    public static Set eLbhX59K(List list) {
        Set<AAnYcst> set;
        HashMap map = new HashMap(list.size());
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    for (AAnYcst aAnYcst : (Set) it3.next()) {
                        for (Gyx10a gyx10a : aAnYcst.eLbhX59K().dUI84()) {
                            if (gyx10a.ivfTYNl() && (set = (Set) map.get(new RFQ3AA8(gyx10a.eLbhX59K(), gyx10a.dUI84()))) != null) {
                                for (AAnYcst aAnYcst2 : set) {
                                    aAnYcst.eszJ2B0a(aAnYcst2);
                                    aAnYcst2.aXYSYCVY(aAnYcst);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it4 = map.values().iterator();
                while (it4.hasNext()) {
                    hashSet.addAll((Set) it4.next());
                }
                return hashSet;
            }
            p489q.RFQ3AA8 rfq3aa8 = (p489q.RFQ3AA8) it2.next();
            AAnYcst aAnYcst3 = new AAnYcst(rfq3aa8);
            for (GMtmhHQ gMtmhHQ : rfq3aa8.zPJpxWz()) {
                RFQ3AA8 rfq3aa9 = new RFQ3AA8(gMtmhHQ, !rfq3aa8.mTWLV());
                if (!map.containsKey(rfq3aa9)) {
                    map.put(rfq3aa9, new HashSet());
                }
                Set set2 = (Set) map.get(rfq3aa9);
                if (!set2.isEmpty() && !rfq3aa9.aXYSYCVY) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", gMtmhHQ));
                }
                set2.add(aAnYcst3);
            }
        }
    }

    public static void eszJ2B0a(List list) {
        Set<AAnYcst> setELbhX59K = eLbhX59K(list);
        Set setAXYSYCVY = aXYSYCVY(setELbhX59K);
        int i10 = 0;
        while (!setAXYSYCVY.isEmpty()) {
            AAnYcst aAnYcst = (AAnYcst) setAXYSYCVY.iterator().next();
            setAXYSYCVY.remove(aAnYcst);
            i10++;
            for (AAnYcst aAnYcst2 : aAnYcst.zDWsfFRp()) {
                aAnYcst2.dUI84(aAnYcst);
                if (aAnYcst2.osx7Pl0E()) {
                    setAXYSYCVY.add(aAnYcst2);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (AAnYcst aAnYcst3 : setELbhX59K) {
            if (!aAnYcst3.osx7Pl0E() && !aAnYcst3.ivfTYNl()) {
                arrayList.add(aAnYcst3.eLbhX59K());
            }
        }
        throw new NUIvmoc(arrayList);
    }
}
