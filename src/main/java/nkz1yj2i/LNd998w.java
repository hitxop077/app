package nkz1yj2i;

import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w implements Ctz0A {
    public final Ctz0A eLbhX59K;
    public final Map ivfTYNl = new HashMap();
    public final DuA2vx zDWsfFRp;

    public LNd998w(Ctz0A ctz0A, DuA2vx duA2vx) {
        this.eLbhX59K = ctz0A;
        this.zDWsfFRp = duA2vx;
    }

    private OhhnIqrf osx7Pl0E(int i10) {
        OhhnIqrf ohhnIqrfELbhX59K;
        if (this.ivfTYNl.containsKey(Integer.valueOf(i10))) {
            return (OhhnIqrf) this.ivfTYNl.get(Integer.valueOf(i10));
        }
        if (this.eLbhX59K.aXYSYCVY(i10)) {
            OhhnIqrf ohhnIqrfEszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
            Objects.requireNonNull(ohhnIqrfEszJ2B0a);
            ohhnIqrfELbhX59K = ohhnIqrfEszJ2B0a;
            Size sizeIvfTYNl = ivfTYNl(i10);
            if (sizeIvfTYNl != null) {
                ohhnIqrfELbhX59K = eLbhX59K(ohhnIqrfELbhX59K, sizeIvfTYNl);
            }
        } else {
            ohhnIqrfELbhX59K = null;
        }
        this.ivfTYNl.put(Integer.valueOf(i10), ohhnIqrfELbhX59K);
        return ohhnIqrfELbhX59K;
    }

    public static OhhnIqrf.RFQ3AA8 zDWsfFRp(OhhnIqrf.RFQ3AA8 rfq3aa8, Size size) {
        return OhhnIqrf.RFQ3AA8.eszJ2B0a(rfq3aa8.ivfTYNl(), rfq3aa8.rjljd6i(), rfq3aa8.eLbhX59K(), rfq3aa8.osx7Pl0E(), size.getWidth(), size.getHeight(), rfq3aa8.zPJpxWz(), rfq3aa8.aXYSYCVY(), rfq3aa8.zDWsfFRp(), rfq3aa8.dUI84());
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return this.eLbhX59K.aXYSYCVY(i10) && osx7Pl0E(i10) != null;
    }

    public final OhhnIqrf eLbhX59K(OhhnIqrf ohhnIqrf, Size size) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ohhnIqrf.ivfTYNl().iterator();
        while (it2.hasNext()) {
            arrayList.add(zDWsfFRp((OhhnIqrf.RFQ3AA8) it2.next(), size));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return OhhnIqrf.AAnYcst.oZ7qYn(ohhnIqrf.zDWsfFRp(), ohhnIqrf.aXYSYCVY(), ohhnIqrf.eLbhX59K(), arrayList);
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return osx7Pl0E(i10);
    }

    public final Size ivfTYNl(int i10) {
        for (StretchedVideoResolutionQuirk stretchedVideoResolutionQuirk : this.zDWsfFRp.eLbhX59K(StretchedVideoResolutionQuirk.class)) {
            if (stretchedVideoResolutionQuirk != null) {
                return stretchedVideoResolutionQuirk.dUI84(i10);
            }
        }
        return null;
    }
}
