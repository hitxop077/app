package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ECK8f extends Jg4Z0Io9 {
    public final Jg4Z0Io9[] xINpNt2d;
    public final int zYD7SXW6;

    public ECK8f(byte[] bArr) {
        this(bArr, 1000);
    }

    public static byte[] d3penA(Jg4Z0Io9[] jg4Z0Io9Arr) {
        int length = jg4Z0Io9Arr.length;
        if (length == 0) {
            return Jg4Z0Io9.gmzPK;
        }
        if (length == 1) {
            return jg4Z0Io9Arr[0].njNibPNp;
        }
        int length2 = 0;
        for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
            length2 += jg4Z0Io9.njNibPNp.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (Jg4Z0Io9 jg4Z0Io10 : jg4Z0Io9Arr) {
            byte[] bArr2 = jg4Z0Io10.njNibPNp;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return true;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 36);
        h8UuVVi.rjljd6i(128);
        Jg4Z0Io9[] jg4Z0Io9Arr = this.xINpNt2d;
        if (jg4Z0Io9Arr == null) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.njNibPNp;
                if (i10 >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i10, this.zYD7SXW6);
                BcXKTU.d3penA(h8UuVVi, true, this.njNibPNp, i10, iMin);
                i10 += iMin;
            }
        } else {
            h8UuVVi.c1pvtY(jg4Z0Io9Arr);
        }
        h8UuVVi.rjljd6i(0);
        h8UuVVi.rjljd6i(0);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        int iQ1ORKN = z10 ? 4 : 3;
        if (this.xINpNt2d == null) {
            int length = this.njNibPNp.length;
            int i10 = this.zYD7SXW6;
            int i11 = length / i10;
            int iMyMyVU = iQ1ORKN + (BcXKTU.myMyVU(true, i10) * i11);
            int length2 = this.njNibPNp.length - (i11 * this.zYD7SXW6);
            return length2 > 0 ? iMyMyVU + BcXKTU.myMyVU(true, length2) : iMyMyVU;
        }
        int i12 = 0;
        while (true) {
            Jg4Z0Io9[] jg4Z0Io9Arr = this.xINpNt2d;
            if (i12 >= jg4Z0Io9Arr.length) {
                return iQ1ORKN;
            }
            iQ1ORKN += jg4Z0Io9Arr[i12].q1ORKN(true);
            i12++;
        }
    }

    public ECK8f(byte[] bArr, int i10) {
        this(bArr, null, i10);
    }

    public ECK8f(byte[] bArr, Jg4Z0Io9[] jg4Z0Io9Arr, int i10) {
        super(bArr);
        this.xINpNt2d = jg4Z0Io9Arr;
        this.zYD7SXW6 = i10;
    }

    public ECK8f(Jg4Z0Io9[] jg4Z0Io9Arr) {
        this(jg4Z0Io9Arr, 1000);
    }

    public ECK8f(Jg4Z0Io9[] jg4Z0Io9Arr, int i10) {
        this(d3penA(jg4Z0Io9Arr), jg4Z0Io9Arr, i10);
    }
}
