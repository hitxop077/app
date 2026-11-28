package p211gr;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class FtzTzIH2 extends H8UuVVi {
    public FtzTzIH2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p211gr.H8UuVVi
    public void c1pvtY(RkdvoZ[] rkdvoZArr) {
        for (RkdvoZ rkdvoZ : rkdvoZArr) {
            rkdvoZ.eImdmIyv().ivfTYNl(this, true);
        }
    }

    @Override // p211gr.H8UuVVi
    public void q1ORKN(XbU7b[] xbU7bArr) {
        for (XbU7b xbU7b : xbU7bArr) {
            xbU7b.toASN1Primitive().eImdmIyv().ivfTYNl(this, true);
        }
    }

    @Override // p211gr.H8UuVVi
    public void sMxPLer(RkdvoZ rkdvoZ, boolean z10) {
        rkdvoZ.eImdmIyv().ivfTYNl(this, z10);
    }

    @Override // p211gr.H8UuVVi
    public FtzTzIH2 ivfTYNl() {
        return this;
    }
}
