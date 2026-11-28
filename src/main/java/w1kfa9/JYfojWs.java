package w1kfa9;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.UnsafeLazyImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JYfojWs {
    public final boolean bsO5Vo;
    public final O4Wup9pT eImdmIyv;
    public final boolean jAM6dcNA;
    public final knkelhif.MY3jR jdF33N;
    public boolean mTWLV;
    public boolean n84TFkA9;
    public final A1EmNsWL nyeBEo;
    public boolean oyaOvpOs;
    public final W7Cnq5 q1ORKN;
    public final String qLLw0g;
    public boolean rJCQt16;
    public final boolean rtsRj;
    public androidx.camera.core.impl.KeEzd6Yp sMxPLer;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ uTIfLNK0;
    public final pahtxf.XbU7b uYRSwDm;
    public final OKFkKs wtGiK9b;
    public final int yxejkub;
    public final List eszJ2B0a = new ArrayList();
    public final List aXYSYCVY = new ArrayList();
    public final List eLbhX59K = new ArrayList();
    public final List zDWsfFRp = new ArrayList();
    public final List ivfTYNl = new ArrayList();
    public final List osx7Pl0E = new ArrayList();
    public final Map dUI84 = new HashMap();
    public final List oZ7qYn = new ArrayList();
    public final List rjljd6i = new ArrayList();
    public final List zPJpxWz = new ArrayList();
    public List c1pvtY = new ArrayList();
    public final pahtxf.LksRT6 mK94T = new pahtxf.LksRT6();
    public final pahtxf.JmXmcSi eTQUrp = new pahtxf.JmXmcSi();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class AAnYcst {
        public static AAnYcst osx7Pl0E(List list, List list2, int i10, int i11, int i12) {
            return new N1vNRFSd(list, list2, i10, i11, i12);
        }

        public abstract List aXYSYCVY();

        public abstract int eLbhX59K();

        public abstract List eszJ2B0a();

        public abstract int ivfTYNl();

        public abstract int zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class LNd998w {
        public static LNd998w zPJpxWz(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
            return new XbU7b(i10, z10, i11, z11, z12, z13, z14, z15, range, z16);
        }

        public abstract int aXYSYCVY();

        public abstract boolean dUI84();

        public abstract Range eLbhX59K();

        public abstract int eszJ2B0a();

        public abstract boolean ivfTYNl();

        public abstract boolean oZ7qYn();

        public abstract boolean osx7Pl0E();

        public abstract boolean qLLw0g();

        public abstract boolean rjljd6i();

        public abstract boolean zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static Size[] eszJ2B0a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum RFQ3AA8 {
        WITHOUT_FEATURE_COMBO,
        WITH_FEATURE_COMBO,
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT
    }

    public JYfojWs(Context context, String str, androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u, W7Cnq5 w7Cnq5, knkelhif.MY3jR mY3jR) throws nuw20tz.XR9Xco {
        this.mTWLV = false;
        this.rJCQt16 = false;
        this.oyaOvpOs = false;
        this.n84TFkA9 = false;
        String str2 = (String) wodoxfe.HicDZW.dUI84(str);
        this.qLLw0g = str2;
        this.q1ORKN = (W7Cnq5) wodoxfe.HicDZW.dUI84(w7Cnq5);
        this.uYRSwDm = new pahtxf.XbU7b();
        this.eImdmIyv = O4Wup9pT.eLbhX59K(context);
        try {
            androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQELbhX59K = cWlPQz9u.eLbhX59K(str2);
            this.uTIfLNK0 = gMtmhHQELbhX59K;
            Integer num = (Integer) gMtmhHQELbhX59K.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.yxejkub = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) gMtmhHQELbhX59K.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.mTWLV = true;
                    } else if (i10 == 6) {
                        this.rJCQt16 = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.oyaOvpOs = true;
                    } else if (i10 == 1) {
                        this.n84TFkA9 = true;
                    }
                }
            }
            A1EmNsWL a1EmNsWL = new A1EmNsWL(this.uTIfLNK0);
            this.nyeBEo = a1EmNsWL;
            this.wtGiK9b = new OKFkKs(this.uTIfLNK0);
            rJCQt16();
            if (this.oyaOvpOs) {
                oyaOvpOs();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.jAM6dcNA = zHasSystemFeature;
            if (zHasSystemFeature) {
                q1ORKN();
            }
            if (a1EmNsWL.zDWsfFRp()) {
                qLLw0g();
            }
            boolean zOZ7qYn = TeLT1.oZ7qYn(this.uTIfLNK0);
            this.rtsRj = zOZ7qYn;
            if (zOZ7qYn) {
                mTWLV();
            }
            boolean zEszJ2B0a = GOAYge.eszJ2B0a(this.uTIfLNK0);
            this.bsO5Vo = zEszJ2B0a;
            if (zEszJ2B0a) {
                yxejkub();
            }
            jAM6dcNA();
            zDWsfFRp();
            this.jdF33N = mY3jR;
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw S104V.eszJ2B0a(e10);
        }
    }

    public static int d3penA(Map map) {
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            if (((nuw20tz.AfGFIA) it2.next()).eszJ2B0a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    public static int fk0tr(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static int gA0EO(Range range, Range range2) {
        wodoxfe.HicDZW.zPJpxWz((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static Size[] jdF33N(StreamConfigurationMap streamConfigurationMap, int i10, Rational rational) {
        Size[] outputSizes;
        try {
            outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        if (rational == null) {
            return outputSizes;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
                arrayList.add(size);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public static List m7KrVcu(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            int iOyaOvpOs = ((androidx.camera.core.impl.Ncz6mJ) it2.next()).oyaOvpOs(0);
            if (!arrayList2.contains(Integer.valueOf(iOyaOvpOs))) {
                arrayList2.add(Integer.valueOf(iOyaOvpOs));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Integer) it3.next()).intValue();
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) it4.next();
                if (iIntValue == ncz6mJ.oyaOvpOs(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(ncz6mJ)));
                }
            }
        }
        return arrayList;
    }

    public static Range osx7Pl0E(Range range, Range range2, Range range3) {
        double dFk0tr = fk0tr(range2.intersect(range));
        double dFk0tr2 = fk0tr(range3.intersect(range));
        double dFk0tr3 = dFk0tr2 / ((double) fk0tr(range3));
        double dFk0tr4 = dFk0tr / ((double) fk0tr(range2));
        return (dFk0tr2 <= dFk0tr ? dFk0tr2 != dFk0tr ? dFk0tr4 >= 0.5d || dFk0tr3 <= dFk0tr4 : dFk0tr3 <= dFk0tr4 && (dFk0tr3 != dFk0tr4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dFk0tr3 < 0.5d && dFk0tr3 < dFk0tr4) ? range2 : range3;
    }

    public static boolean rrOpSI(int i10, Range range, int i11) {
        return androidx.camera.core.impl.GAJbYy.eszJ2B0a.equals(range) || i11 >= i10 || i11 >= ((Integer) range.getUpper()).intValue();
    }

    public static boolean yiLiUsMh(List list, Map map) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((androidx.camera.core.impl.XbU7b) it2.next()).zDWsfFRp() == 4101) {
                return true;
            }
        }
        Iterator it3 = map.keySet().iterator();
        while (it3.hasNext()) {
            if (((androidx.camera.core.impl.Ncz6mJ) it3.next()).getInputFormat() == 4101) {
                return true;
            }
        }
        return false;
    }

    public final int aNB31q(int i10, int i11, Size size, boolean z10) {
        return Math.min(i10, eImdmIyv(i11, size, z10));
    }

    public androidx.camera.core.impl.S9Hj6Bxi akPTh9t(int i10, int i11, Size size, androidx.camera.core.impl.PxxW8Q1 pxxW8Q1) {
        return androidx.camera.core.impl.S9Hj6Bxi.q1ORKN(i11, size, fIz14cTt(i11), i10, androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.CAPTURE_SESSION_TABLES, pxxW8Q1);
    }

    public final boolean bsO5Vo(boolean z10, Boolean bool) {
        if (bool == null || bool.booleanValue() == z10) {
            return z10;
        }
        throw new IllegalStateException("All isStrictFpsRequired should be the same");
    }

    public final void bzHsCEa(LNd998w lNd998w, Range range, Size size, int i10, androidx.camera.core.impl.PxxW8Q1 pxxW8Q1, boolean z10, Map map, List list) {
        androidx.camera.core.impl.S9Hj6Bxi.AAnYcst aAnYcstIvfTYNl = androidx.camera.core.impl.S9Hj6Bxi.q1ORKN(i10, size, fIz14cTt(i10), lNd998w.eszJ2B0a(), lNd998w.qLLw0g() ? androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.FEATURE_COMBINATION_TABLE : androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.CAPTURE_SESSION_TABLES, pxxW8Q1).ivfTYNl();
        Range range2 = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
        int iEImdmIyv = (!range2.equals(range) || z10) ? eImdmIyv(i10, size, lNd998w.osx7Pl0E()) : IntCompanionObject.MAX_VALUE;
        if (lNd998w.ivfTYNl()) {
            if (aAnYcstIvfTYNl == androidx.camera.core.impl.S9Hj6Bxi.AAnYcst.NOT_SUPPORT) {
                return;
            }
            if (!range2.equals(range) && iEImdmIyv < ((Integer) range.getUpper()).intValue()) {
                return;
            }
        }
        Set hashSet = (Set) map.get(aAnYcstIvfTYNl);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(aAnYcstIvfTYNl, hashSet);
        }
        if (hashSet.contains(Integer.valueOf(iEImdmIyv))) {
            return;
        }
        list.add(size);
        hashSet.add(Integer.valueOf(iEImdmIyv));
    }

    public final Range c1pvtY(Range range, int i10, Range[] rangeArr) {
        Range rangeOsx7Pl0E = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
        if (rangeOsx7Pl0E.equals(range) || rangeArr == null) {
            return rangeOsx7Pl0E;
        }
        Range range2 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
        int iFk0tr = 0;
        for (Range range3 : rangeArr) {
            Objects.requireNonNull(range3);
            if (i10 >= ((Integer) range3.getLower()).intValue()) {
                if (rangeOsx7Pl0E.equals(androidx.camera.core.impl.GAJbYy.eszJ2B0a)) {
                    rangeOsx7Pl0E = range3;
                }
                if (range3.equals(range2)) {
                    return range3;
                }
                try {
                    int iFk0tr2 = fk0tr(range3.intersect(range2));
                    if (iFk0tr == 0) {
                        iFk0tr = iFk0tr2;
                    } else {
                        if (iFk0tr2 >= iFk0tr) {
                            rangeOsx7Pl0E = osx7Pl0E(range2, rangeOsx7Pl0E, range3);
                            iFk0tr = fk0tr(range2.intersect(rangeOsx7Pl0E));
                        }
                        range3 = rangeOsx7Pl0E;
                    }
                } catch (IllegalArgumentException unused) {
                    if (iFk0tr != 0 || (gA0EO(range3, range2) >= gA0EO(rangeOsx7Pl0E, range2) && (gA0EO(range3, range2) != gA0EO(rangeOsx7Pl0E, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeOsx7Pl0E.getUpper()).intValue() && fk0tr(range3) >= fk0tr(rangeOsx7Pl0E))))) {
                    }
                }
                rangeOsx7Pl0E = range3;
            }
        }
        return rangeOsx7Pl0E;
    }

    public final Size ceTXybVl() {
        Size[] outputSizes;
        try {
            outputSizes = this.uTIfLNK0.ivfTYNl().oZ7qYn().getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        Arrays.sort(outputSizes, new irvr1b.LNd998w(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = jo3h9.LNd998w.osx7Pl0E;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return null;
    }

    public final androidx.camera.core.impl.EzDLb dUI84(LNd998w lNd998w, List list, Map map, List list2, List list3) {
        Range rangeELbhX59K = lNd998w.eLbhX59K();
        androidx.camera.core.impl.EzDLb.GU39Hcg gU39Hcg = new androidx.camera.core.impl.EzDLb.GU39Hcg();
        for (int i10 = 0; i10 < list.size(); i10++) {
            androidx.camera.core.impl.S9Hj6Bxi s9Hj6Bxi = (androidx.camera.core.impl.S9Hj6Bxi) list.get(i10);
            Size sizeOZ7qYn = s9Hj6Bxi.oZ7qYn(fIz14cTt(s9Hj6Bxi.dUI84()));
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) list2.get(((Integer) list3.get(i10)).intValue());
            nuw20tz.AfGFIA afGFIA = (nuw20tz.AfGFIA) map.get(s9Hj6Bxi);
            Objects.requireNonNull(afGFIA);
            androidx.camera.core.impl.EzDLb.AAnYcst aAnYcstAXYSYCVY = knkelhif.MY3jR.aXYSYCVY(ncz6mJ, sizeOZ7qYn, afGFIA);
            aAnYcstAXYSYCVY.bsO5Vo(androidx.camera.core.impl.GAJbYy.eszJ2B0a.equals(rangeELbhX59K) ? fvzau.RFQ3AA8.qLLw0g : rangeELbhX59K);
            if (lNd998w.dUI84()) {
                aAnYcstAXYSYCVY.mK94T(2);
            }
            gU39Hcg.aXYSYCVY(aAnYcstAXYSYCVY.mTWLV());
            wodoxfe.HicDZW.zPJpxWz(gU39Hcg.osx7Pl0E(), "Cannot create a combined SessionConfig for feature combo after adding " + ncz6mJ + " with " + s9Hj6Bxi + " due to [" + gU39Hcg.zDWsfFRp() + "]; surfaceConfigList = " + list + ", featureSettings = " + lNd998w + ", newUseCaseConfigs = " + list2);
        }
        return gU39Hcg.eLbhX59K();
    }

    public final void dhljW(Map map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.oyaOvpOs || (streamConfigurationMap = (StreamConfigurationMap) this.uTIfLNK0.eszJ2B0a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), eTQUrp(streamConfigurationMap, i10, true, null));
    }

    public final int eImdmIyv(int i10, Size size, boolean z10) {
        wodoxfe.HicDZW.rjljd6i(!z10 || i10 == 34);
        return z10 ? this.wtGiK9b.oZ7qYn(size) : mK94T(this.uTIfLNK0, i10, size);
    }

    public List eLbhX59K(List list, int i10) {
        Rational rational;
        int iEszJ2B0a = this.mK94T.eszJ2B0a(this.qLLw0g, this.uTIfLNK0);
        if (iEszJ2B0a == 0) {
            rational = irvr1b.MY3jR.eszJ2B0a;
        } else if (iEszJ2B0a != 1) {
            rational = null;
            if (iEszJ2B0a == 2) {
                Size sizeDUI84 = fIz14cTt(256).dUI84(256);
                if (sizeDUI84 != null) {
                    rational = new Rational(sizeDUI84.getWidth(), sizeDUI84.getHeight());
                }
            } else if (iEszJ2B0a != 3) {
                throw new AssertionError("Undefined targetAspectRatio: " + iEszJ2B0a);
            }
        } else {
            rational = irvr1b.MY3jR.eLbhX59K;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Size size = (Size) it2.next();
                if (irvr1b.MY3jR.eszJ2B0a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.eTQUrp.eszJ2B0a(androidx.camera.core.impl.S9Hj6Bxi.osx7Pl0E(i10), list);
    }

    public final Size eTQUrp(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10, Rational rational) {
        Size[] sizeArrEszJ2B0a;
        Size[] sizeArrJdF33N = jdF33N(streamConfigurationMap, i10, rational);
        if (sizeArrJdF33N == null || sizeArrJdF33N.length == 0) {
            return null;
        }
        irvr1b.LNd998w lNd998w = new irvr1b.LNd998w();
        Size size = (Size) Collections.max(Arrays.asList(sizeArrJdF33N), lNd998w);
        Size size2 = jo3h9.LNd998w.eszJ2B0a;
        if (z10 && (sizeArrEszJ2B0a = MY3jR.eszJ2B0a(streamConfigurationMap, i10)) != null && sizeArrEszJ2B0a.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrEszJ2B0a), lNd998w);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), lNd998w);
    }

    public final Size egsKh(int i10) {
        CamcorderProfile camcorderProfileEszJ2B0a;
        int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iArr[i11];
            if (this.q1ORKN.aXYSYCVY(i10, i12) && (camcorderProfileEszJ2B0a = this.q1ORKN.eszJ2B0a(i10, i12)) != null) {
                return new Size(camcorderProfileEszJ2B0a.videoFrameWidth, camcorderProfileEszJ2B0a.videoFrameHeight);
            }
        }
        return null;
    }

    public androidx.camera.core.impl.SvaBAkIt f4bPf(int i10, List list, Map map, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean zHOK23P5;
        Range rangeYdGaB1bU;
        jNLC3lHE();
        boolean zQ1ORKN = OKFkKs.q1ORKN(list, map.keySet());
        Map mapZDWsfFRp = zQ1ORKN ? this.wtGiK9b.zDWsfFRp(map) : map;
        ArrayList arrayList = new ArrayList(mapZDWsfFRp.keySet());
        List listM7KrVcu = m7KrVcu(arrayList);
        Map mapDUI84 = this.nyeBEo.dUI84(list, arrayList, listM7KrVcu);
        nuw20tz.BcXKTU.eszJ2B0a("SupportedSurfaceCombination", "resolvedDynamicRanges = " + mapDUI84);
        boolean zYiLiUsMh = yiLiUsMh(list, mapZDWsfFRp);
        if (z13) {
            rangeYdGaB1bU = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
            zHOK23P5 = false;
        } else {
            zHOK23P5 = hOK23P5(list, arrayList);
            rangeYdGaB1bU = ydGaB1bU(list, arrayList, listM7KrVcu, zHOK23P5);
        }
        Range range = rangeYdGaB1bU;
        boolean z14 = zHOK23P5;
        if (z10 && !this.bsO5Vo && z12) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        return kOOHmYh(sMxPLer(mapDUI84.values(), range, z10, zYiLiUsMh, z12), oZ7qYn(i10, z11, mapDUI84, z10, zYiLiUsMh, zQ1ORKN, z12, false, range, z14), list, mapZDWsfFRp, arrayList, listM7KrVcu, mapDUI84, z13);
    }

    public androidx.camera.core.impl.KeEzd6Yp fIz14cTt(int i10) {
        if (!this.c1pvtY.contains(Integer.valueOf(i10))) {
            htsFy(this.sMxPLer.uYRSwDm(), jo3h9.LNd998w.ivfTYNl, i10);
            htsFy(this.sMxPLer.q1ORKN(), jo3h9.LNd998w.dUI84, i10);
            oqgjooY(this.sMxPLer.oZ7qYn(), i10, null);
            oqgjooY(this.sMxPLer.osx7Pl0E(), i10, irvr1b.MY3jR.eszJ2B0a);
            oqgjooY(this.sMxPLer.zDWsfFRp(), i10, irvr1b.MY3jR.eLbhX59K);
            dhljW(this.sMxPLer.mTWLV(), i10);
            this.c1pvtY.add(Integer.valueOf(i10));
        }
        return this.sMxPLer;
    }

    public final boolean gOqrBax(LNd998w lNd998w, List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((androidx.camera.core.impl.XbU7b) it2.next()).oZ7qYn());
        }
        irvr1b.LNd998w lNd998w2 = new irvr1b.LNd998w();
        for (androidx.camera.core.impl.Ncz6mJ ncz6mJ : map.keySet()) {
            List list2 = (List) map.get(ncz6mJ);
            wodoxfe.HicDZW.aXYSYCVY((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + ncz6mJ + ".");
            Size size = (Size) Collections.min(list2, lNd998w2);
            int inputFormat = ncz6mJ.getInputFormat();
            arrayList.add(androidx.camera.core.impl.S9Hj6Bxi.q1ORKN(inputFormat, size, fIz14cTt(inputFormat), lNd998w.eszJ2B0a(), androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.CAPTURE_SESSION_TABLES, ncz6mJ.bzHsCEa()));
        }
        Map map2 = Collections.EMPTY_MAP;
        List list3 = Collections.EMPTY_LIST;
        return ivfTYNl(lNd998w, arrayList, map2, list3, list3);
    }

    public final boolean hOK23P5(List list, List list2) {
        Iterator it2 = list.iterator();
        Boolean boolValueOf = null;
        while (it2.hasNext()) {
            boolValueOf = Boolean.valueOf(bsO5Vo(((androidx.camera.core.impl.XbU7b) it2.next()).zPJpxWz(), boolValueOf));
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            boolValueOf = Boolean.valueOf(bsO5Vo(((androidx.camera.core.impl.Ncz6mJ) it3.next()).hOK23P5(), boolValueOf));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void htsFy(Map map, Size size, int i10) {
        if (this.jAM6dcNA) {
            Size sizeETQUrp = eTQUrp(this.uTIfLNK0.ivfTYNl().oZ7qYn(), i10, false, null);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeETQUrp != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeETQUrp), new irvr1b.LNd998w());
            }
            map.put(numValueOf, size);
        }
    }

    public boolean ivfTYNl(LNd998w lNd998w, List list, Map map, List list2, List list3) {
        Iterator it2 = myMyVU(lNd998w).iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            z10 = ((androidx.camera.core.impl.KPH7ZX6) it2.next()).zDWsfFRp(list) != null;
            if (z10) {
                break;
            }
        }
        if (!z10 || !lNd998w.qLLw0g()) {
            return z10;
        }
        androidx.camera.core.impl.EzDLb ezDLbDUI84 = dUI84(lNd998w, list, map, list2, list3);
        boolean zEszJ2B0a = this.jdF33N.eszJ2B0a(ezDLbDUI84);
        Iterator it3 = ezDLbDUI84.yxejkub().iterator();
        while (it3.hasNext()) {
            ((androidx.camera.core.impl.BcXKTU) it3.next()).zDWsfFRp();
        }
        return zEszJ2B0a;
    }

    public final void jAM6dcNA() {
        this.sMxPLer = androidx.camera.core.impl.KeEzd6Yp.eszJ2B0a(jo3h9.LNd998w.eLbhX59K, new HashMap(), this.eImdmIyv.osx7Pl0E(), new HashMap(), z3luKc(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    public final void jNLC3lHE() {
        this.eImdmIyv.dUI84();
        if (this.sMxPLer == null) {
            jAM6dcNA();
        } else {
            this.sMxPLer = androidx.camera.core.impl.KeEzd6Yp.eszJ2B0a(this.sMxPLer.aXYSYCVY(), this.sMxPLer.uYRSwDm(), this.eImdmIyv.osx7Pl0E(), this.sMxPLer.q1ORKN(), this.sMxPLer.zPJpxWz(), this.sMxPLer.oZ7qYn(), this.sMxPLer.osx7Pl0E(), this.sMxPLer.zDWsfFRp(), this.sMxPLer.mTWLV());
        }
    }

    public final androidx.camera.core.impl.SvaBAkIt kOOHmYh(RFQ3AA8 rfq3aa8, LNd998w lNd998w, List list, Map map, List list2, List list3, Map map2, boolean z10) {
        nuw20tz.BcXKTU.eszJ2B0a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + rfq3aa8);
        int iOrdinal = rfq3aa8.ordinal();
        if (iOrdinal == 1) {
            return wZvYQ(oZ7qYn(lNd998w.eszJ2B0a(), lNd998w.zDWsfFRp(), map2, lNd998w.dUI84(), lNd998w.rjljd6i(), lNd998w.osx7Pl0E(), lNd998w.ivfTYNl(), true, lNd998w.eLbhX59K(), lNd998w.oZ7qYn()), list, map, list2, list3, map2, z10);
        }
        if (iOrdinal != 2) {
            return wZvYQ(lNd998w, list, map, list2, list3, map2, z10);
        }
        try {
            return wZvYQ(lNd998w, list, map, list2, list3, map2, z10);
        } catch (IllegalArgumentException e10) {
            nuw20tz.BcXKTU.aXYSYCVY("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e10);
            return wZvYQ(oZ7qYn(lNd998w.eszJ2B0a(), lNd998w.zDWsfFRp(), map2, lNd998w.dUI84(), lNd998w.rjljd6i(), lNd998w.osx7Pl0E(), lNd998w.ivfTYNl(), true, lNd998w.eLbhX59K(), lNd998w.oZ7qYn()), list, map, list2, list3, map2, z10);
        }
    }

    public final int mK94T(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, int i10, Size size) {
        androidx.camera.camera2.internal.compat.ZTkvew3 zTkvew3IvfTYNl = gMtmhHQ.ivfTYNl();
        Objects.requireNonNull(zTkvew3IvfTYNl);
        long jOsx7Pl0E = zTkvew3IvfTYNl.osx7Pl0E(i10, size);
        if (jOsx7Pl0E > 0) {
            return (int) (1.0E9d / jOsx7Pl0E);
        }
        if (!this.n84TFkA9) {
            return IntCompanionObject.MAX_VALUE;
        }
        nuw20tz.BcXKTU.q1ORKN("SupportedSurfaceCombination", "minFrameDuration: " + jOsx7Pl0E + " is invalid for imageFormat = " + i10 + ", size = " + size);
        return 0;
    }

    public final void mTWLV() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.zPJpxWz.addAll(LoLNhIF.uYRSwDm());
        }
    }

    public final List myMyVU(LNd998w lNd998w) {
        if (this.dUI84.containsKey(lNd998w)) {
            return (List) this.dUI84.get(lNd998w);
        }
        List arrayList = new ArrayList();
        if (lNd998w.qLLw0g()) {
            if (this.osx7Pl0E.isEmpty()) {
                uTIfLNK0();
            }
            arrayList.addAll(this.osx7Pl0E);
        } else if (lNd998w.rjljd6i()) {
            if (this.rjljd6i.isEmpty()) {
                rtsRj();
            }
            if (lNd998w.eszJ2B0a() == 0) {
                arrayList.addAll(this.rjljd6i);
            }
        } else if (lNd998w.osx7Pl0E()) {
            if (this.ivfTYNl.isEmpty()) {
                uYRSwDm();
            }
            arrayList.addAll(this.ivfTYNl);
        } else if (lNd998w.aXYSYCVY() == 8) {
            int iEszJ2B0a = lNd998w.eszJ2B0a();
            if (iEszJ2B0a == 1) {
                arrayList = this.eLbhX59K;
            } else if (iEszJ2B0a != 2) {
                arrayList.addAll(lNd998w.dUI84() ? this.zDWsfFRp : this.eszJ2B0a);
            } else {
                arrayList.addAll(this.aXYSYCVY);
                arrayList.addAll(this.eszJ2B0a);
            }
        } else if (lNd998w.aXYSYCVY() == 10 && lNd998w.eszJ2B0a() == 0) {
            arrayList.addAll(this.oZ7qYn);
        }
        this.dUI84.put(lNd998w, arrayList);
        return arrayList;
    }

    public final List n84TFkA9(List list) {
        Iterator it2 = list.iterator();
        int size = 1;
        while (it2.hasNext()) {
            size *= ((List) it2.next()).size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / ((List) list.get(0)).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List list2 = (List) list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add((Size) list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= ((List) list.get(i12 + 1)).size();
            }
        }
        return arrayList;
    }

    public final int nyeBEo(List list, boolean z10) {
        Iterator it2 = list.iterator();
        int iANB31q = IntCompanionObject.MAX_VALUE;
        while (it2.hasNext()) {
            androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) it2.next();
            iANB31q = aNB31q(iANB31q, xbU7b.zDWsfFRp(), xbU7b.dUI84(), z10);
        }
        return iANB31q;
    }

    public final LNd998w oZ7qYn(int i10, boolean z10, Map map, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
        int iD3penA = d3penA(map);
        if (i10 != 0 && z12) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.qLLw0g, androidx.camera.core.impl.UvR31Td.eszJ2B0a(i10)));
        }
        if (i10 != 0 && iD3penA == 10) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.qLLw0g, androidx.camera.core.impl.UvR31Td.eszJ2B0a(i10)));
        }
        if (i10 != 0 && z14) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Feature combination query is not currently supported in %s camera mode.", this.qLLw0g, androidx.camera.core.impl.UvR31Td.eszJ2B0a(i10)));
        }
        if (z13 && z14) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z13 && !this.wtGiK9b.uTIfLNK0()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z14 && range == androidx.camera.core.impl.GAJbYy.eszJ2B0a && z15) {
            range = fvzau.RFQ3AA8.qLLw0g;
        }
        return LNd998w.zPJpxWz(i10, z10, iD3penA, z11, z12, z13, z14, z15, range, z16);
    }

    public final void oqgjooY(Map map, int i10, Rational rational) {
        Size sizeETQUrp = eTQUrp(this.uTIfLNK0.ivfTYNl().oZ7qYn(), i10, true, rational);
        if (sizeETQUrp != null) {
            map.put(Integer.valueOf(i10), sizeETQUrp);
        }
    }

    public final void oyaOvpOs() {
        this.aXYSYCVY.addAll(LoLNhIF.mTWLV());
    }

    public final void q1ORKN() {
        this.eLbhX59K.addAll(LoLNhIF.dUI84());
    }

    public final void qLLw0g() {
        this.oZ7qYn.addAll(LoLNhIF.ivfTYNl());
    }

    public final void rJCQt16() {
        this.eszJ2B0a.addAll(LoLNhIF.zDWsfFRp(this.yxejkub, this.mTWLV, this.rJCQt16));
        this.eszJ2B0a.addAll(this.uYRSwDm.eszJ2B0a(this.qLLw0g));
    }

    public Map rjljd6i(Map map, LNd998w lNd998w, boolean z10) {
        HashMap map2 = new HashMap();
        for (androidx.camera.core.impl.Ncz6mJ ncz6mJ : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            List list = (List) map.get(ncz6mJ);
            Objects.requireNonNull(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bzHsCEa(lNd998w, lNd998w.eLbhX59K(), (Size) it2.next(), ncz6mJ.getInputFormat(), ncz6mJ.bzHsCEa(), z10, map3, arrayList);
            }
            map2.put(ncz6mJ, arrayList);
        }
        return map2;
    }

    public final void rtsRj() {
        this.rjljd6i.addAll(LoLNhIF.yxejkub());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    public final RFQ3AA8 sMxPLer(Collection collection, Range range, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return RFQ3AA8.WITHOUT_FEATURE_COMBO;
        }
        ?? Contains = collection.contains(nuw20tz.AfGFIA.osx7Pl0E);
        int i10 = Contains;
        if (range != null) {
            i10 = Contains;
            if (((Integer) range.getUpper()).intValue() == 60) {
                i10 = Contains + 1;
            }
        }
        if (z10) {
            i10++;
        }
        if (z11) {
            i10++;
        }
        if (i10 > 1) {
            return RFQ3AA8.WITH_FEATURE_COMBO;
        }
        return i10 == 1 ? RFQ3AA8.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : RFQ3AA8.WITHOUT_FEATURE_COMBO;
    }

    public final Range sVizei(Range range, Range range2, boolean z10) {
        Range range3 = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (!range3.equals(range)) {
            if (z10) {
                wodoxfe.HicDZW.zPJpxWz(range == range2, "All targetFrameRate should be the same if strict fps is required");
                return range;
            }
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    public final Pair sgXstV(LNd998w lNd998w, List list, List list2, List list3, List list4, int i10, Map map, Map map2) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) it2.next();
            arrayList.add(xbU7b.oZ7qYn());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), xbU7b);
            }
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            Size size = (Size) list2.get(i11);
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) list3.get(((Integer) list4.get(i11)).intValue());
            int inputFormat = ncz6mJ.getInputFormat();
            arrayList.add(androidx.camera.core.impl.S9Hj6Bxi.q1ORKN(inputFormat, size, fIz14cTt(inputFormat), lNd998w.eszJ2B0a(), lNd998w.qLLw0g() ? androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.FEATURE_COMBINATION_TABLE : androidx.camera.core.impl.S9Hj6Bxi.RFQ3AA8.CAPTURE_SESSION_TABLES, ncz6mJ.bzHsCEa()));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), ncz6mJ);
            }
            i10 = aNB31q(i10, ncz6mJ.getInputFormat(), size, lNd998w.osx7Pl0E());
        }
        return new Pair(arrayList, Integer.valueOf(i10));
    }

    public final void uTIfLNK0() {
        this.osx7Pl0E.addAll(LoLNhIF.eLbhX59K());
    }

    public final void uYRSwDm() {
        if (this.wtGiK9b.uTIfLNK0()) {
            this.ivfTYNl.clear();
            Size sizeRjljd6i = this.wtGiK9b.rjljd6i();
            if (sizeRjljd6i != null) {
                this.ivfTYNl.addAll(LoLNhIF.aXYSYCVY(sizeRjljd6i, fIz14cTt(34)));
            }
        }
    }

    public final androidx.camera.core.impl.SvaBAkIt wZvYQ(LNd998w lNd998w, List list, Map map, List list2, List list3, Map map2, boolean z10) {
        HashMap map3;
        HashMap map4;
        int i10;
        List list4 = list;
        List list5 = list2;
        nuw20tz.BcXKTU.eszJ2B0a("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + lNd998w);
        if (!lNd998w.qLLw0g() && !gOqrBax(lNd998w, list, map)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.qLLw0g + ".  May be attempting to bind too many use cases. Existing surfaces: " + list4 + ". New configs: " + list5 + ". GroupableFeature settings: " + lNd998w);
        }
        Map mapRjljd6i = rjljd6i(map, lNd998w, z10);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) list5.get(((Integer) it2.next()).intValue());
            List list6 = (List) mapRjljd6i.get(ncz6mJ);
            if (list6 == null) {
                list6 = Collections.EMPTY_LIST;
            }
            arrayList.add(eLbhX59K(list6, ncz6mJ.getInputFormat()));
        }
        List listZPJpxWz = lNd998w.osx7Pl0E() ? this.wtGiK9b.zPJpxWz(arrayList) : n84TFkA9(arrayList);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        boolean zZDWsfFRp = TeLT1.zDWsfFRp(list4, list5);
        int iNyeBEo = nyeBEo(list4, lNd998w.osx7Pl0E());
        List listWtGiK9b = null;
        if (!this.rtsRj || zZDWsfFRp) {
            map3 = map7;
            map4 = map8;
            i10 = iNyeBEo;
        } else {
            Iterator it3 = listZPJpxWz.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    map3 = map7;
                    map4 = map8;
                    i10 = iNyeBEo;
                    break;
                }
                Pair pairSgXstV = sgXstV(lNd998w, list4, (List) it3.next(), list5, list3, iNyeBEo, map7, map8);
                map3 = map7;
                map4 = map8;
                i10 = iNyeBEo;
                listWtGiK9b = wtGiK9b(lNd998w, (List) pairSgXstV.first, map3, map4);
                if (listWtGiK9b != null) {
                    break;
                }
                map3.clear();
                map4.clear();
                list5 = list2;
                map7 = map3;
                iNyeBEo = i10;
                list4 = list;
                map8 = map4;
            }
            nuw20tz.BcXKTU.eszJ2B0a("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + listWtGiK9b);
        }
        List list7 = listWtGiK9b;
        HashMap map9 = map3;
        HashMap map10 = map4;
        AAnYcst aAnYcstZPJpxWz = zPJpxWz(lNd998w, list, list2, list3, listZPJpxWz, list7, map2, i10, z10);
        nuw20tz.BcXKTU.eszJ2B0a("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + aAnYcstZPJpxWz);
        List listEszJ2B0a = aAnYcstZPJpxWz.eszJ2B0a();
        int iZDWsfFRp = aAnYcstZPJpxWz.zDWsfFRp();
        List listAXYSYCVY = aAnYcstZPJpxWz.aXYSYCVY();
        int iIvfTYNl = aAnYcstZPJpxWz.ivfTYNl();
        int iELbhX59K = aAnYcstZPJpxWz.eLbhX59K();
        if (listEszJ2B0a == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.qLLw0g + " and Hardware level: " + this.yxejkub + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        Range rangeC1pvtY = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
        if (rangeC1pvtY.equals(lNd998w.eLbhX59K())) {
            iELbhX59K = iELbhX59K;
            if (lNd998w.osx7Pl0E()) {
                rangeC1pvtY = c1pvtY(OKFkKs.osx7Pl0E, iZDWsfFRp, this.wtGiK9b.osx7Pl0E(listEszJ2B0a));
            }
        } else {
            Range[] rangeArrOsx7Pl0E = lNd998w.osx7Pl0E() ? this.wtGiK9b.osx7Pl0E(listEszJ2B0a) : (Range[]) this.uTIfLNK0.eszJ2B0a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            Range rangeC1pvtY2 = c1pvtY(lNd998w.eLbhX59K(), iZDWsfFRp, rangeArrOsx7Pl0E);
            if (lNd998w.ivfTYNl() || lNd998w.oZ7qYn()) {
                wodoxfe.HicDZW.aXYSYCVY(rangeC1pvtY2.equals(lNd998w.eLbhX59K()), "Target FPS range " + lNd998w.eLbhX59K() + " is not supported. Max FPS supported by the calculated best combination: " + iZDWsfFRp + ". Calculated best FPS range for device: " + rangeC1pvtY2 + ". Device supported FPS ranges: " + Arrays.toString(rangeArrOsx7Pl0E));
            }
            rangeC1pvtY = rangeC1pvtY2;
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            androidx.camera.core.impl.Ncz6mJ ncz6mJ2 = (androidx.camera.core.impl.Ncz6mJ) it4.next();
            Iterator it5 = it4;
            androidx.camera.core.impl.GAJbYy.MY3jR mY3jROZ7qYn = androidx.camera.core.impl.GAJbYy.eszJ2B0a((Size) listEszJ2B0a.get(list3.indexOf(Integer.valueOf(list2.indexOf(ncz6mJ2))))).dUI84(lNd998w.osx7Pl0E() ? 1 : 0).aXYSYCVY((nuw20tz.AfGFIA) wodoxfe.HicDZW.dUI84((nuw20tz.AfGFIA) map2.get(ncz6mJ2))).zDWsfFRp(TeLT1.ivfTYNl(ncz6mJ2)).oZ7qYn(lNd998w.zDWsfFRp());
            if (!androidx.camera.core.impl.GAJbYy.eszJ2B0a.equals(rangeC1pvtY)) {
                mY3jROZ7qYn.eLbhX59K(rangeC1pvtY);
            }
            map6.put(ncz6mJ2, mY3jROZ7qYn.eszJ2B0a());
            it4 = it5;
        }
        if (list7 != null && iZDWsfFRp == iIvfTYNl && listEszJ2B0a.size() == listAXYSYCVY.size()) {
            for (int i11 = 0; i11 < listEszJ2B0a.size(); i11++) {
                if (((Size) listEszJ2B0a.get(i11)).equals(listAXYSYCVY.get(i11))) {
                }
            }
            if (!TeLT1.qLLw0g(this.uTIfLNK0, list, map6, map5)) {
                TeLT1.q1ORKN(map6, map5, map9, map10, list7);
            }
        }
        return new androidx.camera.core.impl.SvaBAkIt(map6, map5, iELbhX59K);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List wtGiK9b(LNd998w lNd998w, List list, Map map, Map map2) {
        if (!TeLT1.uYRSwDm(lNd998w)) {
            return null;
        }
        Iterator it2 = this.zPJpxWz.iterator();
        while (it2.hasNext()) {
            final List listZDWsfFRp = ((androidx.camera.core.impl.KPH7ZX6) it2.next()).zDWsfFRp(list);
            if (listZDWsfFRp != null) {
                boolean zEszJ2B0a = TeLT1.eszJ2B0a(map, map2, listZDWsfFRp);
                UnsafeLazyImpl unsafeLazyImpl = new UnsafeLazyImpl(new Function0() { // from class: w1kfa9.IeqQhX
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(TeLT1.eLbhX59K(this.njNibPNp.uTIfLNK0, listZDWsfFRp));
                    }
                });
                if (zEszJ2B0a && ((Boolean) unsafeLazyImpl.getValue()).booleanValue()) {
                    return listZDWsfFRp;
                }
            }
        }
        return null;
    }

    public final Range ydGaB1bU(List list, List list2, List list3, boolean z10) {
        Range rangeSVizei = androidx.camera.core.impl.GAJbYy.eszJ2B0a;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            rangeSVizei = sVizei(((androidx.camera.core.impl.XbU7b) it2.next()).rjljd6i(), rangeSVizei, z10);
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            Range rangeFIz14cTt = ((androidx.camera.core.impl.Ncz6mJ) list2.get(((Integer) it3.next()).intValue())).fIz14cTt(androidx.camera.core.impl.GAJbYy.eszJ2B0a);
            Objects.requireNonNull(rangeFIz14cTt);
            rangeSVizei = sVizei(rangeFIz14cTt, rangeSVizei, z10);
        }
        return rangeSVizei;
    }

    public final void yxejkub() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.zDWsfFRp.addAll(LoLNhIF.q1ORKN());
        }
    }

    public final Size z3luKc() {
        try {
            Size sizeEgsKh = egsKh(Integer.parseInt(this.qLLw0g));
            if (sizeEgsKh != null) {
                return sizeEgsKh;
            }
        } catch (NumberFormatException unused) {
        }
        Size sizeCeTXybVl = ceTXybVl();
        return sizeCeTXybVl != null ? sizeCeTXybVl : jo3h9.LNd998w.zDWsfFRp;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0112 A[PHI: r6 r7 r10
  0x0112: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v1 boolean), (r6v3 boolean) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r7v3 int) = (r7v1 int), (r7v1 int), (r7v5 int), (r7v6 int) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r10v3 java.util.List) = (r10v1 java.util.List), (r10v1 java.util.List), (r10v5 java.util.List), (r10v6 java.util.List) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final AAnYcst zPJpxWz(final LNd998w lNd998w, List list, final List list2, final List list3, List list4, List list5, Map map, int i10, boolean z10) {
        LNd998w lNd998w2;
        Range rangeELbhX59K = lNd998w.eLbhX59K();
        Iterator it2 = list4.iterator();
        int i11 = IntCompanionObject.MAX_VALUE;
        boolean z11 = false;
        int i12 = IntCompanionObject.MAX_VALUE;
        boolean z12 = false;
        int i13 = IntCompanionObject.MAX_VALUE;
        List list6 = null;
        List list7 = null;
        while (true) {
            if (!it2.hasNext()) {
                lNd998w2 = lNd998w;
                break;
            }
            List list8 = (List) it2.next();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Pair pairSgXstV = sgXstV(lNd998w, list, list8, list2, list3, i10, map2, map3);
            final List list9 = (List) pairSgXstV.first;
            int iIntValue = ((Integer) pairSgXstV.second).intValue();
            boolean zRrOpSI = rrOpSI(i10, rangeELbhX59K, iIntValue);
            final HashMap map4 = new HashMap();
            Iterator it3 = it2;
            int i14 = 0;
            while (i14 < list9.size()) {
                androidx.camera.core.impl.S9Hj6Bxi s9Hj6Bxi = (androidx.camera.core.impl.S9Hj6Bxi) list9.get(i14);
                nuw20tz.AfGFIA afGFIAELbhX59K = nuw20tz.AfGFIA.eLbhX59K;
                int i15 = i14;
                if (map2.containsKey(Integer.valueOf(i15))) {
                    androidx.camera.core.impl.XbU7b xbU7b = (androidx.camera.core.impl.XbU7b) map2.get(Integer.valueOf(i15));
                    Objects.requireNonNull(xbU7b);
                    afGFIAELbhX59K = xbU7b.eLbhX59K();
                } else {
                    if (map3.containsKey(Integer.valueOf(i15))) {
                        androidx.camera.core.impl.Ncz6mJ ncz6mJ = (androidx.camera.core.impl.Ncz6mJ) map3.get(Integer.valueOf(i15));
                        Objects.requireNonNull(ncz6mJ);
                        afGFIAELbhX59K = (nuw20tz.AfGFIA) map.get(ncz6mJ);
                    }
                    map4.put(s9Hj6Bxi, afGFIAELbhX59K);
                    i14 = i15 + 1;
                }
                map4.put(s9Hj6Bxi, afGFIAELbhX59K);
                i14 = i15 + 1;
            }
            UnsafeLazyImpl unsafeLazyImpl = new UnsafeLazyImpl(new Function0() { // from class: w1kfa9.Rdh1Vb
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(this.njNibPNp.ivfTYNl(lNd998w, list9, map4, list2, list3));
                }
            });
            if (z10 && ((Boolean) unsafeLazyImpl.getValue()).booleanValue() && (i11 == Integer.MAX_VALUE || i11 < iIntValue)) {
                i11 = iIntValue;
            }
            if (!z11 && ((Boolean) unsafeLazyImpl.getValue()).booleanValue()) {
                if (i12 == Integer.MAX_VALUE || i12 < iIntValue) {
                    i12 = iIntValue;
                    list6 = list8;
                }
                if (!zRrOpSI) {
                    if (list5 == null) {
                    }
                    it2 = it3;
                } else {
                    if (z12 && !z10) {
                        lNd998w2 = lNd998w;
                        i12 = iIntValue;
                        list6 = list8;
                        break;
                    }
                    z11 = true;
                    i12 = iIntValue;
                    list6 = list8;
                    if (list5 == null) {
                    }
                    it2 = it3;
                }
            } else {
                if (list5 == null && !z12) {
                    lNd998w2 = lNd998w;
                    if (wtGiK9b(lNd998w2, list9, map2, map3) != null) {
                        if (i13 == Integer.MAX_VALUE || i13 < iIntValue) {
                            i13 = iIntValue;
                            list7 = list8;
                        }
                        if (!zRrOpSI) {
                            continue;
                        } else {
                            if (z11 && !z10) {
                                i13 = iIntValue;
                                list7 = list8;
                                break;
                            }
                            z12 = true;
                            i13 = iIntValue;
                            list7 = list8;
                        }
                    } else {
                        continue;
                    }
                }
                it2 = it3;
            }
        }
        return (!lNd998w2.ivfTYNl() || androidx.camera.core.impl.GAJbYy.eszJ2B0a.equals(rangeELbhX59K) || (i12 != Integer.MAX_VALUE && i12 >= ((Integer) rangeELbhX59K.getUpper()).intValue())) ? AAnYcst.osx7Pl0E(list6, list7, i12, i13, i11) : AAnYcst.osx7Pl0E(null, null, IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);
    }

    public final void zDWsfFRp() {
    }
}
