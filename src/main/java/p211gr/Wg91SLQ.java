package p211gr;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Wg91SLQ extends FtzTzIH2 {
    public Wg91SLQ(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p211gr.FtzTzIH2, p211gr.H8UuVVi
    public void c1pvtY(RkdvoZ[] rkdvoZArr) {
        for (RkdvoZ rkdvoZ : rkdvoZArr) {
            rkdvoZ.c1pvtY().ivfTYNl(this, true);
        }
    }

    @Override // p211gr.FtzTzIH2, p211gr.H8UuVVi
    public void q1ORKN(XbU7b[] xbU7bArr) {
        for (XbU7b xbU7b : xbU7bArr) {
            xbU7b.toASN1Primitive().c1pvtY().ivfTYNl(this, true);
        }
    }

    @Override // p211gr.FtzTzIH2, p211gr.H8UuVVi
    public void sMxPLer(RkdvoZ rkdvoZ, boolean z10) {
        rkdvoZ.c1pvtY().ivfTYNl(this, z10);
    }

    @Override // p211gr.H8UuVVi
    public Wg91SLQ zDWsfFRp() {
        return this;
    }
}
