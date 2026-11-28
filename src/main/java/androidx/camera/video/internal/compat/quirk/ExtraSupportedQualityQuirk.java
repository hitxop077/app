package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.core.impl.S104V;
import androidx.camera.core.impl.UjGBKKw;
import dyzrs.Db8eU7XV;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jo3h9.LNd998w;
import xaz9o.RFQ3AA8;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedQualityQuirk implements S104V {
    public static boolean qLLw0g() {
        return zPJpxWz();
    }

    public static Range rjljd6i(OhhnIqrf.RFQ3AA8 rfq3aa8, FtRxP0tp.MY3jR mY3jR) {
        FtRxP0tp ftRxP0tpEszJ2B0a = mY3jR.eszJ2B0a(rfq3aa8.rjljd6i());
        return ftRxP0tpEszJ2B0a != null ? ftRxP0tpEszJ2B0a.eLbhX59K() : Db8eU7XV.eszJ2B0a;
    }

    private static boolean zPJpxWz() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public Map dUI84(UjGBKKw ujGBKKw, Ctz0A ctz0A, FtRxP0tp.MY3jR mY3jR) {
        return zPJpxWz() ? oZ7qYn(ujGBKKw, ctz0A, mY3jR) : Collections.EMPTY_MAP;
    }

    public final Map oZ7qYn(UjGBKKw ujGBKKw, Ctz0A ctz0A, FtRxP0tp.MY3jR mY3jR) {
        OhhnIqrf ohhnIqrfEszJ2B0a;
        OhhnIqrf.RFQ3AA8 rfq3aa8AXYSYCVY;
        if (!"1".equals(ujGBKKw.ivfTYNl()) || ctz0A.aXYSYCVY(4) || (rfq3aa8AXYSYCVY = RFQ3AA8.aXYSYCVY((ohhnIqrfEszJ2B0a = ctz0A.eszJ2B0a(1)))) == null) {
            return null;
        }
        Range rangeRjljd6i = rjljd6i(rfq3aa8AXYSYCVY, mY3jR);
        Size size = LNd998w.zDWsfFRp;
        OhhnIqrf.AAnYcst aAnYcstOZ7qYn = OhhnIqrf.AAnYcst.oZ7qYn(ohhnIqrfEszJ2B0a.zDWsfFRp(), ohhnIqrfEszJ2B0a.aXYSYCVY(), ohhnIqrfEszJ2B0a.eLbhX59K(), Collections.singletonList(RFQ3AA8.eszJ2B0a(rfq3aa8AXYSYCVY, size, rangeRjljd6i)));
        HashMap map = new HashMap();
        map.put(4, aAnYcstOZ7qYn);
        if (LNd998w.eLbhX59K(size) > LNd998w.eLbhX59K(rfq3aa8AXYSYCVY.qLLw0g())) {
            map.put(1, aAnYcstOZ7qYn);
        }
        return map;
    }
}
