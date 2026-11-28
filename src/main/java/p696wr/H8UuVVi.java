package p696wr;

import java.io.IOException;
import java.util.StringTokenizer;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.SFMiYa;
import p211gr.VaiTyLF;
import p211gr.XbU7b;
import p637ur.RFQ3AA8;
import wt.GU39Hcg;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi extends O5Z56VT6 implements N1vNRFSd {
    public XbU7b njNibPNp;
    public int vo5p9AUA;

    public H8UuVVi(int i10, XbU7b xbU7b) {
        this.njNibPNp = xbU7b;
        this.vo5p9AUA = i10;
    }

    public static H8UuVVi ivfTYNl(Object obj) {
        if (obj == null || (obj instanceof H8UuVVi)) {
            return (H8UuVVi) obj;
        }
        if (!(obj instanceof AfGFIA)) {
            if (obj instanceof byte[]) {
                try {
                    return ivfTYNl(RkdvoZ.sMxPLer((byte[]) obj));
                } catch (IOException unused) {
                    throw new IllegalArgumentException("unable to parse encoded general name");
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        AfGFIA afGFIA = (AfGFIA) obj;
        int iKOOHmYh = afGFIA.kOOHmYh();
        switch (iKOOHmYh) {
            case 0:
            case 3:
            case 5:
                return new H8UuVVi(iKOOHmYh, AliKj1I.fk0tr(afGFIA, false));
            case 1:
            case 2:
            case 6:
                return new H8UuVVi(iKOOHmYh, SFMiYa.wtGiK9b(afGFIA, false));
            case 4:
                return new H8UuVVi(iKOOHmYh, RFQ3AA8.zDWsfFRp(afGFIA, true));
            case 7:
                return new H8UuVVi(iKOOHmYh, Jg4Z0Io9.wtGiK9b(afGFIA, false));
            case 8:
                return new H8UuVVi(iKOOHmYh, JmXmcSi.myMyVU(afGFIA, false));
            default:
                throw new IllegalArgumentException("unknown tag: " + iKOOHmYh);
        }
    }

    public final byte[] c1pvtY(String str) {
        if (GU39Hcg.rjljd6i(str) || GU39Hcg.oZ7qYn(str)) {
            int iIndexOf = str.indexOf(47);
            if (iIndexOf < 0) {
                byte[] bArr = new byte[16];
                zDWsfFRp(mTWLV(str), bArr, 0);
                return bArr;
            }
            byte[] bArr2 = new byte[32];
            zDWsfFRp(mTWLV(str.substring(0, iIndexOf)), bArr2, 0);
            String strSubstring = str.substring(iIndexOf + 1);
            zDWsfFRp(strSubstring.indexOf(58) > 0 ? mTWLV(strSubstring) : sMxPLer(strSubstring), bArr2, 16);
            return bArr2;
        }
        if (!GU39Hcg.dUI84(str) && !GU39Hcg.osx7Pl0E(str)) {
            return null;
        }
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0) {
            byte[] bArr3 = new byte[4];
            q1ORKN(str, bArr3, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[8];
        q1ORKN(str.substring(0, iIndexOf2), bArr4, 0);
        String strSubstring2 = str.substring(iIndexOf2 + 1);
        if (strSubstring2.indexOf(46) > 0) {
            q1ORKN(strSubstring2, bArr4, 4);
            return bArr4;
        }
        yxejkub(strSubstring2, bArr4, 4);
        return bArr4;
    }

    public XbU7b dUI84() {
        return this.njNibPNp;
    }

    public final int[] mTWLV(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, p497q7.SFMiYa.COLON, true);
        int[] iArr = new int[8];
        if (str.charAt(0) == ':' && str.charAt(1) == ':') {
            stringTokenizer.nextToken();
        }
        int i10 = -1;
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals(p497q7.SFMiYa.COLON)) {
                iArr[i11] = 0;
                int i12 = i11;
                i11++;
                i10 = i12;
            } else if (strNextToken.indexOf(46) < 0) {
                int i13 = i11 + 1;
                iArr[i11] = Integer.parseInt(strNextToken, 16);
                if (stringTokenizer.hasMoreTokens()) {
                    stringTokenizer.nextToken();
                }
                i11 = i13;
            } else {
                StringTokenizer stringTokenizer2 = new StringTokenizer(strNextToken, ".");
                int i14 = i11 + 1;
                iArr[i11] = (Integer.parseInt(stringTokenizer2.nextToken()) << 8) | Integer.parseInt(stringTokenizer2.nextToken());
                i11 += 2;
                iArr[i14] = Integer.parseInt(stringTokenizer2.nextToken()) | (Integer.parseInt(stringTokenizer2.nextToken()) << 8);
            }
        }
        if (i11 != 8) {
            int i15 = i11 - i10;
            int i16 = 8 - i15;
            System.arraycopy(iArr, i10, iArr, i16, i15);
            while (i10 != i16) {
                iArr[i10] = 0;
                i10++;
            }
        }
        return iArr;
    }

    public final void q1ORKN(String str, byte[] bArr, int i10) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "./");
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            bArr[i11 + i10] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            i11++;
        }
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    public final int[] sMxPLer(String str) {
        int[] iArr = new int[8];
        int i10 = Integer.parseInt(str);
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 / 16;
            iArr[i12] = iArr[i12] | (1 << (15 - (i11 % 16)));
        }
        return iArr;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        int i10 = this.vo5p9AUA;
        return new MCUSO(i10 == 4, i10, this.njNibPNp);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    public String toString() {
        String string;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.vo5p9AUA);
        stringBuffer.append(": ");
        int i10 = this.vo5p9AUA;
        if (i10 == 1 || i10 == 2) {
            string = SFMiYa.fk0tr(this.njNibPNp).getString();
        } else if (i10 == 4) {
            string = RFQ3AA8.ivfTYNl(this.njNibPNp).toString();
        } else if (i10 != 6) {
            string = this.njNibPNp.toString();
        } else {
            string = SFMiYa.fk0tr(this.njNibPNp).getString();
        }
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    public final void yxejkub(String str, byte[] bArr, int i10) {
        int i11 = Integer.parseInt(str);
        for (int i12 = 0; i12 != i11; i12++) {
            int i13 = (i12 / 8) + i10;
            bArr[i13] = (byte) (bArr[i13] | (1 << (7 - (i12 % 8))));
        }
    }

    public final void zDWsfFRp(int[] iArr, byte[] bArr, int i10) {
        for (int i11 = 0; i11 != iArr.length; i11++) {
            int i12 = i11 * 2;
            int i13 = iArr[i11];
            bArr[i12 + i10] = (byte) (i13 >> 8);
            bArr[i12 + 1 + i10] = (byte) i13;
        }
    }

    public H8UuVVi(int i10, String str) {
        this.vo5p9AUA = i10;
        if (i10 == 1 || i10 == 2 || i10 == 6) {
            this.njNibPNp = new VaiTyLF(str);
            return;
        }
        if (i10 == 8) {
            this.njNibPNp = new JmXmcSi(str);
            return;
        }
        if (i10 == 4) {
            this.njNibPNp = new RFQ3AA8(str);
            return;
        }
        if (i10 != 7) {
            throw new IllegalArgumentException("can't process String for tag: " + i10);
        }
        byte[] bArrC1pvtY = c1pvtY(str);
        if (bArrC1pvtY == null) {
            throw new IllegalArgumentException("IP Address is invalid");
        }
        this.njNibPNp = new BcXKTU(bArrC1pvtY);
    }

    public H8UuVVi(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = 4;
    }
}
