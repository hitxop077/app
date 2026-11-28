package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ZQB7k extends AliKj1I {
    public ZQB7k() {
    }

    @Override // p211gr.AliKj1I
    public ItX6BnZf aNB31q() {
        return new VX4rr(false, fIz14cTt());
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.jAM6dcNA(z10, 48, this.njNibPNp);
    }

    @Override // p211gr.AliKj1I
    public AAnYcst myMyVU() {
        return new BgOcqi(nyeBEo());
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        int iQ1ORKN = z10 ? 4 : 3;
        int length = this.njNibPNp.length;
        for (int i10 = 0; i10 < length; i10++) {
            iQ1ORKN += this.njNibPNp[i10].toASN1Primitive().q1ORKN(true);
        }
        return iQ1ORKN;
    }

    @Override // p211gr.AliKj1I
    public JQAVH sgXstV() {
        return ((AliKj1I) eImdmIyv()).sgXstV();
    }

    @Override // p211gr.AliKj1I
    public Jg4Z0Io9 ydGaB1bU() {
        return new ECK8f(wtGiK9b());
    }

    public ZQB7k(XbU7b xbU7b) {
        super(xbU7b);
    }

    public ZQB7k(W7Cnq5 w7Cnq5) {
        super(w7Cnq5);
    }

    public ZQB7k(XbU7b[] xbU7bArr) {
        super(xbU7bArr);
    }
}
