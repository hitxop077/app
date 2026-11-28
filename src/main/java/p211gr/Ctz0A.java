package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class Ctz0A extends ItX6BnZf {
    public int zYD7SXW6;

    public Ctz0A() {
        this.zYD7SXW6 = -1;
    }

    private int aNB31q() {
        if (this.zYD7SXW6 < 0) {
            int length = this.njNibPNp.length;
            int iQ1ORKN = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iQ1ORKN += this.njNibPNp[i10].toASN1Primitive().c1pvtY().q1ORKN(true);
            }
            this.zYD7SXW6 = iQ1ORKN;
        }
        return this.zYD7SXW6;
    }

    public static boolean ydGaB1bU(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    @Override // p211gr.ItX6BnZf, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this.vo5p9AUA != null ? this : super.c1pvtY();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 49);
        Wg91SLQ wg91SLQZDWsfFRp = h8UuVVi.zDWsfFRp();
        int length = this.njNibPNp.length;
        int i10 = 0;
        if (this.zYD7SXW6 >= 0 || length > 16) {
            h8UuVVi.qLLw0g(aNB31q());
            while (i10 < length) {
                this.njNibPNp[i10].toASN1Primitive().c1pvtY().ivfTYNl(wg91SLQZDWsfFRp, true);
                i10++;
            }
            return;
        }
        RkdvoZ[] rkdvoZArr = new RkdvoZ[length];
        int iQ1ORKN = 0;
        for (int i11 = 0; i11 < length; i11++) {
            RkdvoZ rkdvoZC1pvtY = this.njNibPNp[i11].toASN1Primitive().c1pvtY();
            rkdvoZArr[i11] = rkdvoZC1pvtY;
            iQ1ORKN += rkdvoZC1pvtY.q1ORKN(true);
        }
        this.zYD7SXW6 = iQ1ORKN;
        h8UuVVi.qLLw0g(iQ1ORKN);
        while (i10 < length) {
            rkdvoZArr[i10].ivfTYNl(wg91SLQZDWsfFRp, true);
            i10++;
        }
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, aNB31q());
    }

    public Ctz0A(XbU7b xbU7b) {
        super(xbU7b);
        this.zYD7SXW6 = -1;
    }

    public Ctz0A(W7Cnq5 w7Cnq5) {
        super(w7Cnq5, true);
        this.zYD7SXW6 = -1;
    }

    public Ctz0A(boolean z10, XbU7b[] xbU7bArr) {
        super(ydGaB1bU(z10), xbU7bArr);
        this.zYD7SXW6 = -1;
    }

    public Ctz0A(XbU7b[] xbU7bArr) {
        super(xbU7bArr, true);
        this.zYD7SXW6 = -1;
    }

    @Override // p211gr.ItX6BnZf, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
