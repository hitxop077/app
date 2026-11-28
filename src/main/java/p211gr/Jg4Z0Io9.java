package p211gr;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import wt.AXWzg4r;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 extends RkdvoZ implements XR9Xco {
    public byte[] njNibPNp;
    public static final UvR31Td vo5p9AUA = new MY3jR(Jg4Z0Io9.class, 4);
    public static final byte[] gmzPK = new byte[0];

    public Jg4Z0Io9(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.njNibPNp = bArr;
    }

    public static Jg4Z0Io9 fk0tr(Object obj) {
        if (obj == null || (obj instanceof Jg4Z0Io9)) {
            return (Jg4Z0Io9) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof Jg4Z0Io9) {
                return (Jg4Z0Io9) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (Jg4Z0Io9) vo5p9AUA.aXYSYCVY((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static Jg4Z0Io9 nyeBEo(byte[] bArr) {
        return new BcXKTU(bArr);
    }

    public static Jg4Z0Io9 wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (Jg4Z0Io9) vo5p9AUA.ivfTYNl(afGFIA, z10);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new BcXKTU(this.njNibPNp);
    }

    public int ceTXybVl() {
        return egsKh().length;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return new BcXKTU(this.njNibPNp);
    }

    public byte[] egsKh() {
        return this.njNibPNp;
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return toASN1Primitive();
    }

    @Override // p211gr.XR9Xco
    public InputStream getOctetStream() {
        return new ByteArrayInputStream(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(egsKh());
    }

    public String toString() {
        return "#" + AXWzg4r.aXYSYCVY(XbU7b.zDWsfFRp(this.njNibPNp));
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof Jg4Z0Io9) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((Jg4Z0Io9) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return aliKj1I.ydGaB1bU();
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return bcXKTU;
        }
    }
}
