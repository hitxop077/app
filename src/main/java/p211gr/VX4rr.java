package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class VX4rr extends ItX6BnZf {
    public VX4rr() {
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.jAM6dcNA(z10, 49, this.njNibPNp);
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

    public VX4rr(W7Cnq5 w7Cnq5) {
        super(w7Cnq5, false);
    }

    public VX4rr(boolean z10, XbU7b[] xbU7bArr) {
        super(z10, xbU7bArr);
    }
}
