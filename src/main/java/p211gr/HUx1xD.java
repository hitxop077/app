package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class HUx1xD extends AliKj1I {
    public int gmzPK;

    public HUx1xD() {
        this.gmzPK = -1;
    }

    private int sVizei() {
        if (this.gmzPK < 0) {
            int length = this.njNibPNp.length;
            int iQ1ORKN = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iQ1ORKN += this.njNibPNp[i10].toASN1Primitive().eImdmIyv().q1ORKN(true);
            }
            this.gmzPK = iQ1ORKN;
        }
        return this.gmzPK;
    }

    @Override // p211gr.AliKj1I
    public ItX6BnZf aNB31q() {
        return new GJpNs6(false, fIz14cTt());
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 48);
        FtzTzIH2 ftzTzIH2IvfTYNl = h8UuVVi.ivfTYNl();
        int length = this.njNibPNp.length;
        int i10 = 0;
        if (this.gmzPK >= 0 || length > 16) {
            h8UuVVi.qLLw0g(sVizei());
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
        this.gmzPK = iQ1ORKN;
        h8UuVVi.qLLw0g(iQ1ORKN);
        while (i10 < length) {
            ftzTzIH2IvfTYNl.sMxPLer(rkdvoZArr[i10], true);
            i10++;
        }
    }

    @Override // p211gr.AliKj1I
    public AAnYcst myMyVU() {
        return new IvVqPzQ(BgOcqi.myMyVU(nyeBEo()), false);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, sVizei());
    }

    @Override // p211gr.AliKj1I
    public JQAVH sgXstV() {
        return new PI2oT3rO(this);
    }

    @Override // p211gr.AliKj1I
    public Jg4Z0Io9 ydGaB1bU() {
        return new BcXKTU(ECK8f.d3penA(wtGiK9b()));
    }

    public HUx1xD(XbU7b xbU7b) {
        super(xbU7b);
        this.gmzPK = -1;
    }

    public HUx1xD(W7Cnq5 w7Cnq5) {
        super(w7Cnq5);
        this.gmzPK = -1;
    }

    public HUx1xD(XbU7b[] xbU7bArr) {
        super(xbU7bArr);
        this.gmzPK = -1;
    }

    public HUx1xD(XbU7b[] xbU7bArr, boolean z10) {
        super(xbU7bArr, z10);
        this.gmzPK = -1;
    }

    @Override // p211gr.AliKj1I, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
