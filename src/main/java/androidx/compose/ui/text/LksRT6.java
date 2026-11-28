package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public final int aXYSYCVY;
    public final int dUI84;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final AliKj1I ivfTYNl;
    public final int oZ7qYn;
    public final androidx.compose.ui.text.style.GU39Hcg osx7Pl0E;
    public final androidx.compose.ui.text.style.O5Z56VT6 rjljd6i;
    public final androidx.compose.ui.text.style.Gyx10a zDWsfFRp;

    public /* synthetic */ LksRT6(int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, j10, gyx10a, aliKj1I, gU39Hcg, i12, i13, o5z56vt6);
    }

    public static /* synthetic */ LksRT6 aXYSYCVY(LksRT6 lksRT6, int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = lksRT6.eszJ2B0a;
        }
        if ((i14 & 2) != 0) {
            i11 = lksRT6.aXYSYCVY;
        }
        if ((i14 & 4) != 0) {
            j10 = lksRT6.eLbhX59K;
        }
        if ((i14 & 8) != 0) {
            gyx10a = lksRT6.zDWsfFRp;
        }
        if ((i14 & 16) != 0) {
            aliKj1I = lksRT6.ivfTYNl;
        }
        if ((i14 & 32) != 0) {
            gU39Hcg = lksRT6.osx7Pl0E;
        }
        if ((i14 & 64) != 0) {
            i12 = lksRT6.dUI84;
        }
        if ((i14 & 128) != 0) {
            i13 = lksRT6.oZ7qYn;
        }
        if ((i14 & 256) != 0) {
            o5z56vt6 = lksRT6.rjljd6i;
        }
        int i15 = i13;
        androidx.compose.ui.text.style.O5Z56VT6 o5z56vt7 = o5z56vt6;
        long j11 = j10;
        return lksRT6.eszJ2B0a(i10, i11, j11, gyx10a, aliKj1I, gU39Hcg, i12, i15, o5z56vt7);
    }

    public final AliKj1I dUI84() {
        return this.ivfTYNl;
    }

    public final int eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return androidx.compose.ui.text.style.JQAVH.qLLw0g(this.eszJ2B0a, lksRT6.eszJ2B0a) && androidx.compose.ui.text.style.Bv3FS.zPJpxWz(this.aXYSYCVY, lksRT6.aXYSYCVY) && fxz8mb.Jg4Z0Io9.ivfTYNl(this.eLbhX59K, lksRT6.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lksRT6.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lksRT6.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lksRT6.osx7Pl0E) && androidx.compose.ui.text.style.XbU7b.dUI84(this.dUI84, lksRT6.dUI84) && androidx.compose.ui.text.style.N1vNRFSd.dUI84(this.oZ7qYn, lksRT6.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, lksRT6.rjljd6i);
    }

    public final LksRT6 eszJ2B0a(int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6) {
        return new LksRT6(i10, i11, j10, gyx10a, aliKj1I, gU39Hcg, i12, i13, o5z56vt6, null);
    }

    public int hashCode() {
        int iQ1ORKN = ((((androidx.compose.ui.text.style.JQAVH.q1ORKN(this.eszJ2B0a) * 31) + androidx.compose.ui.text.style.Bv3FS.qLLw0g(this.aXYSYCVY)) * 31) + fxz8mb.Jg4Z0Io9.rjljd6i(this.eLbhX59K)) * 31;
        androidx.compose.ui.text.style.Gyx10a gyx10a = this.zDWsfFRp;
        int iHashCode = (iQ1ORKN + (gyx10a != null ? gyx10a.hashCode() : 0)) * 31;
        AliKj1I aliKj1I = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (aliKj1I != null ? aliKj1I.hashCode() : 0)) * 31;
        androidx.compose.ui.text.style.GU39Hcg gU39Hcg = this.osx7Pl0E;
        int iHashCode3 = (((((iHashCode2 + (gU39Hcg != null ? gU39Hcg.hashCode() : 0)) * 31) + androidx.compose.ui.text.style.XbU7b.qLLw0g(this.dUI84)) * 31) + androidx.compose.ui.text.style.N1vNRFSd.oZ7qYn(this.oZ7qYn)) * 31;
        androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6 = this.rjljd6i;
        return iHashCode3 + (o5z56vt6 != null ? o5z56vt6.hashCode() : 0);
    }

    public final long ivfTYNl() {
        return this.eLbhX59K;
    }

    public final int oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final androidx.compose.ui.text.style.GU39Hcg osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final LksRT6 q1ORKN(LksRT6 lksRT6) {
        return lksRT6 == null ? this : RkdvoZ.eszJ2B0a(this, lksRT6.eszJ2B0a, lksRT6.aXYSYCVY, lksRT6.eLbhX59K, lksRT6.zDWsfFRp, lksRT6.ivfTYNl, lksRT6.osx7Pl0E, lksRT6.dUI84, lksRT6.oZ7qYn, lksRT6.rjljd6i);
    }

    public final androidx.compose.ui.text.style.O5Z56VT6 qLLw0g() {
        return this.rjljd6i;
    }

    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) androidx.compose.ui.text.style.JQAVH.uTIfLNK0(this.eszJ2B0a)) + ", textDirection=" + ((Object) androidx.compose.ui.text.style.Bv3FS.q1ORKN(this.aXYSYCVY)) + ", lineHeight=" + ((Object) fxz8mb.Jg4Z0Io9.zPJpxWz(this.eLbhX59K)) + ", textIndent=" + this.zDWsfFRp + ", platformStyle=" + this.ivfTYNl + ", lineHeightStyle=" + this.osx7Pl0E + ", lineBreak=" + ((Object) androidx.compose.ui.text.style.XbU7b.q1ORKN(this.dUI84)) + ", hyphens=" + ((Object) androidx.compose.ui.text.style.N1vNRFSd.rjljd6i(this.oZ7qYn)) + ", textMotion=" + this.rjljd6i + ')';
    }

    public final int zDWsfFRp() {
        return this.dUI84;
    }

    public final androidx.compose.ui.text.style.Gyx10a zPJpxWz() {
        return this.zDWsfFRp;
    }

    public LksRT6(int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = gyx10a;
        this.ivfTYNl = aliKj1I;
        this.osx7Pl0E = gU39Hcg;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
        this.rjljd6i = o5z56vt6;
        if (fxz8mb.Jg4Z0Io9.ivfTYNl(j10, fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a()) || fxz8mb.Jg4Z0Io9.oZ7qYn(j10) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + fxz8mb.Jg4Z0Io9.oZ7qYn(j10) + ')').toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LksRT6(int i10, int i11, long j10, androidx.compose.ui.text.style.Gyx10a gyx10a, AliKj1I aliKj1I, androidx.compose.ui.text.style.GU39Hcg gU39Hcg, int i12, int i13, androidx.compose.ui.text.style.O5Z56VT6 o5z56vt6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        int iDUI84 = (i14 & 1) != 0 ? androidx.compose.ui.text.style.JQAVH.aXYSYCVY.dUI84() : i10;
        int iOsx7Pl0E = (i14 & 2) != 0 ? androidx.compose.ui.text.style.Bv3FS.aXYSYCVY.osx7Pl0E() : i11;
        long jEszJ2B0a = (i14 & 4) != 0 ? fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a() : j10;
        androidx.compose.ui.text.style.Gyx10a gyx10a2 = (i14 & 8) != 0 ? null : gyx10a;
        AliKj1I aliKj1I2 = (i14 & 16) != 0 ? null : aliKj1I;
        androidx.compose.ui.text.style.GU39Hcg gU39Hcg2 = (i14 & 32) != 0 ? null : gU39Hcg;
        int iELbhX59K = (i14 & 64) != 0 ? androidx.compose.ui.text.style.XbU7b.aXYSYCVY.eLbhX59K() : i12;
        int iELbhX59K2 = (i14 & 128) != 0 ? androidx.compose.ui.text.style.N1vNRFSd.aXYSYCVY.eLbhX59K() : i13;
        this(iDUI84, iOsx7Pl0E, jEszJ2B0a, gyx10a2, aliKj1I2, gU39Hcg2, iELbhX59K, iELbhX59K2, (i14 & 256) == 0 ? o5z56vt6 : null, null);
    }
}
