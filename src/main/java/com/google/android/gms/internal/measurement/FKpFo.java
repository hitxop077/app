package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FKpFo {
    public static final FKpFo zDWsfFRp = new FKpFo(true);
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final LY3N1znH eszJ2B0a;

    public FKpFo() {
        this.eszJ2B0a = new YTT5ppK();
    }

    public static int aXYSYCVY(Eu8HaRy eu8HaRy, Object obj) {
        F913YR f913yrZzb = eu8HaRy.zzb();
        int iZza = eu8HaRy.zza();
        if (!eu8HaRy.eLbhX59K()) {
            return eLbhX59K(f913yrZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!eu8HaRy.aXYSYCVY()) {
            int iELbhX59K = 0;
            while (i10 < size) {
                iELbhX59K += eLbhX59K(f913yrZzb, iZza, list.get(i10));
                i10++;
            }
            return iELbhX59K;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZDWsfFRp = 0;
        while (i10 < size) {
            iZDWsfFRp += zDWsfFRp(f913yrZzb, list.get(i10));
            i10++;
        }
        return EknO3.zgyCN88q(iZza) + iZDWsfFRp + EknO3.k1RnCK1W(iZDWsfFRp);
    }

    public static int eLbhX59K(F913YR f913yr, int i10, Object obj) {
        int iZgyCN88q = EknO3.zgyCN88q(i10);
        if (f913yr == F913YR.zzj) {
            X7A0Z9c.dUI84((Si68Zh) obj);
            iZgyCN88q <<= 1;
        }
        return iZgyCN88q + zDWsfFRp(f913yr, obj);
    }

    public static int ivfTYNl(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static boolean qLLw0g(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        throw null;
    }

    public static int zDWsfFRp(F913YR f913yr, Object obj) {
        switch (XcQi3GR2.aXYSYCVY[f913yr.ordinal()]) {
            case 1:
                return EknO3.eLbhX59K(((Double) obj).doubleValue());
            case 2:
                return EknO3.zDWsfFRp(((Float) obj).floatValue());
            case 3:
                return EknO3.akPTh9t(((Long) obj).longValue());
            case 4:
                return EknO3.ajI4U(((Long) obj).longValue());
            case 5:
                return EknO3.zlPyDfl(((Integer) obj).intValue());
            case 6:
                return EknO3.rrOpSI(((Long) obj).longValue());
            case 7:
                return EknO3.htsFy(((Integer) obj).intValue());
            case 8:
                return EknO3.oZ7qYn(((Boolean) obj).booleanValue());
            case 9:
                return EknO3.nyeBEo((Si68Zh) obj);
            case 10:
                return EknO3.hOK23P5((Si68Zh) obj);
            case 11:
                return obj instanceof QYn9P ? EknO3.eTQUrp((QYn9P) obj) : EknO3.wtGiK9b((String) obj);
            case 12:
                return obj instanceof QYn9P ? EknO3.eTQUrp((QYn9P) obj) : EknO3.rjljd6i((byte[]) obj);
            case 13:
                return EknO3.k1RnCK1W(((Integer) obj).intValue());
            case 14:
                return EknO3.cn2fu(((Integer) obj).intValue());
            case 15:
                return EknO3.baBvqf(((Long) obj).longValue());
            case 16:
                return EknO3.yRhi0ouT(((Integer) obj).intValue());
            case 17:
                return EknO3.supclA(((Long) obj).longValue());
            case 18:
                return obj instanceof UWnL2i ? EknO3.jNLC3lHE(((UWnL2i) obj).zza()) : EknO3.jNLC3lHE(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void zPJpxWz(Eu8HaRy eu8HaRy, Object obj) {
        F913YR f913yrZzb = eu8HaRy.zzb();
        X7A0Z9c.ivfTYNl(obj);
        boolean z10 = true;
        switch (XcQi3GR2.eszJ2B0a[f913yrZzb.zzb().ordinal()]) {
            case 1:
                z10 = obj instanceof Integer;
                break;
            case 2:
                z10 = obj instanceof Long;
                break;
            case 3:
                z10 = obj instanceof Float;
                break;
            case 4:
                z10 = obj instanceof Double;
                break;
            case 5:
                z10 = obj instanceof Boolean;
                break;
            case 6:
                z10 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof QYn9P) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof UWnL2i)) {
                    z10 = false;
                }
                break;
            case 9:
                if (!(obj instanceof Si68Zh)) {
                    z10 = false;
                }
                break;
            default:
                z10 = false;
                break;
        }
        if (!z10) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(eu8HaRy.zza()), eu8HaRy.zzb().zzb(), obj.getClass().getName()));
        }
    }

    public final /* synthetic */ Object clone() {
        FKpFo fKpFo = new FKpFo();
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            Map.Entry entryZPJpxWz = this.eszJ2B0a.zPJpxWz(i10);
            android.support.v4.media.MY3jR.eszJ2B0a(entryZPJpxWz.getKey());
            fKpFo.dUI84(null, entryZPJpxWz.getValue());
        }
        for (Map.Entry entry : this.eszJ2B0a.qLLw0g()) {
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
            fKpFo.dUI84(null, entry.getValue());
        }
        fKpFo.eLbhX59K = this.eLbhX59K;
        return fKpFo;
    }

    public final void dUI84(Eu8HaRy eu8HaRy, Object obj) {
        if (!eu8HaRy.eLbhX59K()) {
            zPJpxWz(eu8HaRy, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                zPJpxWz(eu8HaRy, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        this.eszJ2B0a.put(eu8HaRy, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FKpFo) {
            return this.eszJ2B0a.equals(((FKpFo) obj).eszJ2B0a);
        }
        return false;
    }

    public final int eszJ2B0a() {
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        int iIvfTYNl = 0;
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            iIvfTYNl += ivfTYNl(this.eszJ2B0a.zPJpxWz(i10));
        }
        Iterator it2 = this.eszJ2B0a.qLLw0g().iterator();
        while (it2.hasNext()) {
            iIvfTYNl += ivfTYNl((Map.Entry) it2.next());
        }
        return iIvfTYNl;
    }

    public final int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final void oZ7qYn(Map.Entry entry) {
        android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final void osx7Pl0E(FKpFo fKpFo) {
        int iEszJ2B0a = fKpFo.eszJ2B0a.eszJ2B0a();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            oZ7qYn(fKpFo.eszJ2B0a.zPJpxWz(i10));
        }
        Iterator it2 = fKpFo.eszJ2B0a.qLLw0g().iterator();
        while (it2.hasNext()) {
            oZ7qYn((Map.Entry) it2.next());
        }
    }

    public final Iterator q1ORKN() {
        if (this.eszJ2B0a.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.eLbhX59K ? new DVE5E(this.eszJ2B0a.entrySet().iterator()) : this.eszJ2B0a.entrySet().iterator();
    }

    public final Iterator rjljd6i() {
        if (this.eszJ2B0a.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.eLbhX59K ? new DVE5E(this.eszJ2B0a.yxejkub().iterator()) : this.eszJ2B0a.yxejkub().iterator();
    }

    public final void uTIfLNK0() {
        if (this.aXYSYCVY) {
            return;
        }
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            Map.Entry entryZPJpxWz = this.eszJ2B0a.zPJpxWz(i10);
            if (entryZPJpxWz.getValue() instanceof XxnYoM8) {
                ((XxnYoM8) entryZPJpxWz.getValue()).eTQUrp();
            }
        }
        this.eszJ2B0a.rJCQt16();
        this.aXYSYCVY = true;
    }

    public final boolean uYRSwDm() {
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
            if (!qLLw0g(this.eszJ2B0a.zPJpxWz(i10))) {
                return false;
            }
        }
        Iterator it2 = this.eszJ2B0a.qLLw0g().iterator();
        while (it2.hasNext()) {
            if (!qLLw0g((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public FKpFo(LY3N1znH lY3N1znH) {
        this.eszJ2B0a = lY3N1znH;
        uTIfLNK0();
    }

    public FKpFo(boolean z10) {
        this(new YTT5ppK());
        uTIfLNK0();
    }
}
