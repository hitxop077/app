package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements Lx1jI {
    public final float aXYSYCVY;

    public SFMiYa(float f10) {
        this.aXYSYCVY = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SFMiYa) && Float.compare(this.aXYSYCVY, ((SFMiYa) obj).aXYSYCVY) == 0;
    }

    @Override // androidx.compose.ui.layout.Lx1jI
    public long eszJ2B0a(long j10, long j11) {
        float f10 = this.aXYSYCVY;
        return CPitRVD.eszJ2B0a(f10, f10);
    }

    public int hashCode() {
        return Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "FixedScale(value=" + this.aXYSYCVY + ')';
    }
}
