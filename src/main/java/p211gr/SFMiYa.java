package p211gr;

import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SFMiYa extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new MY3jR(SFMiYa.class, 22);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return SFMiYa.nyeBEo(bcXKTU.egsKh());
        }
    }

    public SFMiYa(String str, boolean z10) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        if (z10 && !egsKh(str)) {
            throw new IllegalArgumentException("'string' contains illegal characters");
        }
        this.njNibPNp = AXWzg4r.dUI84(str);
    }

    public static boolean egsKh(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    public static SFMiYa fk0tr(Object obj) {
        if (obj == null || (obj instanceof SFMiYa)) {
            return (SFMiYa) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof SFMiYa) {
                return (SFMiYa) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (SFMiYa) vo5p9AUA.aXYSYCVY((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static SFMiYa nyeBEo(byte[] bArr) {
        return new VaiTyLF(bArr, false);
    }

    public static SFMiYa wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (SFMiYa) vo5p9AUA.ivfTYNl(afGFIA, z10);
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
        h8UuVVi.yxejkub(z10, 22, this.njNibPNp);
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
        if (rkdvoZ instanceof SFMiYa) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((SFMiYa) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public SFMiYa(byte[] bArr, boolean z10) {
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }
}
