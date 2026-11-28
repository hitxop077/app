package p211gr;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UByte;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ItX6BnZf extends RkdvoZ implements Iterable {
    public static final UvR31Td gmzPK = new MY3jR(ItX6BnZf.class, 17);
    public final XbU7b[] njNibPNp;
    public XbU7b[] vo5p9AUA;

    public class AAnYcst implements Enumeration {
        public int eszJ2B0a = 0;

        public AAnYcst() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.eszJ2B0a < ItX6BnZf.this.njNibPNp.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.eszJ2B0a;
            XbU7b[] xbU7bArr = ItX6BnZf.this.njNibPNp;
            if (i10 >= xbU7bArr.length) {
                throw new NoSuchElementException();
            }
            this.eszJ2B0a = i10 + 1;
            return xbU7bArr[i10];
        }
    }

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return aliKj1I.aNB31q();
        }
    }

    public ItX6BnZf() {
        XbU7b[] xbU7bArr = W7Cnq5.zDWsfFRp;
        this.njNibPNp = xbU7bArr;
        this.vo5p9AUA = xbU7bArr;
    }

    public static boolean d3penA(byte[] bArr, byte[] bArr2) {
        int i10 = bArr[0] & 223;
        int i11 = bArr2[0] & 223;
        if (i10 != i11) {
            return i10 < i11;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i12 = 1; i12 < iMin; i12++) {
            byte b10 = bArr[i12];
            byte b11 = bArr2[i12];
            if (b10 != b11) {
                return (b10 & UByte.MAX_VALUE) < (b11 & UByte.MAX_VALUE);
            }
        }
        return (bArr[iMin] & UByte.MAX_VALUE) <= (bArr2[iMin] & UByte.MAX_VALUE);
    }

    public static ItX6BnZf fk0tr(Object obj) {
        if (obj == null || (obj instanceof ItX6BnZf)) {
            return (ItX6BnZf) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof ItX6BnZf) {
                return (ItX6BnZf) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (ItX6BnZf) gmzPK.aXYSYCVY((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static void myMyVU(XbU7b[] xbU7bArr) {
        int i10;
        int length = xbU7bArr.length;
        if (length < 2) {
            return;
        }
        XbU7b xbU7b = xbU7bArr[0];
        XbU7b xbU7b2 = xbU7bArr[1];
        byte[] bArrNyeBEo = nyeBEo(xbU7b);
        byte[] bArrNyeBEo2 = nyeBEo(xbU7b2);
        if (d3penA(bArrNyeBEo2, bArrNyeBEo)) {
            xbU7b2 = xbU7b;
            xbU7b = xbU7b2;
            bArrNyeBEo2 = bArrNyeBEo;
            bArrNyeBEo = bArrNyeBEo2;
        }
        for (int i11 = 2; i11 < length; i11++) {
            XbU7b xbU7b3 = xbU7bArr[i11];
            byte[] bArrNyeBEo3 = nyeBEo(xbU7b3);
            if (d3penA(bArrNyeBEo2, bArrNyeBEo3)) {
                xbU7bArr[i11 - 2] = xbU7b;
                xbU7b = xbU7b2;
                bArrNyeBEo = bArrNyeBEo2;
                xbU7b2 = xbU7b3;
                bArrNyeBEo2 = bArrNyeBEo3;
            } else if (d3penA(bArrNyeBEo, bArrNyeBEo3)) {
                xbU7bArr[i11 - 2] = xbU7b;
                xbU7b = xbU7b3;
                bArrNyeBEo = bArrNyeBEo3;
            } else {
                int i12 = i11 - 1;
                while (true) {
                    i10 = i12 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    XbU7b xbU7b4 = xbU7bArr[i12 - 2];
                    if (d3penA(nyeBEo(xbU7b4), bArrNyeBEo3)) {
                        break;
                    }
                    xbU7bArr[i10] = xbU7b4;
                    i12 = i10;
                }
                xbU7bArr[i10] = xbU7b3;
            }
        }
        xbU7bArr[length - 2] = xbU7b;
        xbU7bArr[length - 1] = xbU7b2;
    }

    public static byte[] nyeBEo(XbU7b xbU7b) {
        try {
            return xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static ItX6BnZf wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (ItX6BnZf) gmzPK.ivfTYNl(afGFIA, z10);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        if (this.vo5p9AUA == null) {
            XbU7b[] xbU7bArr = (XbU7b[]) this.njNibPNp.clone();
            this.vo5p9AUA = xbU7bArr;
            myMyVU(xbU7bArr);
        }
        return new Ctz0A(true, this.vo5p9AUA);
    }

    public Enumeration ceTXybVl() {
        return new AAnYcst();
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return true;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return new GJpNs6(this.njNibPNp, this.vo5p9AUA);
    }

    public XbU7b egsKh(int i10) {
        return this.njNibPNp[i10];
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        int length = this.njNibPNp.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += this.njNibPNp[length].toASN1Primitive().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new wt.MY3jR.C2324MY3jR(sgXstV());
    }

    public XbU7b[] sgXstV() {
        return W7Cnq5.aXYSYCVY(this.njNibPNp);
    }

    public int size() {
        return this.njNibPNp.length;
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return SFMiYa.SMS_CONSENT_LIST_V2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.njNibPNp[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (!(rkdvoZ instanceof ItX6BnZf)) {
            return false;
        }
        ItX6BnZf itX6BnZf = (ItX6BnZf) rkdvoZ;
        int size = size();
        if (itX6BnZf.size() != size) {
            return false;
        }
        Ctz0A ctz0A = (Ctz0A) c1pvtY();
        Ctz0A ctz0A2 = (Ctz0A) itX6BnZf.c1pvtY();
        for (int i10 = 0; i10 < size; i10++) {
            RkdvoZ aSN1Primitive = ctz0A.njNibPNp[i10].toASN1Primitive();
            RkdvoZ aSN1Primitive2 = ctz0A2.njNibPNp[i10].toASN1Primitive();
            if (aSN1Primitive != aSN1Primitive2 && !aSN1Primitive.zDWsfFRp(aSN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    public ItX6BnZf(XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        XbU7b[] xbU7bArr = {xbU7b};
        this.njNibPNp = xbU7bArr;
        this.vo5p9AUA = xbU7bArr;
    }

    public ItX6BnZf(W7Cnq5 w7Cnq5, boolean z10) {
        XbU7b[] xbU7bArrDUI84;
        if (w7Cnq5 == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z10 || w7Cnq5.osx7Pl0E() < 2) {
            xbU7bArrDUI84 = w7Cnq5.dUI84();
        } else {
            xbU7bArrDUI84 = w7Cnq5.eLbhX59K();
            myMyVU(xbU7bArrDUI84);
        }
        this.njNibPNp = xbU7bArrDUI84;
        if (!z10 && xbU7bArrDUI84.length >= 2) {
            xbU7bArrDUI84 = null;
        }
        this.vo5p9AUA = xbU7bArrDUI84;
    }

    public ItX6BnZf(boolean z10, XbU7b[] xbU7bArr) {
        this.njNibPNp = xbU7bArr;
        if (!z10 && xbU7bArr.length >= 2) {
            xbU7bArr = null;
        }
        this.vo5p9AUA = xbU7bArr;
    }

    public ItX6BnZf(XbU7b[] xbU7bArr, boolean z10) {
        if (wt.MY3jR.ydGaB1bU(xbU7bArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        XbU7b[] xbU7bArrAXYSYCVY = W7Cnq5.aXYSYCVY(xbU7bArr);
        if (z10 && xbU7bArrAXYSYCVY.length >= 2) {
            myMyVU(xbU7bArrAXYSYCVY);
        }
        this.njNibPNp = xbU7bArrAXYSYCVY;
        if (!z10 && xbU7bArrAXYSYCVY.length >= 2) {
            xbU7bArr = null;
        }
        this.vo5p9AUA = xbU7bArr;
    }

    public ItX6BnZf(XbU7b[] xbU7bArr, XbU7b[] xbU7bArr2) {
        this.njNibPNp = xbU7bArr;
        this.vo5p9AUA = xbU7bArr2;
    }
}
