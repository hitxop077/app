package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    public QLaNltKD(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QLaNltKD)) {
            return false;
        }
        QLaNltKD qLaNltKD = (QLaNltKD) obj;
        return this.eszJ2B0a == qLaNltKD.eszJ2B0a && this.aXYSYCVY == qLaNltKD.aXYSYCVY && this.eLbhX59K == qLaNltKD.eLbhX59K && this.zDWsfFRp == qLaNltKD.zDWsfFRp;
    }

    public final int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp;
    }

    public String toString() {
        return "InsetsValues(left=" + this.eszJ2B0a + ", top=" + this.aXYSYCVY + ", right=" + this.eLbhX59K + ", bottom=" + this.zDWsfFRp + ')';
    }

    public final int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
