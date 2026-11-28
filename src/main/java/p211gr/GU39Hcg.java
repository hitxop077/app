package p211gr;

import java.math.BigInteger;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends RkdvoZ {
    public static final UvR31Td gmzPK = new MY3jR(GU39Hcg.class, 10);
    public static final GU39Hcg[] zYD7SXW6 = new GU39Hcg[12];
    public final byte[] njNibPNp;
    public final int vo5p9AUA;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return GU39Hcg.nyeBEo(bcXKTU.egsKh(), false);
        }
    }

    public GU39Hcg(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.njNibPNp = BigInteger.valueOf(i10).toByteArray();
        this.vo5p9AUA = 0;
    }

    public static GU39Hcg fk0tr(Object obj) {
        if (obj == null || (obj instanceof GU39Hcg)) {
            return (GU39Hcg) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (GU39Hcg) gmzPK.aXYSYCVY((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static GU39Hcg nyeBEo(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new GU39Hcg(bArr, z10);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i10 = bArr[0] & UByte.MAX_VALUE;
        GU39Hcg[] gU39HcgArr = zYD7SXW6;
        if (i10 >= gU39HcgArr.length) {
            return new GU39Hcg(bArr, z10);
        }
        GU39Hcg gU39Hcg = gU39HcgArr[i10];
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        GU39Hcg gU39Hcg2 = new GU39Hcg(bArr, z10);
        gU39HcgArr[i10] = gU39Hcg2;
        return gU39Hcg2;
    }

    public static GU39Hcg wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (GU39Hcg) gmzPK.ivfTYNl(afGFIA, z10);
    }

    public int ceTXybVl() {
        byte[] bArr = this.njNibPNp;
        int length = bArr.length;
        int i10 = this.vo5p9AUA;
        if (length - i10 <= 4) {
            return VI3TfJlk.ydGaB1bU(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    public BigInteger egsKh() {
        return new BigInteger(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 10, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof GU39Hcg) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((GU39Hcg) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public GU39Hcg(byte[] bArr, boolean z10) {
        if (VI3TfJlk.fIz14cTt(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & ByteCompanionObject.MIN_VALUE) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
        this.vo5p9AUA = VI3TfJlk.yiLiUsMh(bArr);
    }
}
