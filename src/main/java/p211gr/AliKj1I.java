package p211gr;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AliKj1I extends RkdvoZ implements Iterable {
    public static final UvR31Td vo5p9AUA = new MY3jR(AliKj1I.class, 16);
    public XbU7b[] njNibPNp;

    public class AAnYcst implements Enumeration {
        public int eszJ2B0a = 0;

        public AAnYcst() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.eszJ2B0a < AliKj1I.this.njNibPNp.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.eszJ2B0a;
            XbU7b[] xbU7bArr = AliKj1I.this.njNibPNp;
            if (i10 >= xbU7bArr.length) {
                throw new NoSuchElementException();
            }
            this.eszJ2B0a = i10 + 1;
            return xbU7bArr[i10];
        }
    }

    public AliKj1I() {
        this.njNibPNp = W7Cnq5.zDWsfFRp;
    }

    public static AliKj1I egsKh(Object obj) {
        if (obj == null || (obj instanceof AliKj1I)) {
            return (AliKj1I) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof AliKj1I) {
                return (AliKj1I) aSN1Primitive;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AliKj1I) vo5p9AUA.aXYSYCVY((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static AliKj1I fk0tr(AfGFIA afGFIA, boolean z10) {
        return (AliKj1I) vo5p9AUA.ivfTYNl(afGFIA, z10);
    }

    public abstract ItX6BnZf aNB31q();

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new FjjWA4N(this.njNibPNp, false);
    }

    public XbU7b ceTXybVl(int i10) {
        return this.njNibPNp[i10];
    }

    public Enumeration d3penA() {
        return new AAnYcst();
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return true;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return new HUx1xD(this.njNibPNp, false);
    }

    public XbU7b[] fIz14cTt() {
        return this.njNibPNp;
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
            iHashCode = (iHashCode * 257) ^ this.njNibPNp[length].toASN1Primitive().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new wt.MY3jR.C2324MY3jR(this.njNibPNp);
    }

    public abstract p211gr.AAnYcst myMyVU();

    public p211gr.AAnYcst[] nyeBEo() {
        int size = size();
        p211gr.AAnYcst[] aAnYcstArr = new p211gr.AAnYcst[size];
        for (int i10 = 0; i10 < size; i10++) {
            aAnYcstArr[i10] = p211gr.AAnYcst.egsKh(this.njNibPNp[i10]);
        }
        return aAnYcstArr;
    }

    public abstract JQAVH sgXstV();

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

    public Jg4Z0Io9[] wtGiK9b() {
        int size = size();
        Jg4Z0Io9[] jg4Z0Io9Arr = new Jg4Z0Io9[size];
        for (int i10 = 0; i10 < size; i10++) {
            jg4Z0Io9Arr[i10] = Jg4Z0Io9.fk0tr(this.njNibPNp[i10]);
        }
        return jg4Z0Io9Arr;
    }

    public abstract Jg4Z0Io9 ydGaB1bU();

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (!(rkdvoZ instanceof AliKj1I)) {
            return false;
        }
        AliKj1I aliKj1I = (AliKj1I) rkdvoZ;
        int size = size();
        if (aliKj1I.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            RkdvoZ aSN1Primitive = this.njNibPNp[i10].toASN1Primitive();
            RkdvoZ aSN1Primitive2 = aliKj1I.njNibPNp[i10].toASN1Primitive();
            if (aSN1Primitive != aSN1Primitive2 && !aSN1Primitive.zDWsfFRp(aSN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    public AliKj1I(XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.njNibPNp = new XbU7b[]{xbU7b};
    }

    public AliKj1I(W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.njNibPNp = w7Cnq5.dUI84();
    }

    public AliKj1I(XbU7b[] xbU7bArr) {
        if (wt.MY3jR.ydGaB1bU(xbU7bArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        this.njNibPNp = W7Cnq5.aXYSYCVY(xbU7bArr);
    }

    public AliKj1I(XbU7b[] xbU7bArr, boolean z10) {
        this.njNibPNp = z10 ? W7Cnq5.aXYSYCVY(xbU7bArr) : xbU7bArr;
    }

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return aliKj1I;
        }
    }
}
