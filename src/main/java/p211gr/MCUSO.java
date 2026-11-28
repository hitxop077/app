package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class MCUSO extends AfGFIA {
    public MCUSO(int i10, int i11, int i12, XbU7b xbU7b) {
        super(i10, i11, i12, xbU7b);
    }

    @Override // p211gr.AfGFIA
    public AliKj1I baBvqf(RkdvoZ rkdvoZ) {
        return new FjjWA4N(rkdvoZ);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return dhljW() || this.zYD7SXW6.toASN1Primitive().c1pvtY().dUI84();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        RkdvoZ rkdvoZC1pvtY = this.zYD7SXW6.toASN1Primitive().c1pvtY();
        boolean zDhljW = dhljW();
        if (z10) {
            int i10 = this.vo5p9AUA;
            if (zDhljW || rkdvoZC1pvtY.dUI84()) {
                i10 |= 32;
            }
            h8UuVVi.oyaOvpOs(true, i10, this.gmzPK);
        }
        if (zDhljW) {
            h8UuVVi.qLLw0g(rkdvoZC1pvtY.q1ORKN(true));
        }
        rkdvoZC1pvtY.ivfTYNl(h8UuVVi.zDWsfFRp(), zDhljW);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        RkdvoZ rkdvoZC1pvtY = this.zYD7SXW6.toASN1Primitive().c1pvtY();
        boolean zDhljW = dhljW();
        int iQ1ORKN = rkdvoZC1pvtY.q1ORKN(zDhljW);
        if (zDhljW) {
            iQ1ORKN += H8UuVVi.osx7Pl0E(iQ1ORKN);
        }
        return iQ1ORKN + (z10 ? H8UuVVi.oZ7qYn(this.gmzPK) : 0);
    }

    public MCUSO(int i10, XbU7b xbU7b) {
        super(true, i10, xbU7b);
    }

    public MCUSO(boolean z10, int i10, XbU7b xbU7b) {
        super(z10, i10, xbU7b);
    }

    @Override // p211gr.AfGFIA, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this;
    }

    @Override // p211gr.AfGFIA, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
