package xg1i86h;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd ivfTYNl = new N1vNRFSd(0, 0, 0, 0);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Insets eszJ2B0a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    public N1vNRFSd(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
    }

    public static N1vNRFSd aXYSYCVY(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        return eLbhX59K(Math.min(n1vNRFSd.eszJ2B0a, n1vNRFSd2.eszJ2B0a), Math.min(n1vNRFSd.aXYSYCVY, n1vNRFSd2.aXYSYCVY), Math.min(n1vNRFSd.eLbhX59K, n1vNRFSd2.eLbhX59K), Math.min(n1vNRFSd.zDWsfFRp, n1vNRFSd2.zDWsfFRp));
    }

    public static N1vNRFSd eLbhX59K(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? ivfTYNl : new N1vNRFSd(i10, i11, i12, i13);
    }

    public static N1vNRFSd eszJ2B0a(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        return eLbhX59K(Math.max(n1vNRFSd.eszJ2B0a, n1vNRFSd2.eszJ2B0a), Math.max(n1vNRFSd.aXYSYCVY, n1vNRFSd2.aXYSYCVY), Math.max(n1vNRFSd.eLbhX59K, n1vNRFSd2.eLbhX59K), Math.max(n1vNRFSd.zDWsfFRp, n1vNRFSd2.zDWsfFRp));
    }

    public static N1vNRFSd ivfTYNl(Insets insets) {
        return eLbhX59K(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static N1vNRFSd zDWsfFRp(Rect rect) {
        return eLbhX59K(rect.left, rect.top, rect.right, rect.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || N1vNRFSd.class != obj.getClass()) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.zDWsfFRp == n1vNRFSd.zDWsfFRp && this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.eLbhX59K == n1vNRFSd.eLbhX59K && this.aXYSYCVY == n1vNRFSd.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp;
    }

    public Insets osx7Pl0E() {
        return MY3jR.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }

    public String toString() {
        return "Insets{left=" + this.eszJ2B0a + ", top=" + this.aXYSYCVY + ", right=" + this.eLbhX59K + ", bottom=" + this.zDWsfFRp + '}';
    }
}
