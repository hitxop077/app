package n71byuu;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.QChIE25g;
import androidx.camera.core.impl.UjGBKKw;
import irvr1b.RkdvoZ;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 {
    public static final double oZ7qYn = Math.sqrt(2.3703703703703702d);
    public final Rational aXYSYCVY;
    public final Map dUI84;
    public final Rational eLbhX59K;
    public final Size eszJ2B0a;
    public final o6e1e5.U080F ivfTYNl;
    public final UjGBKKw osx7Pl0E;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Comparator {
        public final Rational njNibPNp;
        public final boolean vo5p9AUA;

        public MY3jR(Rational rational, boolean z10) {
            this.njNibPNp = rational;
            this.vo5p9AUA = z10;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fELbhX59K = RFQ3AA8.eLbhX59K(rational, this.njNibPNp);
            float fELbhX59K2 = RFQ3AA8.eLbhX59K(rational2, this.njNibPNp);
            return this.vo5p9AUA ? Float.compare(fELbhX59K2, fELbhX59K) : Float.compare(fELbhX59K, fELbhX59K2);
        }
    }

    public RFQ3AA8(QChIE25g qChIE25g, Set set) {
        this(RkdvoZ.uTIfLNK0(qChIE25g.osx7Pl0E().mTWLV()), qChIE25g.osx7Pl0E(), set);
    }

    public static Rational aNB31q(Size size) {
        Rational rational = irvr1b.MY3jR.eszJ2B0a;
        if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
            return rational;
        }
        Rational rational2 = irvr1b.MY3jR.eLbhX59K;
        return irvr1b.MY3jR.eszJ2B0a(size, rational2) ? rational2 : ydGaB1bU(size);
    }

    public static List dUI84(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public static boolean eImdmIyv(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    public static float eLbhX59K(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    public static boolean eTQUrp(Collection collection, Size size) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!eImdmIyv((Size) it2.next(), size)) {
                return true;
            }
        }
        return false;
    }

    public static Rect fk0tr(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    public static List gA0EO(List list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    public static List ivfTYNl(List list) {
        Rational rationalYdGaB1bU;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            Iterator it3 = map.keySet().iterator();
            do {
                if (!it3.hasNext()) {
                    rationalYdGaB1bU = null;
                    break;
                }
                rationalYdGaB1bU = (Rational) it3.next();
            } while (!irvr1b.MY3jR.eszJ2B0a(size, rationalYdGaB1bU));
            if (rationalYdGaB1bU != null) {
                Size size2 = (Size) map.get(rationalYdGaB1bU);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalYdGaB1bU = ydGaB1bU(size);
            }
            arrayList.add(size);
            map.put(rationalYdGaB1bU, size);
        }
        return arrayList;
    }

    public static boolean mK94T(Collection collection, Size size) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (eImdmIyv((Size) it2.next(), size)) {
                return false;
            }
        }
        return true;
    }

    public static List mTWLV(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listGA0EO = gA0EO(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listGA0EO) {
            if (mK94T(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    public static Rational n84TFkA9(Size size) {
        Rational rationalOZ7qYn = oZ7qYn(size);
        BcXKTU.eszJ2B0a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalOZ7qYn + ".");
        return rationalOZ7qYn;
    }

    public static Rational oZ7qYn(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > oZ7qYn ? irvr1b.MY3jR.eLbhX59K : irvr1b.MY3jR.eszJ2B0a;
    }

    public static List osx7Pl0E(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            if (eTQUrp(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public static Rect qLLw0g(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalYdGaB1bU = ydGaB1bU(size);
        if (rational.floatValue() == rationalYdGaB1bU.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalYdGaB1bU.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rational.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rational.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static List sMxPLer(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    public static void sgXstV(List list) {
        Collections.sort(list, new irvr1b.LNd998w(true));
    }

    public static Rect uTIfLNK0(Size size, Size size2) {
        return qLLw0g(ydGaB1bU(size2), size);
    }

    public static Rational uYRSwDm(Rational rational) {
        Rational rational2 = irvr1b.MY3jR.eszJ2B0a;
        if (rational.equals(rational2)) {
            return irvr1b.MY3jR.eLbhX59K;
        }
        if (rational.equals(irvr1b.MY3jR.eLbhX59K)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    public static Rational ydGaB1bU(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final boolean aXYSYCVY(float f10, float f11, float f12) {
        if (f10 != f11 && f11 != f12) {
            if (f10 > f11) {
                return f11 < f12;
            }
            if (f11 > f12) {
                return true;
            }
        }
        return false;
    }

    public final List bsO5Vo(Ncz6mJ ncz6mJ) {
        if (!this.zDWsfFRp.contains(ncz6mJ)) {
            throw new IllegalArgumentException("Invalid child config: " + ncz6mJ);
        }
        if (this.dUI84.containsKey(ncz6mJ)) {
            List list = (List) this.dUI84.get(ncz6mJ);
            Objects.requireNonNull(list);
            return list;
        }
        List listIvfTYNl = ivfTYNl(this.ivfTYNl.uTIfLNK0(ncz6mJ));
        this.dUI84.put(ncz6mJ, listIvfTYNl);
        return listIvfTYNl;
    }

    public final Map c1pvtY(List list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = irvr1b.MY3jR.eszJ2B0a;
        map.put(rational, new ArrayList());
        Rational rational2 = irvr1b.MY3jR.eLbhX59K;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            if (size.getHeight() > 0) {
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it3.next();
                    if (irvr1b.MY3jR.eszJ2B0a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalYdGaB1bU = ydGaB1bU(size);
                    arrayList2.add(rationalYdGaB1bU);
                    map.put(rationalYdGaB1bU, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    public final List ceTXybVl(Rational rational, List list, boolean z10) {
        List<Size> listDUI84 = dUI84(rational, list);
        sgXstV(listDUI84);
        HashSet hashSet = new HashSet(listDUI84);
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            List listBsO5Vo = bsO5Vo((Ncz6mJ) it2.next());
            if (!z10) {
                listBsO5Vo = zDWsfFRp(rational, listBsO5Vo);
            }
            if (listBsO5Vo.isEmpty()) {
                return new ArrayList();
            }
            listDUI84 = osx7Pl0E(listBsO5Vo, listDUI84);
            hashSet.retainAll(mTWLV(listBsO5Vo, listDUI84));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listDUI84) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public final boolean d3penA() {
        boolean z10;
        v2muo1.RFQ3AA8 rfq3aa8SgXstV;
        Iterator it2 = this.zDWsfFRp.iterator();
        while (true) {
            z10 = false;
            if (!it2.hasNext()) {
                break;
            }
            Ncz6mJ ncz6mJ = (Ncz6mJ) it2.next();
            if (!ncz6mJ.fk0tr(false) && (ncz6mJ instanceof PI2oT3rO) && (rfq3aa8SgXstV = ((PI2oT3rO) ncz6mJ).sgXstV(null)) != null) {
                z10 = true;
                if (rfq3aa8SgXstV.eszJ2B0a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    public final List egsKh(List list) {
        ArrayList arrayList = new ArrayList();
        if (jdF33N()) {
            arrayList.addAll(ceTXybVl(this.aXYSYCVY, list, false));
        }
        int size = arrayList.size();
        if (f4bPf()) {
            size = 0;
        }
        arrayList.addAll(size, ceTXybVl(this.eLbhX59K, list, false));
        arrayList.addAll(z3luKc(list, false));
        if (arrayList.isEmpty()) {
            BcXKTU.q1ORKN("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(z3luKc(list, true));
        }
        BcXKTU.eszJ2B0a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    public final boolean f4bPf() {
        if (this.zDWsfFRp.isEmpty()) {
            return false;
        }
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            Iterator it3 = bsO5Vo((Ncz6mJ) it2.next()).iterator();
            boolean z10 = false;
            boolean z11 = false;
            while (it3.hasNext()) {
                boolean zEszJ2B0a = irvr1b.MY3jR.eszJ2B0a((Size) it3.next(), this.eLbhX59K);
                if (zEszJ2B0a) {
                    z10 = true;
                }
                if (z11 && zEszJ2B0a) {
                    return false;
                }
                if (!zEszJ2B0a) {
                    z11 = true;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public AAnYcst jAM6dcNA(Ncz6mJ ncz6mJ, Rect rect, int i10, boolean z10) {
        boolean z11;
        if (RkdvoZ.rjljd6i(i10)) {
            rect = fk0tr(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(rect, ncz6mJ, z10);
        return z11 ? new AAnYcst(fk0tr(aAnYcstOyaOvpOs.aXYSYCVY()), RkdvoZ.yxejkub(aAnYcstOyaOvpOs.eszJ2B0a()), aAnYcstOyaOvpOs.eLbhX59K()) : aAnYcstOyaOvpOs;
    }

    public final boolean jdF33N() {
        Iterator it2 = q1ORKN().iterator();
        while (it2.hasNext()) {
            if (!irvr1b.MY3jR.eszJ2B0a((Size) it2.next(), this.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public final void myMyVU(List list) {
        Collections.sort(list, new MY3jR(ydGaB1bU(this.eszJ2B0a), true));
    }

    public final boolean nyeBEo(Rational rational, Size size) {
        if (this.aXYSYCVY.equals(rational) || irvr1b.MY3jR.eszJ2B0a(size, rational)) {
            return false;
        }
        return aXYSYCVY(this.aXYSYCVY.floatValue(), rational.floatValue(), aNB31q(size).floatValue());
    }

    public final AAnYcst oyaOvpOs(Rect rect, Ncz6mJ ncz6mJ, boolean z10) {
        Size sizeRJCQt16;
        Size size;
        if (z10) {
            Pair pairRtsRj = rtsRj(RkdvoZ.uTIfLNK0(rect), ncz6mJ);
            sizeRJCQt16 = (Size) pairRtsRj.first;
            size = (Size) pairRtsRj.second;
        } else {
            Size sizeUTIfLNK0 = RkdvoZ.uTIfLNK0(rect);
            sizeRJCQt16 = rJCQt16(sizeUTIfLNK0, ncz6mJ);
            rect = uTIfLNK0(sizeUTIfLNK0, sizeRJCQt16);
            size = sizeRJCQt16;
        }
        return new AAnYcst(rect, size, sizeRJCQt16);
    }

    public final Set q1ORKN() {
        HashSet hashSet = new HashSet();
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(bsO5Vo((Ncz6mJ) it2.next()));
        }
        return hashSet;
    }

    public Size rJCQt16(Size size, Ncz6mJ ncz6mJ) {
        List<Size> listBsO5Vo = bsO5Vo(ncz6mJ);
        for (Size size2 : listBsO5Vo) {
            if (!wtGiK9b(size, size2) && !eImdmIyv(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listBsO5Vo) {
            if (!eImdmIyv(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    public final List rjljd6i() {
        return this.osx7Pl0E.rJCQt16(34);
    }

    public Pair rtsRj(Size size, Ncz6mJ ncz6mJ) {
        for (Size size2 : bsO5Vo(ncz6mJ)) {
            Size sizeUTIfLNK0 = RkdvoZ.uTIfLNK0(uTIfLNK0(size2, size));
            if (!eImdmIyv(sizeUTIfLNK0, size)) {
                return Pair.create(size2, sizeUTIfLNK0);
            }
        }
        return Pair.create(size, size);
    }

    public final boolean wtGiK9b(Size size, Size size2) {
        return nyeBEo(aNB31q(size), size2);
    }

    public List yxejkub(MkXy0K3 mkXy0K3) {
        List listZPJpxWz = zPJpxWz();
        if (d3penA()) {
            ArrayList arrayList = new ArrayList(listZPJpxWz);
            arrayList.addAll(rjljd6i());
            listZPJpxWz = arrayList;
        }
        List list = (List) mkXy0K3.zDWsfFRp(PI2oT3rO.oyaOvpOs, null);
        if (list != null) {
            listZPJpxWz = sMxPLer(list);
        }
        return egsKh(listZPJpxWz);
    }

    public final List z3luKc(List list, boolean z10) {
        Map mapC1pvtY = c1pvtY(list);
        ArrayList<Rational> arrayList = new ArrayList(mapC1pvtY.keySet());
        myMyVU(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(irvr1b.MY3jR.eLbhX59K) && !rational.equals(irvr1b.MY3jR.eszJ2B0a)) {
                List list2 = (List) mapC1pvtY.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(ceTXybVl(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    public final List zDWsfFRp(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            if (!nyeBEo(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public final List zPJpxWz() {
        return this.osx7Pl0E.oyaOvpOs(34);
    }

    public RFQ3AA8(Size size, UjGBKKw ujGBKKw, Set set) {
        this(size, ujGBKKw, set, new o6e1e5.U080F(ujGBKKw, size));
    }

    public RFQ3AA8(Size size, UjGBKKw ujGBKKw, Set set, o6e1e5.U080F u080f) {
        this.dUI84 = new HashMap();
        this.eszJ2B0a = size;
        Rational rationalN84TFkA9 = n84TFkA9(size);
        this.aXYSYCVY = rationalN84TFkA9;
        this.eLbhX59K = uYRSwDm(rationalN84TFkA9);
        this.osx7Pl0E = ujGBKKw;
        this.zDWsfFRp = set;
        this.ivfTYNl = u080f;
    }
}
