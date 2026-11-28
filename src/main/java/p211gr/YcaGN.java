package p211gr;

import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class YcaGN extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new MY3jR(YcaGN.class, 21);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return YcaGN.nyeBEo(bcXKTU.egsKh());
        }
    }

    public YcaGN(byte[] bArr, boolean z10) {
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }

    public static YcaGN nyeBEo(byte[] bArr) {
        return new ANa7XE(bArr, false);
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    @Override // p211gr.ZKBAd
    public final String getString() {
        return AXWzg4r.aXYSYCVY(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public final int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 21, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof YcaGN) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((YcaGN) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
