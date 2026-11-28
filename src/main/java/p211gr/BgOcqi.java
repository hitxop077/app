package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class BgOcqi extends AAnYcst {
    public final AAnYcst[] xINpNt2d;
    public final int zYD7SXW6;

    public BgOcqi(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    public static byte[] myMyVU(AAnYcst[] aAnYcstArr) {
        int length = aAnYcstArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return aAnYcstArr[0].njNibPNp;
        }
        int i10 = length - 1;
        int length2 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr = aAnYcstArr[i11].njNibPNp;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = aAnYcstArr[i10].njNibPNp;
        byte b10 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b10;
        int i12 = 1;
        for (AAnYcst aAnYcst : aAnYcstArr) {
            byte[] bArr4 = aAnYcst.njNibPNp;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i12, length3);
            i12 += length3;
        }
        return bArr3;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return this.xINpNt2d != null || this.njNibPNp.length > this.zYD7SXW6;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        H8UuVVi h8UuVVi2;
        if (!dUI84()) {
            byte[] bArr = this.njNibPNp;
            IvVqPzQ.sgXstV(h8UuVVi, z10, bArr, 0, bArr.length);
            return;
        }
        h8UuVVi.rtsRj(z10, 35);
        h8UuVVi.rjljd6i(128);
        AAnYcst[] aAnYcstArr = this.xINpNt2d;
        if (aAnYcstArr == null) {
            byte[] bArr2 = this.njNibPNp;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.zYD7SXW6 - 1;
                while (i10 > i11) {
                    H8UuVVi h8UuVVi3 = h8UuVVi;
                    IvVqPzQ.myMyVU(h8UuVVi3, true, (byte) 0, this.njNibPNp, length - i10, i11);
                    i10 -= i11;
                    h8UuVVi = h8UuVVi3;
                }
                h8UuVVi2 = h8UuVVi;
                IvVqPzQ.myMyVU(h8UuVVi2, true, b10, this.njNibPNp, length - i10, i10);
            }
            h8UuVVi2.rjljd6i(0);
            h8UuVVi2.rjljd6i(0);
        }
        h8UuVVi.c1pvtY(aAnYcstArr);
        h8UuVVi2 = h8UuVVi;
        h8UuVVi2.rjljd6i(0);
        h8UuVVi2.rjljd6i(0);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        if (!dUI84()) {
            return IvVqPzQ.ydGaB1bU(z10, this.njNibPNp.length);
        }
        int iQ1ORKN = z10 ? 4 : 3;
        if (this.xINpNt2d == null) {
            byte[] bArr = this.njNibPNp;
            if (bArr.length < 2) {
                return iQ1ORKN;
            }
            int length = bArr.length - 2;
            int i10 = this.zYD7SXW6;
            int i11 = length / (i10 - 1);
            return iQ1ORKN + (IvVqPzQ.ydGaB1bU(true, i10) * i11) + IvVqPzQ.ydGaB1bU(true, this.njNibPNp.length - (i11 * (this.zYD7SXW6 - 1)));
        }
        int i12 = 0;
        while (true) {
            AAnYcst[] aAnYcstArr = this.xINpNt2d;
            if (i12 >= aAnYcstArr.length) {
                return iQ1ORKN;
            }
            iQ1ORKN += aAnYcstArr[i12].q1ORKN(true);
            i12++;
        }
    }

    public BgOcqi(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.xINpNt2d = null;
        this.zYD7SXW6 = i11;
    }

    public BgOcqi(AAnYcst[] aAnYcstArr) {
        this(aAnYcstArr, 1000);
    }

    public BgOcqi(AAnYcst[] aAnYcstArr, int i10) {
        super(myMyVU(aAnYcstArr), false);
        this.xINpNt2d = aAnYcstArr;
        this.zYD7SXW6 = i10;
    }
}
