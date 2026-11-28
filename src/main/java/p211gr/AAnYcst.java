package p211gr;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst extends RkdvoZ implements ZKBAd, RFQ3AA8 {
    public final byte[] njNibPNp;
    public static final UvR31Td vo5p9AUA = new MY3jR(AAnYcst.class, 3);
    public static final char[] gmzPK = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return aliKj1I.myMyVU();
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return AAnYcst.nyeBEo(bcXKTU.egsKh());
        }
    }

    public AAnYcst(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.njNibPNp = wt.MY3jR.aNB31q(bArr, (byte) i10);
    }

    public static AAnYcst egsKh(Object obj) {
        if (obj == null || (obj instanceof AAnYcst)) {
            return (AAnYcst) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof AAnYcst) {
                return (AAnYcst) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AAnYcst) vo5p9AUA.aXYSYCVY((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static AAnYcst fk0tr(AfGFIA afGFIA, boolean z10) {
        return (AAnYcst) vo5p9AUA.ivfTYNl(afGFIA, z10);
    }

    public static AAnYcst nyeBEo(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i10 = bArr[0] & UByte.MAX_VALUE;
        if (i10 > 0) {
            if (i10 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b10 = bArr[length - 1];
            if (b10 != ((byte) ((255 << i10) & b10))) {
                return new IvVqPzQ(bArr, false);
            }
        }
        return new CuakH3s9(bArr, false);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new CuakH3s9(this.njNibPNp, false);
    }

    public byte[] ceTXybVl() {
        byte[] bArr = this.njNibPNp;
        if (bArr[0] == 0) {
            return wt.MY3jR.c1pvtY(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public int d3penA() {
        int iMin = Math.min(5, this.njNibPNp.length - 1);
        int i10 = 0;
        for (int i11 = 1; i11 < iMin; i11++) {
            i10 |= (255 & this.njNibPNp[i11]) << ((i11 - 1) * 8);
        }
        if (1 > iMin || iMin >= 5) {
            return i10;
        }
        byte[] bArr = this.njNibPNp;
        return ((((byte) (bArr[iMin] & (255 << (bArr[0] & UByte.MAX_VALUE)))) & UByte.MAX_VALUE) << ((iMin - 1) * 8)) | i10;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return new IvVqPzQ(this.njNibPNp, false);
    }

    @Override // p211gr.RFQ3AA8
    public InputStream getBitStream() {
        byte[] bArr = this.njNibPNp;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return toASN1Primitive();
    }

    @Override // p211gr.RFQ3AA8
    public int getPadBits() {
        return this.njNibPNp[0] & UByte.MAX_VALUE;
    }

    @Override // p211gr.ZKBAd
    public String getString() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i10 = 0; i10 != encoded.length; i10++) {
                byte b10 = encoded[i10];
                char[] cArr = gmzPK;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new LksRT6("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        byte[] bArr = this.njNibPNp;
        if (bArr.length < 2) {
            return 1;
        }
        int i10 = bArr[0] & UByte.MAX_VALUE;
        int length = bArr.length - 1;
        return (wt.MY3jR.egsKh(bArr, 0, length) * 257) ^ ((byte) ((255 << i10) & bArr[length]));
    }

    public String toString() {
        return getString();
    }

    public byte[] wtGiK9b() {
        byte[] bArr = this.njNibPNp;
        if (bArr.length == 1) {
            return Jg4Z0Io9.gmzPK;
        }
        int i10 = bArr[0] & UByte.MAX_VALUE;
        byte[] bArrC1pvtY = wt.MY3jR.c1pvtY(bArr, 1, bArr.length);
        int length = bArrC1pvtY.length - 1;
        bArrC1pvtY[length] = (byte) (((byte) (255 << i10)) & bArrC1pvtY[length]);
        return bArrC1pvtY;
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (!(rkdvoZ instanceof AAnYcst)) {
            return false;
        }
        byte[] bArr = this.njNibPNp;
        byte[] bArr2 = ((AAnYcst) rkdvoZ).njNibPNp;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i10 = length - 1;
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        int i12 = 255 << (bArr[0] & UByte.MAX_VALUE);
        return ((byte) (bArr[i10] & i12)) == ((byte) (bArr2[i10] & i12));
    }

    public AAnYcst(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i10 = bArr[0] & UByte.MAX_VALUE;
            if (i10 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i10 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.njNibPNp = bArr;
    }
}
