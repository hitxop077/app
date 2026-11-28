package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AXWzg4r extends RkdvoZ {
    public static final UvR31Td vo5p9AUA = new MY3jR(AXWzg4r.class, 7);
    public final VVpVRy njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return new AXWzg4r((VVpVRy) VVpVRy.vo5p9AUA.eLbhX59K(aliKj1I));
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return new AXWzg4r((VVpVRy) VVpVRy.vo5p9AUA.zDWsfFRp(bcXKTU));
        }
    }

    public AXWzg4r(VVpVRy vVpVRy) {
        if (vVpVRy == null) {
            throw new NullPointerException("'baseGraphicString' cannot be null");
        }
        this.njNibPNp = vVpVRy;
    }

    public static AXWzg4r nyeBEo(byte[] bArr) {
        return new AXWzg4r(VVpVRy.nyeBEo(bArr));
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        VVpVRy vVpVRy = (VVpVRy) this.njNibPNp.c1pvtY();
        return vVpVRy == this.njNibPNp ? this : new AXWzg4r(vVpVRy);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        VVpVRy vVpVRy = (VVpVRy) this.njNibPNp.eImdmIyv();
        return vVpVRy == this.njNibPNp ? this : new AXWzg4r(vVpVRy);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return ~this.njNibPNp.hashCode();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 7);
        this.njNibPNp.ivfTYNl(h8UuVVi, false);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return this.njNibPNp.q1ORKN(z10);
    }

    public VVpVRy wtGiK9b() {
        return this.njNibPNp;
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof AXWzg4r) {
            return this.njNibPNp.zDWsfFRp(((AXWzg4r) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
