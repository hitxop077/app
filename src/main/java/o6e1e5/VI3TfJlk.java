package o6e1e5;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.UjGBKKw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VI3TfJlk {
    public final int aXYSYCVY;
    public final Rational eLbhX59K;
    public final int eszJ2B0a;
    public final boolean zDWsfFRp;

    public VI3TfJlk(UjGBKKw ujGBKKw, Rational rational) {
        this.eszJ2B0a = ujGBKKw.yxejkub();
        this.aXYSYCVY = ujGBKKw.eszJ2B0a();
        this.eLbhX59K = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.zDWsfFRp = z10;
    }

    public static Rational aXYSYCVY(Size size, List list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : U080F.qLLw0g(list)) {
            if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    public static Size eszJ2B0a(Size size, int i10, int i11, int i12) {
        return (size == null || !ivfTYNl(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    public static boolean ivfTYNl(int i10, int i11, int i12) {
        int iEszJ2B0a = irvr1b.RFQ3AA8.eszJ2B0a(irvr1b.RFQ3AA8.aXYSYCVY(i10), i12, 1 == i11);
        return iEszJ2B0a == 90 || iEszJ2B0a == 270;
    }

    public final Rational eLbhX59K(PI2oT3rO pI2oT3rO, List list) {
        if (pI2oT3rO.sVizei()) {
            return U080F.uYRSwDm(pI2oT3rO.rrOpSI(), this.zDWsfFRp);
        }
        Size sizeZDWsfFRp = zDWsfFRp(pI2oT3rO);
        if (sizeZDWsfFRp != null) {
            return aXYSYCVY(sizeZDWsfFRp, list);
        }
        return null;
    }

    public List osx7Pl0E(List list, Ncz6mJ ncz6mJ) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new irvr1b.LNd998w(true));
        ArrayList arrayList2 = new ArrayList();
        PI2oT3rO pI2oT3rO = (PI2oT3rO) ncz6mJ;
        Size sizeRjljd6i = pI2oT3rO.rjljd6i(null);
        Size size = (Size) arrayList.get(0);
        if (sizeRjljd6i == null || jo3h9.LNd998w.eLbhX59K(size) < jo3h9.LNd998w.eLbhX59K(sizeRjljd6i)) {
            sizeRjljd6i = size;
        }
        Size sizeZDWsfFRp = zDWsfFRp(pI2oT3rO);
        Size size2 = jo3h9.LNd998w.eLbhX59K;
        int iELbhX59K = jo3h9.LNd998w.eLbhX59K(size2);
        if (jo3h9.LNd998w.eLbhX59K(sizeRjljd6i) < iELbhX59K) {
            size2 = jo3h9.LNd998w.eszJ2B0a;
        } else if (sizeZDWsfFRp != null && jo3h9.LNd998w.eLbhX59K(sizeZDWsfFRp) < iELbhX59K) {
            size2 = sizeZDWsfFRp;
        }
        for (Size size3 : arrayList) {
            if (jo3h9.LNd998w.eLbhX59K(size3) <= jo3h9.LNd998w.eLbhX59K(sizeRjljd6i) && jo3h9.LNd998w.eLbhX59K(size3) >= jo3h9.LNd998w.eLbhX59K(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeRjljd6i + "\ninitial size list: " + arrayList);
        }
        Rational rationalELbhX59K = eLbhX59K(pI2oT3rO, arrayList2);
        if (sizeZDWsfFRp == null) {
            sizeZDWsfFRp = pI2oT3rO.yiLiUsMh(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalELbhX59K == null) {
            arrayList3.addAll(arrayList2);
            if (sizeZDWsfFRp != null) {
                U080F.rJCQt16(arrayList3, sizeZDWsfFRp, true);
                return arrayList3;
            }
        } else {
            Map mapYxejkub = U080F.yxejkub(arrayList2);
            if (sizeZDWsfFRp != null) {
                Iterator it2 = mapYxejkub.keySet().iterator();
                while (it2.hasNext()) {
                    U080F.rJCQt16((List) mapYxejkub.get((Rational) it2.next()), sizeZDWsfFRp, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapYxejkub.keySet());
            Collections.sort(arrayList4, new irvr1b.MY3jR.C1460MY3jR(rationalELbhX59K, this.eLbhX59K));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                for (Size size4 : (List) mapYxejkub.get((Rational) it3.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }

    public final Size zDWsfFRp(PI2oT3rO pI2oT3rO) {
        return eszJ2B0a(pI2oT3rO.wtGiK9b(null), pI2oT3rO.bsO5Vo(0), this.aXYSYCVY, this.eszJ2B0a);
    }
}
