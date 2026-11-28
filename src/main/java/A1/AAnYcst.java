package A1;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final byte[][] eszJ2B0a;

    public AAnYcst(int i10, int i11) {
        this.eszJ2B0a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public byte aXYSYCVY(int i10, int i11) {
        return this.eszJ2B0a[i11][i10];
    }

    public void dUI84(int i10, int i11, boolean z10) {
        this.eszJ2B0a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public byte[][] eLbhX59K() {
        return this.eszJ2B0a;
    }

    public void eszJ2B0a(byte b10) {
        for (byte[] bArr : this.eszJ2B0a) {
            Arrays.fill(bArr, b10);
        }
    }

    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public void osx7Pl0E(int i10, int i11, int i12) {
        this.eszJ2B0a[i11][i10] = (byte) i12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.aXYSYCVY * 2 * this.eLbhX59K) + 2);
        for (int i10 = 0; i10 < this.eLbhX59K; i10++) {
            byte[] bArr = this.eszJ2B0a[i10];
            for (int i11 = 0; i11 < this.aXYSYCVY; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
