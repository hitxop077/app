package p671w1;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public int aXYSYCVY;
    public final int eLbhX59K;
    public final AAnYcst[] eszJ2B0a;
    public final int zDWsfFRp;

    public MY3jR(int i10, int i11) {
        AAnYcst[] aAnYcstArr = new AAnYcst[i10];
        this.eszJ2B0a = aAnYcstArr;
        int length = aAnYcstArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.eszJ2B0a[i12] = new AAnYcst(((i11 + 4) * 17) + 1);
        }
        this.zDWsfFRp = i11 * 17;
        this.eLbhX59K = i10;
        this.aXYSYCVY = -1;
    }

    public byte[][] aXYSYCVY(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.eLbhX59K * i11, this.zDWsfFRp * i10);
        int i12 = this.eLbhX59K * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.eszJ2B0a[i13 / i11].aXYSYCVY(i10);
        }
        return bArr;
    }

    public void eLbhX59K() {
        this.aXYSYCVY++;
    }

    public AAnYcst eszJ2B0a() {
        return this.eszJ2B0a[this.aXYSYCVY];
    }
}
