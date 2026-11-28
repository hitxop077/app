package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DrXCNOo9 extends AfGFIA {
    public DrXCNOo9(int i10, int i11, int i12, XbU7b xbU7b) {
        super(i10, i11, i12, xbU7b);
    }

    @Override // p211gr.AfGFIA
    public AliKj1I baBvqf(RkdvoZ rkdvoZ) {
        return new ZQB7k(rkdvoZ);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return dhljW() || this.zYD7SXW6.toASN1Primitive().dUI84();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        RkdvoZ aSN1Primitive = this.zYD7SXW6.toASN1Primitive();
        boolean zDhljW = dhljW();
        if (z10) {
            int i10 = this.vo5p9AUA;
            if (zDhljW || aSN1Primitive.dUI84()) {
                i10 |= 32;
            }
            h8UuVVi.oyaOvpOs(true, i10, this.gmzPK);
        }
        if (!zDhljW) {
            aSN1Primitive.ivfTYNl(h8UuVVi, false);
            return;
        }
        h8UuVVi.rjljd6i(128);
        aSN1Primitive.ivfTYNl(h8UuVVi, true);
        h8UuVVi.rjljd6i(0);
        h8UuVVi.rjljd6i(0);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        RkdvoZ aSN1Primitive = this.zYD7SXW6.toASN1Primitive();
        boolean zDhljW = dhljW();
        int iQ1ORKN = aSN1Primitive.q1ORKN(zDhljW);
        if (zDhljW) {
            iQ1ORKN += 3;
        }
        return iQ1ORKN + (z10 ? H8UuVVi.oZ7qYn(this.gmzPK) : 0);
    }

    public DrXCNOo9(boolean z10, int i10, XbU7b xbU7b) {
        super(z10, i10, xbU7b);
    }
}
