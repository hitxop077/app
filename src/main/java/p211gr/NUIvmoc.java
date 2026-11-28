package p211gr;

import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NUIvmoc extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new MY3jR(NUIvmoc.class, 18);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return NUIvmoc.nyeBEo(bcXKTU.egsKh());
        }
    }

    public NUIvmoc(byte[] bArr, boolean z10) {
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }

    public static NUIvmoc nyeBEo(byte[] bArr) {
        return new CPitRVD(bArr, false);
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
        h8UuVVi.yxejkub(z10, 18, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public String toString() {
        return getString();
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof NUIvmoc) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((NUIvmoc) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
