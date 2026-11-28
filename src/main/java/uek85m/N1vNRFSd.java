package uek85m;

import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd implements Ctz0A {
    public final Ctz0A eLbhX59K;
    public final Map ivfTYNl = new HashMap();
    public final AfGFIA zDWsfFRp;

    public N1vNRFSd(Ctz0A ctz0A, AfGFIA afGFIA) {
        this.eLbhX59K = ctz0A;
        this.zDWsfFRp = afGFIA;
    }

    public static OhhnIqrf eLbhX59K(OhhnIqrf ohhnIqrf, AfGFIA afGFIA) {
        if (ohhnIqrf == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (OhhnIqrf.RFQ3AA8 rfq3aa8 : ohhnIqrf.ivfTYNl()) {
            if (xaz9o.AAnYcst.osx7Pl0E(rfq3aa8, afGFIA)) {
                arrayList.add(rfq3aa8);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return OhhnIqrf.AAnYcst.oZ7qYn(ohhnIqrf.zDWsfFRp(), ohhnIqrf.aXYSYCVY(), ohhnIqrf.eLbhX59K(), arrayList);
    }

    private OhhnIqrf zDWsfFRp(int i10) {
        if (this.ivfTYNl.containsKey(Integer.valueOf(i10))) {
            return (OhhnIqrf) this.ivfTYNl.get(Integer.valueOf(i10));
        }
        if (!this.eLbhX59K.aXYSYCVY(i10)) {
            return null;
        }
        OhhnIqrf ohhnIqrfELbhX59K = eLbhX59K(this.eLbhX59K.eszJ2B0a(i10), this.zDWsfFRp);
        this.ivfTYNl.put(Integer.valueOf(i10), ohhnIqrfELbhX59K);
        return ohhnIqrfELbhX59K;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return this.eLbhX59K.aXYSYCVY(i10) && zDWsfFRp(i10) != null;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return zDWsfFRp(i10);
    }
}
