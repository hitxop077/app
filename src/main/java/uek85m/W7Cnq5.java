package uek85m;

import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import dyzrs.Bv3FS;
import dyzrs.HicDZW;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import nuw20tz.AfGFIA;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 implements Ctz0A {
    public final FtRxP0tp.MY3jR dUI84;
    public final Ctz0A eLbhX59K;
    public final Set ivfTYNl;
    public final Set osx7Pl0E;
    public final Set zDWsfFRp;
    public final Map oZ7qYn = new HashMap();
    public final Map rjljd6i = new HashMap();

    public W7Cnq5(Ctz0A ctz0A, Collection collection, Collection collection2, Collection collection3, FtRxP0tp.MY3jR mY3jR) {
        eLbhX59K(collection2);
        this.eLbhX59K = ctz0A;
        this.zDWsfFRp = new HashSet(collection);
        this.osx7Pl0E = new HashSet(collection2);
        this.ivfTYNl = new HashSet(collection3);
        this.dUI84 = mY3jR;
    }

    private OhhnIqrf dUI84(int i10) {
        if (this.oZ7qYn.containsKey(Integer.valueOf(i10))) {
            return (OhhnIqrf) this.oZ7qYn.get(Integer.valueOf(i10));
        }
        OhhnIqrf ohhnIqrfEszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
        Bv3FS.AAnYcst aAnYcstIvfTYNl = ivfTYNl(i10);
        if (aAnYcstIvfTYNl != null && !oZ7qYn(ohhnIqrfEszJ2B0a)) {
            ohhnIqrfEszJ2B0a = zPJpxWz(ohhnIqrfEszJ2B0a, zDWsfFRp(aAnYcstIvfTYNl));
        }
        this.oZ7qYn.put(Integer.valueOf(i10), ohhnIqrfEszJ2B0a);
        return ohhnIqrfEszJ2B0a;
    }

    public static void eLbhX59K(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            AfGFIA afGFIA = (AfGFIA) it2.next();
            if (!afGFIA.ivfTYNl()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + afGFIA);
            }
        }
    }

    public static boolean rjljd6i(OhhnIqrf ohhnIqrf, AfGFIA afGFIA) {
        if (ohhnIqrf == null) {
            return false;
        }
        Iterator it2 = ohhnIqrf.ivfTYNl().iterator();
        while (it2.hasNext()) {
            if (xaz9o.AAnYcst.osx7Pl0E((OhhnIqrf.RFQ3AA8) it2.next(), afGFIA)) {
                return true;
            }
        }
        return false;
    }

    public static OhhnIqrf zPJpxWz(OhhnIqrf ohhnIqrf, OhhnIqrf ohhnIqrf2) {
        if (ohhnIqrf == null && ohhnIqrf2 == null) {
            return null;
        }
        int iZDWsfFRp = ohhnIqrf != null ? ohhnIqrf.zDWsfFRp() : ohhnIqrf2.zDWsfFRp();
        int iAXYSYCVY = ohhnIqrf != null ? ohhnIqrf.aXYSYCVY() : ohhnIqrf2.aXYSYCVY();
        List listELbhX59K = ohhnIqrf != null ? ohhnIqrf.eLbhX59K() : ohhnIqrf2.eLbhX59K();
        ArrayList arrayList = new ArrayList();
        if (ohhnIqrf != null) {
            arrayList.addAll(ohhnIqrf.ivfTYNl());
        }
        if (ohhnIqrf2 != null) {
            arrayList.addAll(ohhnIqrf2.ivfTYNl());
        }
        return OhhnIqrf.AAnYcst.oZ7qYn(iZDWsfFRp, iAXYSYCVY, listELbhX59K, arrayList);
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return dUI84(i10) != null;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return dUI84(i10);
    }

    public final Bv3FS.AAnYcst ivfTYNl(int i10) {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            Bv3FS.AAnYcst aAnYcst = (Bv3FS.AAnYcst) ((Bv3FS) it2.next());
            if (aAnYcst.ivfTYNl(1) == i10) {
                return aAnYcst;
            }
        }
        return null;
    }

    public final boolean oZ7qYn(OhhnIqrf ohhnIqrf) {
        if (ohhnIqrf == null) {
            return false;
        }
        Iterator it2 = this.osx7Pl0E.iterator();
        while (it2.hasNext()) {
            if (!rjljd6i(ohhnIqrf, (AfGFIA) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final HicDZW osx7Pl0E(AfGFIA afGFIA) {
        if (this.rjljd6i.containsKey(afGFIA)) {
            HicDZW hicDZW = (HicDZW) this.rjljd6i.get(afGFIA);
            Objects.requireNonNull(hicDZW);
            return hicDZW;
        }
        HicDZW hicDZW2 = new HicDZW(new N1vNRFSd(this.eLbhX59K, afGFIA), 1);
        this.rjljd6i.put(afGFIA, hicDZW2);
        return hicDZW2;
    }

    public final OhhnIqrf zDWsfFRp(Bv3FS.AAnYcst aAnYcst) {
        GU39Hcg gU39HcgELbhX59K;
        wodoxfe.HicDZW.eszJ2B0a(this.zDWsfFRp.contains(aAnYcst));
        OhhnIqrf ohhnIqrfEszJ2B0a = this.eLbhX59K.eszJ2B0a(aAnYcst.ivfTYNl(1));
        for (Size size : aAnYcst.osx7Pl0E()) {
            if (this.ivfTYNl.contains(size)) {
                TreeMap treeMap = new TreeMap(new irvr1b.LNd998w());
                ArrayList arrayList = new ArrayList();
                for (AfGFIA afGFIA : this.osx7Pl0E) {
                    if (!rjljd6i(ohhnIqrfEszJ2B0a, afGFIA) && (gU39HcgELbhX59K = osx7Pl0E(afGFIA).eLbhX59K(size)) != null) {
                        OhhnIqrf.RFQ3AA8 rfq3aa8QLLw0g = gU39HcgELbhX59K.qLLw0g();
                        FtRxP0tp ftRxP0tpEszJ2B0a = this.dUI84.eszJ2B0a(rfq3aa8QLLw0g.rjljd6i());
                        if (ftRxP0tpEszJ2B0a != null && ftRxP0tpEszJ2B0a.aXYSYCVY(size.getWidth(), size.getHeight())) {
                            treeMap.put(rfq3aa8QLLw0g.qLLw0g(), gU39HcgELbhX59K);
                            arrayList.add(xaz9o.RFQ3AA8.eszJ2B0a(rfq3aa8QLLw0g, size, ftRxP0tpEszJ2B0a.eLbhX59K()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    OhhnIqrf ohhnIqrf = (OhhnIqrf) jo3h9.LNd998w.eszJ2B0a(size, treeMap);
                    Objects.requireNonNull(ohhnIqrf);
                    OhhnIqrf ohhnIqrf2 = ohhnIqrf;
                    return OhhnIqrf.AAnYcst.oZ7qYn(ohhnIqrf2.zDWsfFRp(), ohhnIqrf2.aXYSYCVY(), ohhnIqrf2.eLbhX59K(), arrayList);
                }
            }
        }
        return null;
    }
}
