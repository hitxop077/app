package o6e1e5;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.UjGBKKw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final UjGBKKw eszJ2B0a;
    public final VI3TfJlk ivfTYNl;
    public final Rational zDWsfFRp;

    public U080F(UjGBKKw ujGBKKw, Size size) {
        this.eszJ2B0a = ujGBKKw;
        this.aXYSYCVY = ujGBKKw.yxejkub();
        this.eLbhX59K = ujGBKKw.eszJ2B0a();
        Rational rationalOZ7qYn = size != null ? oZ7qYn(size) : rjljd6i(ujGBKKw);
        this.zDWsfFRp = rationalOZ7qYn;
        this.ivfTYNl = new VI3TfJlk(ujGBKKw, rationalOZ7qYn);
    }

    public static LinkedHashMap aXYSYCVY(Map map, v2muo1.MY3jR mY3jR, Rational rational) {
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational rationalUYRSwDm = uYRSwDm(mY3jR.aXYSYCVY(), z10);
        if (mY3jR.eszJ2B0a() == 0) {
            Rational rationalUYRSwDm2 = uYRSwDm(mY3jR.aXYSYCVY(), z10);
            for (Rational rational2 : new ArrayList(map.keySet())) {
                if (!rational2.equals(rationalUYRSwDm2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new irvr1b.MY3jR.C1460MY3jR(rationalUYRSwDm, rational));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, (List) map.get(rational3));
        }
        return linkedHashMap;
    }

    public static void dUI84(List list, v2muo1.LNd998w lNd998w) {
        if (list.isEmpty()) {
            return;
        }
        int iAXYSYCVY = lNd998w.aXYSYCVY();
        if (lNd998w.equals(v2muo1.LNd998w.eLbhX59K)) {
            return;
        }
        Size sizeEszJ2B0a = lNd998w.eszJ2B0a();
        if (iAXYSYCVY == 0) {
            rtsRj(list, sizeEszJ2B0a);
            return;
        }
        if (iAXYSYCVY == 1) {
            rJCQt16(list, sizeEszJ2B0a, true);
            return;
        }
        if (iAXYSYCVY == 2) {
            rJCQt16(list, sizeEszJ2B0a, false);
        } else if (iAXYSYCVY == 3) {
            jAM6dcNA(list, sizeEszJ2B0a, true);
        } else {
            if (iAXYSYCVY != 4) {
                return;
            }
            jAM6dcNA(list, sizeEszJ2B0a, false);
        }
    }

    public static LinkedHashMap eszJ2B0a(List list, v2muo1.MY3jR mY3jR, Rational rational) {
        return aXYSYCVY(yxejkub(list), mY3jR, rational);
    }

    public static List ivfTYNl(List list, v2muo1.AAnYcst aAnYcst, int i10, int i11, int i12) {
        if (aAnYcst == null) {
            return list;
        }
        List listEszJ2B0a = aAnYcst.eszJ2B0a(new ArrayList(list), irvr1b.RFQ3AA8.eszJ2B0a(irvr1b.RFQ3AA8.aXYSYCVY(i10), i11, i12 == 1));
        if (list.containsAll(listEszJ2B0a)) {
            return listEszJ2B0a;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    public static void jAM6dcNA(List list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = (Size) list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    public static List mTWLV(v2muo1.RFQ3AA8 rfq3aa8, List list, Size size, int i10, Rational rational, int i11, int i12) {
        LinkedHashMap linkedHashMapEszJ2B0a = eszJ2B0a(list, rfq3aa8.aXYSYCVY(), rational);
        if (size != null) {
            zDWsfFRp(linkedHashMapEszJ2B0a, size);
        }
        osx7Pl0E(linkedHashMapEszJ2B0a, rfq3aa8.zDWsfFRp());
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashMapEszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            for (Size size2 : (List) it2.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return ivfTYNl(arrayList, rfq3aa8.eLbhX59K(), i10, i11, i12);
    }

    public static void osx7Pl0E(LinkedHashMap linkedHashMap, v2muo1.LNd998w lNd998w) {
        if (lNd998w == null) {
            return;
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (it2.hasNext()) {
            dUI84((List) linkedHashMap.get((Rational) it2.next()), lNd998w);
        }
    }

    public static List qLLw0g(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(irvr1b.MY3jR.eszJ2B0a);
        arrayList.add(irvr1b.MY3jR.eLbhX59K);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (!it3.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                } while (!irvr1b.MY3jR.eszJ2B0a(size, (Rational) it3.next()));
            }
        }
        return arrayList;
    }

    public static void rJCQt16(List list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    public static void rtsRj(List list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    public static Rational uYRSwDm(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        if (i10 == 0) {
            return z10 ? irvr1b.MY3jR.eszJ2B0a : irvr1b.MY3jR.aXYSYCVY;
        }
        if (i10 == 1) {
            return z10 ? irvr1b.MY3jR.eLbhX59K : irvr1b.MY3jR.zDWsfFRp;
        }
        BcXKTU.eLbhX59K("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    public static Map yxejkub(List list) {
        HashMap map = new HashMap();
        Iterator it2 = qLLw0g(list).iterator();
        while (it2.hasNext()) {
            map.put((Rational) it2.next(), new ArrayList());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Size size = (Size) it3.next();
            for (Rational rational : map.keySet()) {
                if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static void zDWsfFRp(LinkedHashMap linkedHashMap, Size size) {
        int iELbhX59K = jo3h9.LNd998w.eLbhX59K(size);
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (it2.hasNext()) {
            List<Size> list = (List) linkedHashMap.get((Rational) it2.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (jo3h9.LNd998w.eLbhX59K(size2) <= iELbhX59K) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    public final List eLbhX59K(List list, v2muo1.RFQ3AA8 rfq3aa8, int i10) {
        if (rfq3aa8.eszJ2B0a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.eszJ2B0a.rJCQt16(i10));
        Collections.sort(arrayList, new irvr1b.LNd998w(true));
        return arrayList;
    }

    public final Rational oZ7qYn(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final List q1ORKN(List list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    public final Rational rjljd6i(UjGBKKw ujGBKKw) {
        List listOyaOvpOs = ujGBKKw.oyaOvpOs(256);
        if (listOyaOvpOs.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listOyaOvpOs, new irvr1b.LNd998w());
        return new Rational(size.getWidth(), size.getHeight());
    }

    public List uTIfLNK0(Ncz6mJ ncz6mJ) {
        PI2oT3rO pI2oT3rO = (PI2oT3rO) ncz6mJ;
        List listEImdmIyv = pI2oT3rO.eImdmIyv(null);
        if (listEImdmIyv != null) {
            return listEImdmIyv;
        }
        v2muo1.RFQ3AA8 rfq3aa8SgXstV = pI2oT3rO.sgXstV(null);
        List listZPJpxWz = zPJpxWz(pI2oT3rO.qLLw0g(null), ncz6mJ.getInputFormat());
        if (rfq3aa8SgXstV == null) {
            return this.ivfTYNl.osx7Pl0E(listZPJpxWz, ncz6mJ);
        }
        Size sizeRjljd6i = ((PI2oT3rO) ncz6mJ).rjljd6i(null);
        int iBsO5Vo = pI2oT3rO.bsO5Vo(0);
        if (!ncz6mJ.fk0tr(false)) {
            listZPJpxWz = eLbhX59K(listZPJpxWz, rfq3aa8SgXstV, ncz6mJ.getInputFormat());
        }
        List list = listZPJpxWz;
        BcXKTU.eszJ2B0a("SupportedOutputSizesCollector", "useCaseConfig = " + ncz6mJ + ", candidateSizes = " + list);
        return mTWLV(pI2oT3rO.d3penA(), list, sizeRjljd6i, iBsO5Vo, this.zDWsfFRp, this.aXYSYCVY, this.eLbhX59K);
    }

    public final List zPJpxWz(List list, int i10) {
        List listQ1ORKN = q1ORKN(list, i10);
        if (listQ1ORKN == null) {
            listQ1ORKN = this.eszJ2B0a.oyaOvpOs(i10);
        }
        ArrayList arrayList = new ArrayList(listQ1ORKN);
        Collections.sort(arrayList, new irvr1b.LNd998w(true));
        if (arrayList.isEmpty()) {
            BcXKTU.q1ORKN("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + ".");
        }
        return arrayList;
    }
}
