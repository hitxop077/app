package p211gr;

import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UjGBKKw extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new MY3jR(UjGBKKw.class, 12);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return UjGBKKw.nyeBEo(bcXKTU.egsKh());
        }
    }

    public UjGBKKw(String str) {
        this(AXWzg4r.zPJpxWz(str), false);
    }

    public static UjGBKKw nyeBEo(byte[] bArr) {
        return new HUwff(bArr, false);
    }

    public static UjGBKKw wtGiK9b(Object obj) {
        if (obj == null || (obj instanceof UjGBKKw)) {
            return (UjGBKKw) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof UjGBKKw) {
                return (UjGBKKw) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (UjGBKKw) vo5p9AUA.aXYSYCVY((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    @Override // p211gr.ZKBAd
    public final String getString() {
        return AXWzg4r.eLbhX59K(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public final int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 12, this.njNibPNp);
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
        if (rkdvoZ instanceof UjGBKKw) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((UjGBKKw) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public UjGBKKw(byte[] bArr, boolean z10) {
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }
}
