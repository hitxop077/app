package t3jmd7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Qq2TyU2J {
    public static boolean aXYSYCVY(int i10, int i11) {
        if (i10 == 0) {
            return true;
        }
        if (i10 != 1) {
            return i10 == 2 && (i11 & 2) != 0;
        }
        return (i11 & 1) != 0;
    }

    public static int eszJ2B0a(int i10, int i11) {
        for (int i12 = 1; i12 <= 2; i12++) {
            int i13 = (i10 + i12) % 3;
            if (aXYSYCVY(i13, i11)) {
                return i13;
            }
        }
        return i10;
    }
}
