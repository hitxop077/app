package uek85m;

import android.util.Rational;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nuw20tz.BcXKTU;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst implements Ctz0A {
    public final Ctz0A eLbhX59K;
    public final Map ivfTYNl = new HashMap();
    public final FtRxP0tp.MY3jR zDWsfFRp;

    public AAnYcst(Ctz0A ctz0A, FtRxP0tp.MY3jR mY3jR) {
        this.eLbhX59K = ctz0A;
        this.zDWsfFRp = mY3jR;
    }

    public static OhhnIqrf.RFQ3AA8 dUI84(OhhnIqrf.RFQ3AA8 rfq3aa8, int i10, int i11) {
        if (rfq3aa8 == null) {
            return null;
        }
        int iIvfTYNl = rfq3aa8.ivfTYNl();
        String strRjljd6i = rfq3aa8.rjljd6i();
        int iZPJpxWz = rfq3aa8.zPJpxWz();
        if (i10 != rfq3aa8.dUI84()) {
            iIvfTYNl = zDWsfFRp(i10);
            strRjljd6i = ivfTYNl(iIvfTYNl);
            iZPJpxWz = osx7Pl0E(i10);
        }
        return OhhnIqrf.RFQ3AA8.eszJ2B0a(iIvfTYNl, strRjljd6i, zPJpxWz(rfq3aa8.eLbhX59K(), i11, rfq3aa8.aXYSYCVY()), rfq3aa8.osx7Pl0E(), rfq3aa8.q1ORKN(), rfq3aa8.oZ7qYn(), iZPJpxWz, i11, rfq3aa8.zDWsfFRp(), i10);
    }

    public static String ivfTYNl(int i10) {
        return OhhnIqrf.osx7Pl0E(i10);
    }

    private OhhnIqrf oZ7qYn(int i10) {
        if (this.ivfTYNl.containsKey(Integer.valueOf(i10))) {
            return (OhhnIqrf) this.ivfTYNl.get(Integer.valueOf(i10));
        }
        if (!this.eLbhX59K.aXYSYCVY(i10)) {
            return null;
        }
        OhhnIqrf ohhnIqrfELbhX59K = eLbhX59K(this.eLbhX59K.eszJ2B0a(i10), 1, 10);
        this.ivfTYNl.put(Integer.valueOf(i10), ohhnIqrfELbhX59K);
        return ohhnIqrfELbhX59K;
    }

    public static int osx7Pl0E(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4096;
        }
        if (i10 == 3) {
            return 8192;
        }
        if (i10 == 4) {
            return -1;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    public static OhhnIqrf.RFQ3AA8 qLLw0g(OhhnIqrf.RFQ3AA8 rfq3aa8, FtRxP0tp.MY3jR mY3jR) {
        FtRxP0tp ftRxP0tpEszJ2B0a;
        if (rfq3aa8 == null || (ftRxP0tpEszJ2B0a = mY3jR.eszJ2B0a(rfq3aa8.rjljd6i())) == null || !ftRxP0tpEszJ2B0a.aXYSYCVY(rfq3aa8.q1ORKN(), rfq3aa8.oZ7qYn())) {
            return null;
        }
        int iELbhX59K = rfq3aa8.eLbhX59K();
        int iIntValue = ((Integer) ftRxP0tpEszJ2B0a.eLbhX59K().clamp(Integer.valueOf(iELbhX59K))).intValue();
        return iIntValue == iELbhX59K ? rfq3aa8 : rjljd6i(rfq3aa8, iIntValue);
    }

    public static OhhnIqrf.RFQ3AA8 rjljd6i(OhhnIqrf.RFQ3AA8 rfq3aa8, int i10) {
        return OhhnIqrf.RFQ3AA8.eszJ2B0a(rfq3aa8.ivfTYNl(), rfq3aa8.rjljd6i(), i10, rfq3aa8.osx7Pl0E(), rfq3aa8.q1ORKN(), rfq3aa8.oZ7qYn(), rfq3aa8.zPJpxWz(), rfq3aa8.aXYSYCVY(), rfq3aa8.zDWsfFRp(), rfq3aa8.dUI84());
    }

    public static int zDWsfFRp(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    public static int zPJpxWz(int i10, int i11, int i12) {
        if (i11 == i12) {
            return i10;
        }
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue());
        if (BcXKTU.osx7Pl0E("BackupHdrProfileEncoderProfilesProvider")) {
            BcXKTU.eszJ2B0a("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(iDoubleValue)));
        }
        return iDoubleValue;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return this.eLbhX59K.aXYSYCVY(i10) && oZ7qYn(i10) != null;
    }

    public final OhhnIqrf eLbhX59K(OhhnIqrf ohhnIqrf, int i10, int i11) {
        OhhnIqrf.RFQ3AA8 rfq3aa8;
        if (ohhnIqrf == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ohhnIqrf.ivfTYNl());
        Iterator it2 = ohhnIqrf.ivfTYNl().iterator();
        do {
            if (!it2.hasNext()) {
                rfq3aa8 = null;
                break;
            }
            rfq3aa8 = (OhhnIqrf.RFQ3AA8) it2.next();
        } while (rfq3aa8.dUI84() != 0);
        OhhnIqrf.RFQ3AA8 rfq3aa8QLLw0g = qLLw0g(dUI84(rfq3aa8, i10, i11), this.zDWsfFRp);
        if (rfq3aa8QLLw0g != null) {
            arrayList.add(rfq3aa8QLLw0g);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return OhhnIqrf.AAnYcst.oZ7qYn(ohhnIqrf.zDWsfFRp(), ohhnIqrf.aXYSYCVY(), ohhnIqrf.eLbhX59K(), arrayList);
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return oZ7qYn(i10);
    }
}
