package p521r1;

import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW extends GU39Hcg {
    public HicDZW(MY3jR mY3jR) {
        super(mY3jR);
    }

    public abstract void oZ7qYn(StringBuilder sb2, int i10);

    public abstract int rjljd6i(int i10);

    public final void zPJpxWz(StringBuilder sb2, int i10, int i11) {
        int iOsx7Pl0E = aXYSYCVY().osx7Pl0E(i10, i11);
        oZ7qYn(sb2, iOsx7Pl0E);
        int iRjljd6i = rjljd6i(iOsx7Pl0E);
        int i12 = 100000;
        for (int i13 = 0; i13 < 5; i13++) {
            if (iRjljd6i / i12 == 0) {
                sb2.append('0');
            }
            i12 /= 10;
        }
        sb2.append(iRjljd6i);
    }
}
