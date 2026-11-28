package nkz1yj2i;

import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.core.impl.UjGBKKw;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import wodoxfe.HicDZW;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements Ctz0A {
    public final Ctz0A eLbhX59K;
    public Map zDWsfFRp;

    public RFQ3AA8(Ctz0A ctz0A, DuA2vx duA2vx, UjGBKKw ujGBKKw, FtRxP0tp.MY3jR mY3jR) {
        this.eLbhX59K = ctz0A;
        List listELbhX59K = duA2vx.eLbhX59K(ExtraSupportedQualityQuirk.class);
        if (listELbhX59K.isEmpty()) {
            return;
        }
        HicDZW.rjljd6i(listELbhX59K.size() == 1);
        Map mapDUI84 = ((ExtraSupportedQualityQuirk) listELbhX59K.get(0)).dUI84(ujGBKKw, ctz0A, mY3jR);
        if (mapDUI84 != null) {
            this.zDWsfFRp = new HashMap(mapDUI84);
        }
    }

    private OhhnIqrf eLbhX59K(int i10) {
        Map map = this.zDWsfFRp;
        return (map == null || !map.containsKey(Integer.valueOf(i10))) ? this.eLbhX59K.eszJ2B0a(i10) : (OhhnIqrf) this.zDWsfFRp.get(Integer.valueOf(i10));
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return eLbhX59K(i10) != null;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return eLbhX59K(i10);
    }
}
