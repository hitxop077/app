package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Unit;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {
    public final GMtmhHQ aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final XR9Xco ivfTYNl;
    public final Qq2TyU2J osx7Pl0E;
    public final int zDWsfFRp;

    public LksRT6(boolean z10, GMtmhHQ gMtmhHQ, int i10, int i11, XR9Xco xR9Xco, Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = gMtmhHQ;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = xR9Xco;
        this.osx7Pl0E = qq2TyU2J;
    }

    public abstract H8UuVVi aXYSYCVY(int i10, Jg4Z0Io9[] jg4Z0Io9Arr, List list, int i11);

    public final H8UuVVi eLbhX59K(int i10) {
        Qq2TyU2J.RFQ3AA8 rfq3aa8ELbhX59K = this.osx7Pl0E.eLbhX59K(i10);
        int size = rfq3aa8ELbhX59K.aXYSYCVY().size();
        int i11 = (size == 0 || rfq3aa8ELbhX59K.eszJ2B0a() + size == this.eLbhX59K) ? 0 : this.zDWsfFRp;
        Jg4Z0Io9[] jg4Z0Io9Arr = new Jg4Z0Io9[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int iZDWsfFRp = RFQ3AA8.zDWsfFRp(((RFQ3AA8) rfq3aa8ELbhX59K.aXYSYCVY().get(i13)).dUI84());
            Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = this.ivfTYNl.zDWsfFRp(rfq3aa8ELbhX59K.eszJ2B0a() + i13, eszJ2B0a(i12, iZDWsfFRp), i12, iZDWsfFRp, i11);
            i12 += iZDWsfFRp;
            Unit unit = Unit.INSTANCE;
            jg4Z0Io9Arr[i13] = jg4Z0Io9ZDWsfFRp;
        }
        return aXYSYCVY(i10, jg4Z0Io9Arr, rfq3aa8ELbhX59K.aXYSYCVY(), i11);
    }

    public final long eszJ2B0a(int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = this.aXYSYCVY.aXYSYCVY()[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            i12 = (this.aXYSYCVY.eszJ2B0a()[i13] + this.aXYSYCVY.aXYSYCVY()[i13]) - this.aXYSYCVY.eszJ2B0a()[i10];
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i12, 0);
        return this.eszJ2B0a ? fxz8mb.AAnYcst.aXYSYCVY.ivfTYNl(iCoerceAtLeast) : fxz8mb.AAnYcst.aXYSYCVY.zDWsfFRp(iCoerceAtLeast);
    }

    public final int zDWsfFRp(int i10) {
        Qq2TyU2J qq2TyU2J = this.osx7Pl0E;
        return qq2TyU2J.rjljd6i(i10, qq2TyU2J.ivfTYNl());
    }
}
