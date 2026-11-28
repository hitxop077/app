package androidx.compose.animation.core;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ANa7XE implements LzHtV {
    public Gyx10a aXYSYCVY;
    public Gyx10a eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;
    public Gyx10a zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O5Z56VT6 {
        public final /* synthetic */ Qq2TyU2J eszJ2B0a;

        public MY3jR(Qq2TyU2J qq2TyU2J) {
            this.eszJ2B0a = qq2TyU2J;
        }

        @Override // androidx.compose.animation.core.O5Z56VT6
        public Qq2TyU2J get(int i10) {
            return this.eszJ2B0a;
        }
    }

    public ANa7XE(O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = o5z56vt6;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public long aXYSYCVY(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        Iterator<Integer> it2 = RangesKt.until(0, gyx10a.aXYSYCVY()).iterator();
        long jMax = 0;
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            jMax = Math.max(jMax, this.eszJ2B0a.get(iNextInt).eLbhX59K(gyx10a.eszJ2B0a(iNextInt), gyx10a2.eszJ2B0a(iNextInt), gyx10a3.eszJ2B0a(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = NUIvmoc.dUI84(gyx10a3);
        }
        Gyx10a gyx10a4 = this.eLbhX59K;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            gyx10a4 = null;
        }
        int iAXYSYCVY = gyx10a4.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a5 = this.eLbhX59K;
            if (gyx10a5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                gyx10a5 = null;
            }
            gyx10a5.ivfTYNl(i10, this.eszJ2B0a.get(i10).aXYSYCVY(j10, gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10), gyx10a3.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a6 = this.eLbhX59K;
        if (gyx10a6 != null) {
            return gyx10a6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = NUIvmoc.dUI84(gyx10a);
        }
        Gyx10a gyx10a4 = this.aXYSYCVY;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            gyx10a4 = null;
        }
        int iAXYSYCVY = gyx10a4.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a5 = this.aXYSYCVY;
            if (gyx10a5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                gyx10a5 = null;
            }
            gyx10a5.ivfTYNl(i10, this.eszJ2B0a.get(i10).ivfTYNl(j10, gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10), gyx10a3.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a6 = this.aXYSYCVY;
        if (gyx10a6 != null) {
            return gyx10a6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a zDWsfFRp(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = NUIvmoc.dUI84(gyx10a3);
        }
        Gyx10a gyx10a4 = this.zDWsfFRp;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            gyx10a4 = null;
        }
        int iAXYSYCVY = gyx10a4.aXYSYCVY();
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            Gyx10a gyx10a5 = this.zDWsfFRp;
            if (gyx10a5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
                gyx10a5 = null;
            }
            gyx10a5.ivfTYNl(i10, this.eszJ2B0a.get(i10).zDWsfFRp(gyx10a.eszJ2B0a(i10), gyx10a2.eszJ2B0a(i10), gyx10a3.eszJ2B0a(i10)));
        }
        Gyx10a gyx10a6 = this.zDWsfFRp;
        if (gyx10a6 != null) {
            return gyx10a6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
        return null;
    }

    public ANa7XE(Qq2TyU2J qq2TyU2J) {
        this(new MY3jR(qq2TyU2J));
    }
}
