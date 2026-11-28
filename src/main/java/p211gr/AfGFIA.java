package p211gr;

import java.io.IOException;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AfGFIA extends RkdvoZ implements XbU7b, XaeRKn {
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final XbU7b zYD7SXW6;

    public AfGFIA(int i10, int i11, int i12, XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i11 == 0 || (i11 & 192) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        }
        this.njNibPNp = xbU7b instanceof N1vNRFSd ? 1 : i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = xbU7b;
    }

    public static RkdvoZ ceTXybVl(int i10, int i11, W7Cnq5 w7Cnq5) {
        return w7Cnq5.osx7Pl0E() == 1 ? new DrXCNOo9(3, i10, i11, w7Cnq5.zDWsfFRp(0)) : new DrXCNOo9(4, i10, i11, Kuh1mAB7.eszJ2B0a(w7Cnq5));
    }

    public static RkdvoZ d3penA(int i10, int i11, byte[] bArr) {
        return new FOuNY(4, i10, i11, new BcXKTU(bArr));
    }

    public static RkdvoZ egsKh(int i10, int i11, W7Cnq5 w7Cnq5) {
        return w7Cnq5.osx7Pl0E() == 1 ? new FOuNY(3, i10, i11, w7Cnq5.zDWsfFRp(0)) : new FOuNY(4, i10, i11, IGmZk.eszJ2B0a(w7Cnq5));
    }

    public static AfGFIA fk0tr(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof AfGFIA) {
            return (AfGFIA) rkdvoZ;
        }
        throw new IllegalStateException("unexpected object: " + rkdvoZ.getClass().getName());
    }

    public static AfGFIA hOK23P5(Object obj) {
        if (obj == null || (obj instanceof AfGFIA)) {
            return (AfGFIA) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof AfGFIA) {
                return (AfGFIA) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return fk0tr(RkdvoZ.sMxPLer((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static AfGFIA nyeBEo(AfGFIA afGFIA, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException("this method not valid for implicitly tagged tagged objects");
        }
        if (afGFIA != null) {
            return afGFIA;
        }
        throw new NullPointerException("'taggedObject' cannot be null");
    }

    public static AfGFIA sVizei(AfGFIA afGFIA, boolean z10) {
        return QLaNltKD.zDWsfFRp(nyeBEo(afGFIA, z10));
    }

    public static AfGFIA wtGiK9b(Object obj) {
        if (obj != null) {
            return hOK23P5(obj);
        }
        throw new NullPointerException("'obj' cannot be null");
    }

    public static AfGFIA yiLiUsMh(Object obj, int i10) {
        return QLaNltKD.aXYSYCVY(wtGiK9b(obj), i10);
    }

    public O5Z56VT6 aNB31q() {
        if (!dhljW()) {
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        XbU7b xbU7b = this.zYD7SXW6;
        return xbU7b instanceof O5Z56VT6 ? (O5Z56VT6) xbU7b : xbU7b.toASN1Primitive();
    }

    public boolean akPTh9t(int i10) {
        return this.vo5p9AUA == 128 && this.gmzPK == i10;
    }

    public abstract AliKj1I baBvqf(RkdvoZ rkdvoZ);

    public int bzHsCEa() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new MCUSO(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public boolean dhljW() {
        int i10 = this.njNibPNp;
        return i10 == 1 || i10 == 3;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return new FOuNY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public AfGFIA fIz14cTt() {
        if (dhljW()) {
            return fk0tr(this.zYD7SXW6.toASN1Primitive());
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return (((this.vo5p9AUA * 7919) ^ this.gmzPK) ^ (dhljW() ? 15 : 240)) ^ this.zYD7SXW6.toASN1Primitive().hashCode();
    }

    public int kOOHmYh() {
        return this.gmzPK;
    }

    public O5Z56VT6 myMyVU() {
        XbU7b xbU7b = this.zYD7SXW6;
        return xbU7b instanceof O5Z56VT6 ? (O5Z56VT6) xbU7b : xbU7b.toASN1Primitive();
    }

    public boolean oqgjooY(int i10) {
        return this.vo5p9AUA == i10;
    }

    public boolean pXVfQS() {
        int i10 = this.njNibPNp;
        return i10 == 3 || i10 == 4;
    }

    public RkdvoZ sgXstV(boolean z10, int i10) {
        UvR31Td uvR31TdEszJ2B0a = O0DWnU.eszJ2B0a(i10);
        if (uvR31TdEszJ2B0a != null) {
            return ydGaB1bU(z10, uvR31TdEszJ2B0a);
        }
        throw new IllegalArgumentException("unsupported UNIVERSAL tag number: " + i10);
    }

    public String toString() {
        return QLaNltKD.dUI84(this.vo5p9AUA, this.gmzPK) + this.zYD7SXW6;
    }

    public boolean wZvYQ() {
        return this.vo5p9AUA == 128;
    }

    public RkdvoZ ydGaB1bU(boolean z10, UvR31Td uvR31Td) {
        if (z10) {
            if (dhljW()) {
                return uvR31Td.eszJ2B0a(this.zYD7SXW6.toASN1Primitive());
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        if (1 == this.njNibPNp) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        RkdvoZ aSN1Primitive = this.zYD7SXW6.toASN1Primitive();
        int i10 = this.njNibPNp;
        if (i10 == 3) {
            return uvR31Td.eLbhX59K(baBvqf(aSN1Primitive));
        }
        if (i10 != 4) {
            return uvR31Td.eszJ2B0a(aSN1Primitive);
        }
        return aSN1Primitive instanceof AliKj1I ? uvR31Td.eLbhX59K((AliKj1I) aSN1Primitive) : uvR31Td.zDWsfFRp((BcXKTU) aSN1Primitive);
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (!(rkdvoZ instanceof AfGFIA)) {
            return false;
        }
        AfGFIA afGFIA = (AfGFIA) rkdvoZ;
        if (this.gmzPK != afGFIA.gmzPK || this.vo5p9AUA != afGFIA.vo5p9AUA) {
            return false;
        }
        if (this.njNibPNp != afGFIA.njNibPNp && dhljW() != afGFIA.dhljW()) {
            return false;
        }
        RkdvoZ aSN1Primitive = this.zYD7SXW6.toASN1Primitive();
        RkdvoZ aSN1Primitive2 = afGFIA.zYD7SXW6.toASN1Primitive();
        if (aSN1Primitive == aSN1Primitive2) {
            return true;
        }
        if (dhljW()) {
            return aSN1Primitive.zDWsfFRp(aSN1Primitive2);
        }
        try {
            return MY3jR.eLbhX59K(getEncoded(), afGFIA.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    public AfGFIA(boolean z10, int i10, int i11, XbU7b xbU7b) {
        this(z10 ? 1 : 2, i10, i11, xbU7b);
    }

    public AfGFIA(boolean z10, int i10, XbU7b xbU7b) {
        this(z10, 128, i10, xbU7b);
    }

    @Override // p211gr.XaeRKn
    public final RkdvoZ getLoadedObject() {
        return this;
    }
}
