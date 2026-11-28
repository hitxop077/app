package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class FOuNY extends AfGFIA {
    public FOuNY(int i10, int i11, int i12, XbU7b xbU7b) {
        super(i10, i11, i12, xbU7b);
    }

    @Override // p211gr.AfGFIA
    public AliKj1I baBvqf(RkdvoZ rkdvoZ) {
        return new HUx1xD(rkdvoZ);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return dhljW() || this.zYD7SXW6.toASN1Primitive().eImdmIyv().dUI84();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        RkdvoZ rkdvoZEImdmIyv = this.zYD7SXW6.toASN1Primitive().eImdmIyv();
        boolean zDhljW = dhljW();
        if (z10) {
            int i10 = this.vo5p9AUA;
            if (zDhljW || rkdvoZEImdmIyv.dUI84()) {
                i10 |= 32;
            }
            h8UuVVi.oyaOvpOs(true, i10, this.gmzPK);
        }
        if (zDhljW) {
            h8UuVVi.qLLw0g(rkdvoZEImdmIyv.q1ORKN(true));
        }
        rkdvoZEImdmIyv.ivfTYNl(h8UuVVi.ivfTYNl(), zDhljW);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        RkdvoZ rkdvoZEImdmIyv = this.zYD7SXW6.toASN1Primitive().eImdmIyv();
        boolean zDhljW = dhljW();
        int iQ1ORKN = rkdvoZEImdmIyv.q1ORKN(zDhljW);
        if (zDhljW) {
            iQ1ORKN += H8UuVVi.osx7Pl0E(iQ1ORKN);
        }
        return iQ1ORKN + (z10 ? H8UuVVi.oZ7qYn(this.gmzPK) : 0);
    }

    public FOuNY(boolean z10, int i10, XbU7b xbU7b) {
        super(z10, i10, xbU7b);
    }

    @Override // p211gr.AfGFIA, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
