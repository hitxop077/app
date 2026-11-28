package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Unit;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public final Jg4Z0Io9[] aXYSYCVY;
    public final int dUI84;
    public final GMtmhHQ eLbhX59K;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final List zDWsfFRp;

    public H8UuVVi(int i10, Jg4Z0Io9[] jg4Z0Io9Arr, GMtmhHQ gMtmhHQ, List list, boolean z10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = jg4Z0Io9Arr;
        this.eLbhX59K = gMtmhHQ;
        this.zDWsfFRp = list;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i11;
        int iMax = 0;
        for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
            iMax = Math.max(iMax, jg4Z0Io9.rJCQt16());
        }
        this.dUI84 = iMax;
        this.oZ7qYn = RangesKt.coerceAtLeast(iMax + this.osx7Pl0E, 0);
    }

    public final Jg4Z0Io9[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.dUI84;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final boolean ivfTYNl() {
        return this.aXYSYCVY.length == 0;
    }

    public final Jg4Z0Io9[] osx7Pl0E(int i10, int i11, int i12) {
        Jg4Z0Io9[] jg4Z0Io9Arr = this.aXYSYCVY;
        int length = jg4Z0Io9Arr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            Jg4Z0Io9 jg4Z0Io9 = jg4Z0Io9Arr[i13];
            int i16 = i14 + 1;
            int iZDWsfFRp = RFQ3AA8.zDWsfFRp(((RFQ3AA8) this.zDWsfFRp.get(i14)).dUI84());
            int i17 = this.eLbhX59K.eszJ2B0a()[i15];
            boolean z10 = this.ivfTYNl;
            jg4Z0Io9.n84TFkA9(i10, i17, i11, i12, z10 ? this.eszJ2B0a : i15, z10 ? i15 : this.eszJ2B0a);
            Unit unit = Unit.INSTANCE;
            i15 += iZDWsfFRp;
            i13++;
            i14 = i16;
        }
        return this.aXYSYCVY;
    }

    public final int zDWsfFRp() {
        return this.oZ7qYn;
    }
}
