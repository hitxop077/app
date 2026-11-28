package p199gf;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class JQAVH {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public boolean eszJ2B0a;

    public JQAVH(boolean z10, boolean z11, boolean z12) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eszJ2B0a == jqavh.eszJ2B0a && this.aXYSYCVY == jqavh.aXYSYCVY && this.eLbhX59K == jqavh.eLbhX59K;
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final void ivfTYNl(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final void osx7Pl0E(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public String toString() {
        return "InstrumentHealthState(defaultInstrumentRedExists=" + this.eszJ2B0a + ", defaultInstrumentYellowExists=" + this.aXYSYCVY + ", areAllNonGreenInstruments=" + this.eLbhX59K + ")";
    }

    public final void zDWsfFRp(boolean z10) {
        this.eLbhX59K = z10;
    }

    public /* synthetic */ JQAVH(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? true : z12);
    }
}
