package tbabm;

import com.google.android.exoplayer2.IGWlX;
import java.util.ArrayList;
import java.util.List;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final float ivfTYNl;
    public final String osx7Pl0E;
    public final int zDWsfFRp;

    public MY3jR(List list, int i10, int i11, int i12, float f10, String str) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = f10;
        this.osx7Pl0E = str;
    }

    public static MY3jR aXYSYCVY(ZKBAd zKBAd) throws IGWlX {
        float f10;
        String strEszJ2B0a;
        int i10;
        int i11;
        try {
            zKBAd.sVizei(4);
            int iJdF33N = (zKBAd.jdF33N() & 3) + 1;
            if (iJdF33N == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iJdF33N2 = zKBAd.jdF33N() & 31;
            for (int i12 = 0; i12 < iJdF33N2; i12++) {
                arrayList.add(eszJ2B0a(zKBAd));
            }
            int iJdF33N3 = zKBAd.jdF33N();
            for (int i13 = 0; i13 < iJdF33N3; i13++) {
                arrayList.add(eszJ2B0a(zKBAd));
            }
            if (iJdF33N2 > 0) {
                t3jmd7k.H8UuVVi.RFQ3AA8 rfq3aa8Q1ORKN = t3jmd7k.H8UuVVi.q1ORKN((byte[]) arrayList.get(0), iJdF33N, ((byte[]) arrayList.get(0)).length);
                int i14 = rfq3aa8Q1ORKN.ivfTYNl;
                int i15 = rfq3aa8Q1ORKN.osx7Pl0E;
                f10 = rfq3aa8Q1ORKN.dUI84;
                strEszJ2B0a = t3jmd7k.N1vNRFSd.eszJ2B0a(rfq3aa8Q1ORKN.eszJ2B0a, rfq3aa8Q1ORKN.aXYSYCVY, rfq3aa8Q1ORKN.eLbhX59K);
                i10 = i14;
                i11 = i15;
            } else {
                f10 = 1.0f;
                strEszJ2B0a = null;
                i10 = -1;
                i11 = -1;
            }
            return new MY3jR(arrayList, iJdF33N, i10, i11, f10, strEszJ2B0a);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw IGWlX.createForMalformedContainer("Error parsing AVC config", e10);
        }
    }

    public static byte[] eszJ2B0a(ZKBAd zKBAd) {
        int iD3penA = zKBAd.d3penA();
        int iIvfTYNl = zKBAd.ivfTYNl();
        zKBAd.sVizei(iD3penA);
        return t3jmd7k.N1vNRFSd.zDWsfFRp(zKBAd.zDWsfFRp(), iIvfTYNl, iD3penA);
    }
}
