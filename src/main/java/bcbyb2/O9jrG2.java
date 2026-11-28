package bcbyb2;

import com.google.android.gms.internal.measurement.Rr0KE3Nx;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O9jrG2 {
    public boolean aXYSYCVY;
    public Map dUI84;
    public com.google.android.gms.internal.measurement.TL9Sj eLbhX59K;
    public String eszJ2B0a;
    public BitSet ivfTYNl;
    public final /* synthetic */ ZM7caB oZ7qYn;
    public Map osx7Pl0E;
    public BitSet zDWsfFRp;

    public final void eLbhX59K(AAnYcst aAnYcst) {
        int iEszJ2B0a = aAnYcst.eszJ2B0a();
        Boolean bool = aAnYcst.eLbhX59K;
        if (bool != null) {
            this.ivfTYNl.set(iEszJ2B0a, bool.booleanValue());
        }
        Boolean bool2 = aAnYcst.zDWsfFRp;
        if (bool2 != null) {
            this.zDWsfFRp.set(iEszJ2B0a, bool2.booleanValue());
        }
        if (aAnYcst.ivfTYNl != null) {
            Long l10 = (Long) this.osx7Pl0E.get(Integer.valueOf(iEszJ2B0a));
            long jLongValue = aAnYcst.ivfTYNl.longValue() / 1000;
            if (l10 == null || jLongValue > l10.longValue()) {
                this.osx7Pl0E.put(Integer.valueOf(iEszJ2B0a), Long.valueOf(jLongValue));
            }
        }
        if (aAnYcst.osx7Pl0E != null) {
            List arrayList = (List) this.dUI84.get(Integer.valueOf(iEszJ2B0a));
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.dUI84.put(Integer.valueOf(iEszJ2B0a), arrayList);
            }
            if (aAnYcst.zPJpxWz()) {
                arrayList.clear();
            }
            if (Rr0KE3Nx.eszJ2B0a() && this.oZ7qYn.eLbhX59K().egsKh(this.eszJ2B0a, Qq2TyU2J.iQPti) && aAnYcst.rjljd6i()) {
                arrayList.clear();
            }
            if (!Rr0KE3Nx.eszJ2B0a() || !this.oZ7qYn.eLbhX59K().egsKh(this.eszJ2B0a, Qq2TyU2J.iQPti)) {
                arrayList.add(Long.valueOf(aAnYcst.osx7Pl0E.longValue() / 1000));
                return;
            }
            long jLongValue2 = aAnYcst.osx7Pl0E.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.JWMyM$MY3jR, com.google.android.gms.internal.measurement.XxnYoM8$AAnYcst] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.google.android.gms.internal.measurement.TL9Sj$MY3jR] */
    public final com.google.android.gms.internal.measurement.JWMyM eszJ2B0a(int i10) {
        ArrayList arrayList;
        ?? arrayList2;
        ?? Z3luKc = com.google.android.gms.internal.measurement.JWMyM.z3luKc();
        Z3luKc.rtsRj(i10);
        Z3luKc.bsO5Vo(this.aXYSYCVY);
        com.google.android.gms.internal.measurement.TL9Sj tL9Sj = this.eLbhX59K;
        if (tL9Sj != null) {
            Z3luKc.n84TFkA9(tL9Sj);
        }
        ?? MK94T = com.google.android.gms.internal.measurement.TL9Sj.sVizei().bsO5Vo(A7mylo.sgXstV(this.zDWsfFRp)).mK94T(A7mylo.sgXstV(this.ivfTYNl));
        if (this.osx7Pl0E == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.osx7Pl0E.size());
            for (Integer num : this.osx7Pl0E.keySet()) {
                int iIntValue = num.intValue();
                Long l10 = (Long) this.osx7Pl0E.get(num);
                if (l10 != null) {
                    arrayList.add((com.google.android.gms.internal.measurement.GOAYge) ((com.google.android.gms.internal.measurement.XxnYoM8) com.google.android.gms.internal.measurement.GOAYge.z3luKc().rtsRj(iIntValue).oyaOvpOs(l10.longValue()).uYRSwDm()));
                }
            }
        }
        if (arrayList != null) {
            MK94T.oyaOvpOs(arrayList);
        }
        if (this.dUI84 == null) {
            arrayList2 = Collections.EMPTY_LIST;
        } else {
            arrayList2 = new ArrayList(this.dUI84.size());
            for (Integer num2 : this.dUI84.keySet()) {
                com.google.android.gms.internal.measurement.Qx6rZux1.MY3jR mY3jRRtsRj = com.google.android.gms.internal.measurement.Qx6rZux1.ceTXybVl().rtsRj(num2.intValue());
                List list = (List) this.dUI84.get(num2);
                if (list != null) {
                    Collections.sort(list);
                    mY3jRRtsRj.oyaOvpOs(list);
                }
                arrayList2.add((com.google.android.gms.internal.measurement.Qx6rZux1) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRRtsRj.uYRSwDm()));
            }
        }
        MK94T.c1pvtY(arrayList2);
        Z3luKc.oyaOvpOs(MK94T);
        return (com.google.android.gms.internal.measurement.JWMyM) ((com.google.android.gms.internal.measurement.XxnYoM8) Z3luKc.uYRSwDm());
    }

    public O9jrG2(ZM7caB zM7caB, String str) {
        this.oZ7qYn = zM7caB;
        this.eszJ2B0a = str;
        this.aXYSYCVY = true;
        this.zDWsfFRp = new BitSet();
        this.ivfTYNl = new BitSet();
        this.osx7Pl0E = new androidx.collection.MY3jR();
        this.dUI84 = new androidx.collection.MY3jR();
    }

    public O9jrG2(ZM7caB zM7caB, String str, com.google.android.gms.internal.measurement.TL9Sj tL9Sj, BitSet bitSet, BitSet bitSet2, Map map, Map map2) {
        this.oZ7qYn = zM7caB;
        this.eszJ2B0a = str;
        this.zDWsfFRp = bitSet;
        this.ivfTYNl = bitSet2;
        this.osx7Pl0E = map;
        this.dUI84 = new androidx.collection.MY3jR();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add((Long) map2.get(num));
                this.dUI84.put(num, arrayList);
            }
        }
        this.aXYSYCVY = false;
        this.eLbhX59K = tL9Sj;
    }
}
