package androidx.compose.runtime.collection;

import androidx.collection.I1KGSb0S;
import androidx.collection.Kuh1mAB7;
import androidx.collection.UjGBKKw;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final I1KGSb0S eszJ2B0a = Kuh1mAB7.zDWsfFRp();

    public final void aXYSYCVY() {
        this.eszJ2B0a.rjljd6i();
    }

    public final void dUI84(Object obj) {
        boolean zZDWsfFRp;
        I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        long[] jArr = i1KGSb0S.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj2 = i1KGSb0S.aXYSYCVY[i13];
                        Object obj3 = i1KGSb0S.eLbhX59K[i13];
                        if (obj3 instanceof UjGBKKw) {
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            UjGBKKw ujGBKKw = (UjGBKKw) obj3;
                            ujGBKKw.c1pvtY(obj);
                            zZDWsfFRp = ujGBKKw.zDWsfFRp();
                        } else {
                            zZDWsfFRp = obj3 == obj;
                        }
                        if (zZDWsfFRp) {
                            i1KGSb0S.rJCQt16(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean eLbhX59K(Object obj) {
        return this.eszJ2B0a.aXYSYCVY(obj);
    }

    public final void eszJ2B0a(Object obj, Object obj2) {
        I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        int iQ1ORKN = i1KGSb0S.q1ORKN(obj);
        boolean z10 = iQ1ORKN < 0;
        Object obj3 = z10 ? null : i1KGSb0S.eLbhX59K[iQ1ORKN];
        if (obj3 != null) {
            if (obj3 instanceof UjGBKKw) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                ((UjGBKKw) obj3).oZ7qYn(obj2);
            } else if (obj3 != obj2) {
                UjGBKKw ujGBKKw = new UjGBKKw(0, 1, null);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                ujGBKKw.oZ7qYn(obj3);
                ujGBKKw.oZ7qYn(obj2);
                obj2 = ujGBKKw;
            }
            obj2 = obj3;
        }
        if (!z10) {
            i1KGSb0S.eLbhX59K[iQ1ORKN] = obj2;
            return;
        }
        int i10 = ~iQ1ORKN;
        i1KGSb0S.aXYSYCVY[i10] = obj;
        i1KGSb0S.eLbhX59K[i10] = obj2;
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public final void oZ7qYn(Object obj, Object obj2) {
        this.eszJ2B0a.rtsRj(obj, obj2);
    }

    public final boolean osx7Pl0E(Object obj, Object obj2) {
        Object objELbhX59K = this.eszJ2B0a.eLbhX59K(obj);
        if (objELbhX59K == null) {
            return false;
        }
        if (!(objELbhX59K instanceof UjGBKKw)) {
            if (!Intrinsics.areEqual(objELbhX59K, obj2)) {
                return false;
            }
            this.eszJ2B0a.mTWLV(obj);
            return true;
        }
        UjGBKKw ujGBKKw = (UjGBKKw) objELbhX59K;
        boolean zC1pvtY = ujGBKKw.c1pvtY(obj2);
        if (zC1pvtY && ujGBKKw.zDWsfFRp()) {
            this.eszJ2B0a.mTWLV(obj);
        }
        return zC1pvtY;
    }

    public final I1KGSb0S zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
