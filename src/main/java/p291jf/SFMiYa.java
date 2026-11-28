package p291jf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class SFMiYa {
    public final boolean aXYSYCVY;
    public boolean eLbhX59K;
    public boolean eszJ2B0a;
    public boolean zDWsfFRp;

    public SFMiYa(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
    }

    public final void aXYSYCVY(boolean z10) {
        this.eLbhX59K = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return this.eszJ2B0a == sFMiYa.eszJ2B0a && this.aXYSYCVY == sFMiYa.aXYSYCVY && this.eLbhX59K == sFMiYa.eLbhX59K && this.zDWsfFRp == sFMiYa.zDWsfFRp;
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "InstrumentUIFlags(dividerVisibility=" + this.eszJ2B0a + ", ccAnimationShown=" + this.aXYSYCVY + ", isItemSelected=" + this.eLbhX59K + ", isInstrumentStateAwaited=" + this.zDWsfFRp + ")";
    }
}
