package tbabm;

import com.google.android.exoplayer2.IGWlX;
import java.util.Collections;
import java.util.List;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final float ivfTYNl;
    public final String osx7Pl0E;
    public final int zDWsfFRp;

    public XbU7b(List list, int i10, int i11, int i12, float f10, String str) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = f10;
        this.osx7Pl0E = str;
    }

    public static XbU7b eszJ2B0a(ZKBAd zKBAd) throws IGWlX {
        boolean z10;
        try {
            zKBAd.sVizei(21);
            int iJdF33N = zKBAd.jdF33N() & 3;
            int iJdF33N2 = zKBAd.jdF33N();
            int iIvfTYNl = zKBAd.ivfTYNl();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                z10 = true;
                if (i11 >= iJdF33N2) {
                    break;
                }
                zKBAd.sVizei(1);
                int iD3penA = zKBAd.d3penA();
                for (int i13 = 0; i13 < iD3penA; i13++) {
                    int iD3penA2 = zKBAd.d3penA();
                    i12 += iD3penA2 + 4;
                    zKBAd.sVizei(iD3penA2);
                }
                i11++;
            }
            zKBAd.fIz14cTt(iIvfTYNl);
            byte[] bArr = new byte[i12];
            int i14 = -1;
            int i15 = -1;
            float f10 = 1.0f;
            String strELbhX59K = null;
            int i16 = 0;
            int i17 = 0;
            while (i16 < iJdF33N2) {
                int iJdF33N3 = zKBAd.jdF33N() & 127;
                int iD3penA3 = zKBAd.d3penA();
                int i18 = i10;
                while (i18 < iD3penA3) {
                    int iD3penA4 = zKBAd.d3penA();
                    boolean z11 = z10;
                    byte[] bArr2 = t3jmd7k.H8UuVVi.eszJ2B0a;
                    int i19 = iJdF33N;
                    System.arraycopy(bArr2, i10, bArr, i17, bArr2.length);
                    int length = i17 + bArr2.length;
                    System.arraycopy(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), bArr, length, iD3penA4);
                    if (iJdF33N3 == 33 && i18 == 0) {
                        t3jmd7k.H8UuVVi.MY3jR mY3jROZ7qYn = t3jmd7k.H8UuVVi.oZ7qYn(bArr, length, length + iD3penA4);
                        i14 = mY3jROZ7qYn.oZ7qYn;
                        i15 = mY3jROZ7qYn.rjljd6i;
                        f10 = mY3jROZ7qYn.zPJpxWz;
                        strELbhX59K = t3jmd7k.N1vNRFSd.eLbhX59K(mY3jROZ7qYn.eszJ2B0a, mY3jROZ7qYn.aXYSYCVY, mY3jROZ7qYn.eLbhX59K, mY3jROZ7qYn.zDWsfFRp, mY3jROZ7qYn.ivfTYNl, mY3jROZ7qYn.osx7Pl0E);
                    }
                    i17 = length + iD3penA4;
                    zKBAd.sVizei(iD3penA4);
                    i18++;
                    z10 = z11;
                    iJdF33N = i19;
                    iJdF33N2 = iJdF33N2;
                    i10 = 0;
                }
                i16++;
                i10 = 0;
            }
            return new XbU7b(i12 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iJdF33N + 1, i14, i15, f10, strELbhX59K);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw IGWlX.createForMalformedContainer("Error parsing HEVC config", e10);
        }
    }
}
