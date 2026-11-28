package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class GJpNs6 extends ItX6BnZf {
    public int zYD7SXW6;

    public GJpNs6() {
        this.zYD7SXW6 = -1;
    }

    private int ydGaB1bU() {
        if (this.zYD7SXW6 < 0) {
            int length = this.njNibPNp.length;
            int iQ1ORKN = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iQ1ORKN += this.njNibPNp[i10].toASN1Primitive().eImdmIyv().q1ORKN(true);
            }
            this.zYD7SXW6 = iQ1ORKN;
        }
        return this.zYD7SXW6;
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 49);
        FtzTzIH2 ftzTzIH2IvfTYNl = h8UuVVi.ivfTYNl();
        int length = this.njNibPNp.length;
        int i10 = 0;
        if (this.zYD7SXW6 >= 0 || length > 16) {
            h8UuVVi.qLLw0g(ydGaB1bU());
            while (i10 < length) {
                ftzTzIH2IvfTYNl.sMxPLer(this.njNibPNp[i10].toASN1Primitive(), true);
                i10++;
            }
            return;
        }
        RkdvoZ[] rkdvoZArr = new RkdvoZ[length];
        int iQ1ORKN = 0;
        for (int i11 = 0; i11 < length; i11++) {
            RkdvoZ rkdvoZEImdmIyv = this.njNibPNp[i11].toASN1Primitive().eImdmIyv();
            rkdvoZArr[i11] = rkdvoZEImdmIyv;
            iQ1ORKN += rkdvoZEImdmIyv.q1ORKN(true);
        }
        this.zYD7SXW6 = iQ1ORKN;
        h8UuVVi.qLLw0g(iQ1ORKN);
        while (i10 < length) {
            ftzTzIH2IvfTYNl.sMxPLer(rkdvoZArr[i10], true);
            i10++;
        }
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, ydGaB1bU());
    }

    public GJpNs6(W7Cnq5 w7Cnq5) {
        super(w7Cnq5, false);
        this.zYD7SXW6 = -1;
    }

    public GJpNs6(boolean z10, XbU7b[] xbU7bArr) {
        super(z10, xbU7bArr);
        this.zYD7SXW6 = -1;
    }

    public GJpNs6(XbU7b[] xbU7bArr, XbU7b[] xbU7bArr2) {
        super(xbU7bArr, xbU7bArr2);
        this.zYD7SXW6 = -1;
    }

    @Override // p211gr.ItX6BnZf, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
