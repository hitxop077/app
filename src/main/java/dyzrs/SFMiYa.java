package dyzrs;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa {
    public static final Map aXYSYCVY;
    public static final Map eLbhX59K;
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR eLbhX59K(Bv3FS bv3FS, int i10) {
            return new N1vNRFSd(bv3FS, i10);
        }

        public abstract Bv3FS aXYSYCVY();

        public abstract int eszJ2B0a();
    }

    static {
        HashMap map = new HashMap();
        aXYSYCVY = map;
        map.put(Bv3FS.zDWsfFRp, Range.create(2160, 4319));
        map.put(Bv3FS.eLbhX59K, Range.create(1080, 1439));
        map.put(Bv3FS.aXYSYCVY, Range.create(720, 1079));
        map.put(Bv3FS.eszJ2B0a, Range.create(241, 719));
        HashMap map2 = new HashMap();
        eLbhX59K = map2;
        map2.put(0, irvr1b.MY3jR.eszJ2B0a);
        map2.put(1, irvr1b.MY3jR.eLbhX59K);
    }

    public SFMiYa(List list, Map map) {
        for (Bv3FS bv3FS : aXYSYCVY.keySet()) {
            this.eszJ2B0a.put(MY3jR.eLbhX59K(bv3FS, -1), new ArrayList());
            Iterator it2 = eLbhX59K.keySet().iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.put(MY3jR.eLbhX59K(bv3FS, ((Integer) it2.next()).intValue()), new ArrayList());
            }
        }
        aXYSYCVY(map);
        eLbhX59K(list);
        oZ7qYn(map);
    }

    public static /* synthetic */ int eszJ2B0a(int i10, Size size, Size size2) {
        return Math.abs(jo3h9.LNd998w.eLbhX59K(size) - i10) - Math.abs(jo3h9.LNd998w.eLbhX59K(size2) - i10);
    }

    public static Bv3FS ivfTYNl(Size size) {
        for (Map.Entry entry : aXYSYCVY.entrySet()) {
            if (((Range) entry.getValue()).contains(Integer.valueOf(size.getHeight()))) {
                return (Bv3FS) entry.getKey();
            }
        }
        return null;
    }

    public static Integer zDWsfFRp(Size size) {
        for (Map.Entry entry : eLbhX59K.entrySet()) {
            if (irvr1b.MY3jR.aXYSYCVY(size, (Rational) entry.getValue(), jo3h9.LNd998w.aXYSYCVY)) {
                return (Integer) entry.getKey();
            }
        }
        return null;
    }

    public final void aXYSYCVY(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            List listOsx7Pl0E = osx7Pl0E((Bv3FS) entry.getKey(), -1);
            Objects.requireNonNull(listOsx7Pl0E);
            listOsx7Pl0E.add((Size) entry.getValue());
        }
    }

    public List dUI84(Bv3FS bv3FS, int i10) {
        List listOsx7Pl0E = osx7Pl0E(bv3FS, i10);
        return listOsx7Pl0E != null ? new ArrayList(listOsx7Pl0E) : new ArrayList(0);
    }

    public final void eLbhX59K(List list) {
        Integer numZDWsfFRp;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            Bv3FS bv3FSIvfTYNl = ivfTYNl(size);
            if (bv3FSIvfTYNl != null && (numZDWsfFRp = zDWsfFRp(size)) != null) {
                List listOsx7Pl0E = osx7Pl0E(bv3FSIvfTYNl, numZDWsfFRp.intValue());
                Objects.requireNonNull(listOsx7Pl0E);
                listOsx7Pl0E.add(size);
            }
        }
    }

    public final void oZ7qYn(Map map) {
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            Size size = (Size) map.get(((MY3jR) entry.getKey()).aXYSYCVY());
            if (size != null) {
                final int iELbhX59K = jo3h9.LNd998w.eLbhX59K(size);
                Collections.sort((List) entry.getValue(), new Comparator() { // from class: dyzrs.VVpVRy
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return SFMiYa.eszJ2B0a(iELbhX59K, (Size) obj, (Size) obj2);
                    }
                });
            }
        }
    }

    public final List osx7Pl0E(Bv3FS bv3FS, int i10) {
        return (List) this.eszJ2B0a.get(MY3jR.eLbhX59K(bv3FS, i10));
    }
}
