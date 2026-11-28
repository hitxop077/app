package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.pager.AliKj1I;
import androidx.compose.foundation.pager.IMpOqqn;
import androidx.compose.foundation.pager.SFMiYa;
import androidx.compose.foundation.pager.U080F;
import fxz8mb.AXWzg4r;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ Function3 aXYSYCVY;
        public final /* synthetic */ IMpOqqn eLbhX59K;
        public final /* synthetic */ AliKj1I eszJ2B0a;

        public MY3jR(AliKj1I aliKj1I, Function3 function3, IMpOqqn iMpOqqn) {
            this.eszJ2B0a = aliKj1I;
            this.aXYSYCVY = function3;
            this.eLbhX59K = iMpOqqn;
        }

        @Override // androidx.compose.foundation.gestures.snapping.JQAVH
        public float aXYSYCVY(float f10, float f11) {
            int iZ3luKc = this.eszJ2B0a.z3luKc() + this.eszJ2B0a.ceTXybVl();
            if (iZ3luKc == 0) {
                return 0.0f;
            }
            int iEImdmIyv = f10 < 0.0f ? this.eszJ2B0a.eImdmIyv() + 1 : this.eszJ2B0a.eImdmIyv();
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.abs((RangesKt.coerceIn(this.eLbhX59K.eszJ2B0a(iEImdmIyv, RangesKt.coerceIn(((int) (f11 / iZ3luKc)) + iEImdmIyv, 0, this.eszJ2B0a.fk0tr()), f10, this.eszJ2B0a.z3luKc(), this.eszJ2B0a.ceTXybVl()), 0, this.eszJ2B0a.fk0tr()) - iEImdmIyv) * iZ3luKc) - iZ3luKc, 0);
            return iCoerceAtLeast == 0 ? iCoerceAtLeast : iCoerceAtLeast * Math.signum(f10);
        }

        public final SFMiYa eLbhX59K() {
            return this.eszJ2B0a.wtGiK9b();
        }

        @Override // androidx.compose.foundation.gestures.snapping.JQAVH
        public float eszJ2B0a(float f10) {
            Pair pairIvfTYNl = ivfTYNl(this.eszJ2B0a.wtGiK9b().dUI84());
            float fFloatValue = ((Number) pairIvfTYNl.component1()).floatValue();
            float fFloatValue2 = ((Number) pairIvfTYNl.component2()).floatValue();
            float fFloatValue3 = ((Number) this.aXYSYCVY.invoke(Float.valueOf(f10), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
            if (fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f) {
                if (zDWsfFRp(fFloatValue3)) {
                    return fFloatValue3;
                }
                return 0.0f;
            }
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0").toString());
        }

        public final Pair ivfTYNl(Lx1jI lx1jI) {
            float f10;
            List listZPJpxWz = eLbhX59K().zPJpxWz();
            AliKj1I aliKj1I = this.eszJ2B0a;
            int size = listZPJpxWz.size();
            float f11 = Float.NEGATIVE_INFINITY;
            float f12 = Float.POSITIVE_INFINITY;
            int i10 = 0;
            while (true) {
                f10 = 0.0f;
                if (i10 >= size) {
                    break;
                }
                androidx.compose.foundation.pager.XbU7b xbU7b = (androidx.compose.foundation.pager.XbU7b) listZPJpxWz.get(i10);
                float fEszJ2B0a = Bv3FS.eszJ2B0a(U080F.eszJ2B0a(eLbhX59K()), eLbhX59K().osx7Pl0E(), eLbhX59K().eLbhX59K(), eLbhX59K().rjljd6i(), xbU7b.eszJ2B0a(), xbU7b.getIndex(), lx1jI, aliKj1I.fk0tr());
                if (fEszJ2B0a <= 0.0f && fEszJ2B0a > f11) {
                    f11 = fEszJ2B0a;
                }
                if (fEszJ2B0a >= 0.0f && fEszJ2B0a < f12) {
                    f12 = fEszJ2B0a;
                }
                i10++;
            }
            if (f11 == Float.NEGATIVE_INFINITY) {
                f11 = f12;
            }
            if (f12 == Float.POSITIVE_INFINITY) {
                f12 = f11;
            }
            boolean z10 = W7Cnq5.ivfTYNl(this.eszJ2B0a) == 0.0f;
            if (!this.eszJ2B0a.aXYSYCVY()) {
                if (z10 || !W7Cnq5.dUI84(this.eszJ2B0a)) {
                    f12 = 0.0f;
                } else {
                    f11 = 0.0f;
                    f12 = 0.0f;
                }
            }
            if (this.eszJ2B0a.ivfTYNl()) {
                f10 = f11;
            } else if (!z10 && !W7Cnq5.dUI84(this.eszJ2B0a)) {
                f12 = 0.0f;
            }
            return TuplesKt.to(Float.valueOf(f10), Float.valueOf(f12));
        }

        public final boolean zDWsfFRp(float f10) {
            return (f10 == Float.POSITIVE_INFINITY || f10 == Float.NEGATIVE_INFINITY) ? false : true;
        }
    }

    public static final boolean dUI84(AliKj1I aliKj1I) {
        boolean zOZ7qYn = aliKj1I.wtGiK9b().oZ7qYn();
        if (osx7Pl0E(aliKj1I) && zOZ7qYn) {
            return true;
        }
        return (osx7Pl0E(aliKj1I) || zOZ7qYn) ? false : true;
    }

    public static final JQAVH eszJ2B0a(AliKj1I aliKj1I, IMpOqqn iMpOqqn, Function3 function3) {
        return new MY3jR(aliKj1I, function3, iMpOqqn);
    }

    public static final float ivfTYNl(AliKj1I aliKj1I) {
        return aliKj1I.wtGiK9b().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fu36n3.W7Cnq5.uTIfLNK0(aliKj1I.m7KrVcu()) : fu36n3.W7Cnq5.uYRSwDm(aliKj1I.m7KrVcu());
    }

    public static final boolean osx7Pl0E(AliKj1I aliKj1I) {
        return ivfTYNl(aliKj1I) > 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[RETURN] */
    public static final float zDWsfFRp(AliKj1I aliKj1I, AXWzg4r aXWzg4r, float f10, float f11, float f12, float f13) {
        boolean zDUI84;
        if (aliKj1I.wtGiK9b().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical || aXWzg4r == AXWzg4r.Ltr) {
            zDUI84 = dUI84(aliKj1I);
        } else {
            zDUI84 = !dUI84(aliKj1I);
        }
        int iRjljd6i = aliKj1I.wtGiK9b().rjljd6i();
        float fIvfTYNl = iRjljd6i == 0 ? 0.0f : ivfTYNl(aliKj1I) / iRjljd6i;
        float f14 = fIvfTYNl - ((int) fIvfTYNl);
        int iEszJ2B0a = XbU7b.eszJ2B0a(aliKj1I.c1pvtY(), f11);
        LNd998w.MY3jR mY3jR = LNd998w.eszJ2B0a;
        if (!LNd998w.ivfTYNl(iEszJ2B0a, mY3jR.eszJ2B0a())) {
            if (!LNd998w.ivfTYNl(iEszJ2B0a, mY3jR.aXYSYCVY())) {
                if (LNd998w.ivfTYNl(iEszJ2B0a, mY3jR.eLbhX59K())) {
                    return f12;
                }
                return 0.0f;
            }
            return f13;
        }
        if (Math.abs(f14) <= f10 ? Math.abs(fIvfTYNl) < Math.abs(aliKj1I.myMyVU()) ? Math.abs(f12) >= Math.abs(f13) : !zDUI84 : zDUI84) {
            return f13;
        }
        return f12;
    }
}
