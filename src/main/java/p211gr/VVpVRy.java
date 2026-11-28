package p211gr;

import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VVpVRy extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new MY3jR(VVpVRy.class, 25);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return VVpVRy.nyeBEo(bcXKTU.egsKh());
        }
    }

    public VVpVRy(byte[] bArr, boolean z10) {
        if (bArr == null) {
            throw new NullPointerException("'contents' cannot be null");
        }
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }

    public static VVpVRy nyeBEo(byte[] bArr) {
        return new PNhZ1c(bArr, false);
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
        h8UuVVi.yxejkub(z10, 25, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof VVpVRy) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((VVpVRy) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
