package o6e1e5;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.GMtmhHQ;
import androidx.camera.core.impl.IvVqPzQ;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.QChIE25g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nuw20tz.AXWzg4r;
import nuw20tz.AfGFIA;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;
import nuw20tz.HUwff;
import nuw20tz.OTtpwH;
import nuw20tz.Qq2TyU2J;
import nuw20tz.Sk4GIh;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements nuw20tz.Bv3FS {
    public final GMtmhHQ ca3iT;
    public final CkUmZ9 gmzPK;
    public final Qq2TyU2J lw3QOa;
    public final VVpVRy nhkrxQ;
    public final androidx.camera.core.impl.N1vNRFSd njNibPNp;
    public OTtpwH pz7TsV;
    public final Qq2TyU2J qLTwSRg;
    public Sk4GIh sRtu3PUY;
    public final androidx.camera.core.impl.N1vNRFSd vo5p9AUA;
    public final ctc37xy.MY3jR vskcqLTQ;
    public n71byuu.W7Cnq5 ytgMq;
    public final nuw20tz.O5Z56VT6 zYD7SXW6;
    public final List xINpNt2d = new ArrayList();
    public final List fdmP9GD = new ArrayList();
    public List dNE3s = Collections.EMPTY_LIST;
    public int i2VlO = 0;
    public Range zigsCJW = GAJbYy.eszJ2B0a;
    public final Object bBHqyf = new Object();
    public boolean xnFvJEz = true;
    public D4KLUvX cOkM2 = null;
    public final fshvj5bu.N1vNRFSd kEFka3 = new fshvj5bu.N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Ncz6mJ aXYSYCVY;
        public Ncz6mJ eszJ2B0a;

        public AAnYcst(Ncz6mJ ncz6mJ, Ncz6mJ ncz6mJ2) {
            this.eszJ2B0a = ncz6mJ;
            this.aXYSYCVY = ncz6mJ2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Exception {
        public MY3jR() {
        }

        public MY3jR(String str) {
            super(str);
        }

        public MY3jR(Throwable th2) {
            super(th2);
        }
    }

    public XbU7b(QChIE25g qChIE25g, QChIE25g qChIE25g2, androidx.camera.core.impl.LNd998w lNd998w, androidx.camera.core.impl.LNd998w lNd998w2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2, ctc37xy.MY3jR mY3jR, VVpVRy vVpVRy, CkUmZ9 ckUmZ9) {
        this.ca3iT = lNd998w.wtGiK9b();
        this.njNibPNp = new androidx.camera.core.impl.N1vNRFSd(qChIE25g, lNd998w);
        if (qChIE25g2 == null || lNd998w2 == null) {
            this.vo5p9AUA = null;
        } else {
            this.vo5p9AUA = new androidx.camera.core.impl.N1vNRFSd(qChIE25g2, lNd998w2);
        }
        this.lw3QOa = qq2TyU2J;
        this.qLTwSRg = qq2TyU2J2;
        this.vskcqLTQ = mY3jR;
        this.gmzPK = ckUmZ9;
        this.zYD7SXW6 = nuw20tz.O5Z56VT6.aXYSYCVY(lNd998w, lNd998w2);
        this.nhkrxQ = vVpVRy;
    }

    public static boolean akPTh9t(Sk4GIh sk4GIh) {
        return sk4GIh instanceof HUwff;
    }

    public static void baBvqf(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            ((Sk4GIh) entry.getKey()).kOOHmYh((Set) entry.getValue());
        }
    }

    public static boolean bzHsCEa(Collection collection) {
        Iterator it2 = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (akPTh9t(sk4GIh) || n71byuu.W7Cnq5.pIeOLUO0(sk4GIh)) {
                z11 = true;
            } else if (kOOHmYh(sk4GIh)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    private int d3penA() {
        synchronized (this.bBHqyf) {
            try {
                return this.vskcqLTQ.dUI84() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean dhljW(Sk4GIh sk4GIh) {
        if (sk4GIh != null) {
            if (sk4GIh.q1ORKN().ivfTYNl(Ncz6mJ.z3luKc)) {
                return sk4GIh.q1ORKN().jNLC3lHE() == CkUmZ9.AAnYcst.VIDEO_CAPTURE;
            }
            sk4GIh.toString();
        }
        return false;
    }

    public static Collection eImdmIyv(Collection collection, Sk4GIh sk4GIh, n71byuu.W7Cnq5 w7Cnq5) {
        ArrayList arrayList = new ArrayList(collection);
        if (sk4GIh != null) {
            arrayList.add(sk4GIh);
        }
        if (w7Cnq5 != null) {
            arrayList.add(w7Cnq5);
            arrayList.removeAll(w7Cnq5.zgyCN88q());
        }
        return arrayList;
    }

    public static Matrix eTQUrp(Rect rect, Size size) {
        wodoxfe.HicDZW.aXYSYCVY(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static Ncz6mJ egsKh(CkUmZ9 ckUmZ9, n71byuu.W7Cnq5 w7Cnq5) {
        Ncz6mJ ncz6mJUTIfLNK0 = new HUwff.MY3jR().dUI84().uTIfLNK0(false, ckUmZ9);
        if (ncz6mJUTIfLNK0 == null) {
            return null;
        }
        B7jyquGm b7jyquGmOFBLnx7 = B7jyquGm.oFBLnx7(ncz6mJUTIfLNK0);
        b7jyquGmOFBLnx7.gbFHS2(Gyx10a.ydGaB1bU);
        return w7Cnq5.jdF33N(b7jyquGmOFBLnx7).ivfTYNl();
    }

    public static Map f4bPf(Collection collection, CkUmZ9 ckUmZ9, CkUmZ9 ckUmZ10, int i10, Range range) {
        HashMap map = new HashMap();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            map.put(sk4GIh, new AAnYcst(n71byuu.W7Cnq5.pIeOLUO0(sk4GIh) ? egsKh(ckUmZ9, (n71byuu.W7Cnq5) sk4GIh) : sk4GIh.uTIfLNK0(false, ckUmZ9), n84TFkA9(sk4GIh, sk4GIh.uTIfLNK0(true, ckUmZ10), i10, range)));
        }
        return map;
    }

    public static boolean fIz14cTt(GAJbYy gAJbYy, EzDLb ezDLb) {
        D4KLUvX d4KLUvXZDWsfFRp = gAJbYy.zDWsfFRp();
        D4KLUvX d4KLUvXDUI84 = ezDLb.dUI84();
        Objects.requireNonNull(d4KLUvXZDWsfFRp);
        if (d4KLUvXZDWsfFRp.dUI84().size() != ezDLb.dUI84().dUI84().size()) {
            return true;
        }
        for (D4KLUvX.MY3jR mY3jR : d4KLUvXZDWsfFRp.dUI84()) {
            if (!d4KLUvXDUI84.ivfTYNl(mY3jR) || !Objects.equals(d4KLUvXDUI84.eszJ2B0a(mY3jR), d4KLUvXZDWsfFRp.eszJ2B0a(mY3jR))) {
                return true;
            }
        }
        return false;
    }

    public static boolean gOqrBax(Collection collection) {
        Iterator it2 = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (akPTh9t(sk4GIh) || n71byuu.W7Cnq5.pIeOLUO0(sk4GIh)) {
                z10 = true;
            } else if (kOOHmYh(sk4GIh)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    public static List gbFHS2(List list, Collection collection) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).jNLC3lHE(null);
            Iterator it3 = list.iterator();
            if (it3.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it3.next());
                throw null;
            }
        }
        return arrayList;
    }

    public static boolean hOK23P5(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (dhljW((Sk4GIh) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean htsFy(Collection collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (sk4GIh.fk0tr(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    public static /* synthetic */ void ivfTYNl(Surface surface, SurfaceTexture surfaceTexture, Wl27nX2.W7Cnq5 w7Cnq5) {
        surface.release();
        surfaceTexture.release();
    }

    public static boolean jNLC3lHE(List... listArr) {
        boolean z10 = false;
        for (List list : listArr) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Sk4GIh) it2.next()).yxejkub() != null) {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                return z10;
            }
        }
        return z10;
    }

    public static boolean kOOHmYh(Sk4GIh sk4GIh) {
        return sk4GIh instanceof B7egvu;
    }

    public static boolean m7KrVcu(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (kOOHmYh(sk4GIh)) {
                Ncz6mJ ncz6mJQ1ORKN = sk4GIh.q1ORKN();
                D4KLUvX.MY3jR mY3jR = IvVqPzQ.yiLiUsMh;
                if (ncz6mJQ1ORKN.ivfTYNl(mY3jR) && ((Integer) wodoxfe.HicDZW.dUI84((Integer) ncz6mJQ1ORKN.eszJ2B0a(mY3jR))).intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Ncz6mJ n84TFkA9(Sk4GIh sk4GIh, Ncz6mJ ncz6mJ, int i10, Range range) {
        B7jyquGm b7jyquGmOFBLnx7 = ncz6mJ != null ? B7jyquGm.oFBLnx7(ncz6mJ) : B7jyquGm.zlPyDfl();
        b7jyquGmOFBLnx7.f4bPf(Ncz6mJ.nyeBEo, Integer.valueOf(i10));
        if (!GAJbYy.eszJ2B0a.equals(range)) {
            b7jyquGmOFBLnx7.uYRSwDm(Ncz6mJ.wtGiK9b, D4KLUvX.RFQ3AA8.HIGH_PRIORITY_REQUIRED, range);
            b7jyquGmOFBLnx7.f4bPf(Ncz6mJ.jdF33N, Boolean.TRUE);
        }
        return sk4GIh.jdF33N(b7jyquGmOFBLnx7).ivfTYNl();
    }

    public static Map oyaOvpOs(Collection collection, knkelhif.AAnYcst aAnYcst) {
        HashMap map = new HashMap();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            map.put(sk4GIh, sk4GIh.yxejkub());
            sk4GIh.kOOHmYh(aAnYcst != null ? aAnYcst.eszJ2B0a() : null);
        }
        return map;
    }

    public static boolean rrOpSI(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (kOOHmYh(sk4GIh)) {
                Ncz6mJ ncz6mJQ1ORKN = sk4GIh.q1ORKN();
                D4KLUvX.MY3jR mY3jR = IvVqPzQ.yiLiUsMh;
                if (ncz6mJQ1ORKN.ivfTYNl(mY3jR) && ((Integer) wodoxfe.HicDZW.dUI84((Integer) ncz6mJQ1ORKN.eszJ2B0a(mY3jR))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean sVizei(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (wZvYQ(((Sk4GIh) it2.next()).q1ORKN().c1pvtY())) {
                return true;
            }
        }
        return false;
    }

    public static boolean wZvYQ(AfGFIA afGFIA) {
        return (afGFIA.eszJ2B0a() == 10) || (afGFIA.aXYSYCVY() != 1 && afGFIA.aXYSYCVY() != 0);
    }

    public static void wtGiK9b(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).kOOHmYh(null);
        }
    }

    public static void yRhi0ouT(List list, Collection collection, Collection collection2) {
        List listGbFHS2 = gbFHS2(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List listGbFHS3 = gbFHS2(listGbFHS2, arrayList);
        if (listGbFHS3.isEmpty()) {
            return;
        }
        BcXKTU.q1ORKN("CameraUseCaseAdapter", "Unused effects: " + listGbFHS3);
    }

    public static /* synthetic */ void zDWsfFRp(Wl27nX2 wl27nX2) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(wl27nX2.rJCQt16().getWidth(), wl27nX2.rJCQt16().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        wl27nX2.sMxPLer(surface, dqrdahh.MY3jR.eszJ2B0a(), new wodoxfe.MY3jR() { // from class: o6e1e5.LNd998w
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                XbU7b.ivfTYNl(surface, surfaceTexture, (Wl27nX2.W7Cnq5) obj);
            }
        });
    }

    public final boolean aNB31q() {
        synchronized (this.bBHqyf) {
            this.ca3iT.ceTXybVl(null);
        }
        return false;
    }

    @Override // nuw20tz.Bv3FS
    public AXWzg4r aXYSYCVY() {
        return this.njNibPNp.aXYSYCVY();
    }

    public o6e1e5.AAnYcst ajI4U(Collection collection, knkelhif.AAnYcst aAnYcst, boolean z10) {
        o6e1e5.AAnYcst aAnYcstC1pvtY;
        BcXKTU.eszJ2B0a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + aAnYcst);
        synchronized (this.bBHqyf) {
            rtsRj();
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.xINpNt2d);
            linkedHashSet.addAll(collection);
            Map mapOyaOvpOs = oyaOvpOs(linkedHashSet, aAnYcst);
            try {
                try {
                    aAnYcstC1pvtY = c1pvtY(linkedHashSet, this.vo5p9AUA != null, z10);
                    baBvqf(mapOyaOvpOs);
                } catch (IllegalArgumentException e10) {
                    throw new MY3jR(e10);
                }
            } catch (Throwable th2) {
                baBvqf(mapOyaOvpOs);
                throw th2;
            }
        }
        return aAnYcstC1pvtY;
    }

    public void bsO5Vo() {
        synchronized (this.bBHqyf) {
            try {
                if (!this.xnFvJEz) {
                    if (!this.fdmP9GD.isEmpty()) {
                        this.njNibPNp.oZ7qYn(this.ca3iT);
                        androidx.camera.core.impl.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                        if (n1vNRFSd != null) {
                            n1vNRFSd.oZ7qYn(this.ca3iT);
                        }
                    }
                    this.njNibPNp.uYRSwDm(this.fdmP9GD);
                    androidx.camera.core.impl.N1vNRFSd n1vNRFSd2 = this.vo5p9AUA;
                    if (n1vNRFSd2 != null) {
                        n1vNRFSd2.uYRSwDm(this.fdmP9GD);
                    }
                    zlPyDfl();
                    Iterator it2 = this.fdmP9GD.iterator();
                    while (it2.hasNext()) {
                        ((Sk4GIh) it2.next()).sgXstV();
                    }
                    this.xnFvJEz = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final o6e1e5.AAnYcst c1pvtY(Collection collection, boolean z10, boolean z11) {
        Bv3FS bv3FSEszJ2B0a;
        boolean z12 = z11;
        nyeBEo(collection);
        if (!z10 && e13FQ6(collection)) {
            return c1pvtY(collection, true, z12);
        }
        n71byuu.W7Cnq5 w7Cnq5Fk0tr = fk0tr(collection, z10);
        Sk4GIh sk4GIhMK94T = mK94T(collection, w7Cnq5Fk0tr);
        Collection<?> collectionEImdmIyv = eImdmIyv(collection, sk4GIhMK94T, w7Cnq5Fk0tr);
        ArrayList arrayList = new ArrayList(collectionEImdmIyv);
        arrayList.removeAll(this.fdmP9GD);
        ArrayList arrayList2 = new ArrayList(collectionEImdmIyv);
        arrayList2.retainAll(this.fdmP9GD);
        ArrayList arrayList3 = new ArrayList(this.fdmP9GD);
        arrayList3.removeAll(collectionEImdmIyv);
        Map mapF4bPf = f4bPf(arrayList, this.ca3iT.zPJpxWz(), this.gmzPK, this.i2VlO, this.zigsCJW);
        boolean zJNLC3lHE = jNLC3lHE(arrayList, arrayList2);
        try {
            Bv3FS bv3FSEszJ2B0a2 = this.nhkrxQ.eszJ2B0a(d3penA(), this.njNibPNp.osx7Pl0E(), arrayList, arrayList2, this.ca3iT, this.i2VlO, this.zigsCJW, zJNLC3lHE, z12);
            try {
                if (this.vo5p9AUA != null) {
                    VVpVRy vVpVRy = this.nhkrxQ;
                    int iD3penA = d3penA();
                    androidx.camera.core.impl.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                    Objects.requireNonNull(n1vNRFSd);
                    z12 = z11;
                    bv3FSEszJ2B0a = vVpVRy.eszJ2B0a(iD3penA, n1vNRFSd.osx7Pl0E(), arrayList, arrayList2, this.ca3iT, this.i2VlO, this.zigsCJW, zJNLC3lHE, z12);
                } else {
                    bv3FSEszJ2B0a = null;
                }
                return new o6e1e5.AAnYcst(collection, collectionEImdmIyv, arrayList, arrayList2, arrayList3, w7Cnq5Fk0tr, sk4GIhMK94T, mapF4bPf, bv3FSEszJ2B0a2, bv3FSEszJ2B0a);
            } catch (IllegalArgumentException e10) {
                e = e10;
                z12 = z11;
                if (z10 || !oqgjooY()) {
                    throw e;
                }
                return c1pvtY(collection, true, z12);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
    }

    public nuw20tz.O5Z56VT6 ceTXybVl() {
        return this.zYD7SXW6;
    }

    public void cn2fu(int i10) {
        synchronized (this.bBHqyf) {
            this.i2VlO = i10;
        }
    }

    public final boolean e13FQ6(Collection collection) {
        if (aNB31q() && hOK23P5(collection)) {
            return true;
        }
        return this.kEFka3.eszJ2B0a(this.njNibPNp.osx7Pl0E().ivfTYNl(), collection);
    }

    @Override // nuw20tz.Bv3FS
    public nuw20tz.VVpVRy eszJ2B0a() {
        return this.njNibPNp.eszJ2B0a();
    }

    public final n71byuu.W7Cnq5 fk0tr(Collection collection, boolean z10) {
        synchronized (this.bBHqyf) {
            try {
                Set setSgXstV = sgXstV(collection, z10);
                if (setSgXstV.size() >= 2 || (aNB31q() && hOK23P5(setSgXstV))) {
                    n71byuu.W7Cnq5 w7Cnq5 = this.ytgMq;
                    if (w7Cnq5 == null || !w7Cnq5.zgyCN88q().equals(setSgXstV)) {
                        if (!htsFy(setSgXstV)) {
                            return null;
                        }
                        return new n71byuu.W7Cnq5(this.njNibPNp, this.vo5p9AUA, this.lw3QOa, this.qLTwSRg, setSgXstV, this.gmzPK);
                    }
                    this.ytgMq.pv6OM(setSgXstV);
                    n71byuu.W7Cnq5 w7Cnq6 = this.ytgMq;
                    Objects.requireNonNull(w7Cnq6);
                    return w7Cnq6;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final HUwff gA0EO() {
        HUwff hUwffDUI84 = new HUwff.MY3jR().rJCQt16("Preview-Extra").dUI84();
        hUwffDUI84.iQPti(new HUwff.RFQ3AA8() { // from class: o6e1e5.N1vNRFSd
            @Override // nuw20tz.HUwff.RFQ3AA8
            public final void eszJ2B0a(Wl27nX2 wl27nX2) {
                XbU7b.zDWsfFRp(wl27nX2);
            }
        });
        return hUwffDUI84;
    }

    public final void iQPti(Map map, Collection collection) {
        Map map2;
        synchronized (this.bBHqyf) {
            try {
                if (this.pz7TsV == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map mapEszJ2B0a = O5Z56VT6.eszJ2B0a(this.njNibPNp.osx7Pl0E().mTWLV(), this.njNibPNp.osx7Pl0E().eszJ2B0a() == 0, this.pz7TsV.eszJ2B0a(), this.njNibPNp.osx7Pl0E().q1ORKN(this.pz7TsV.eLbhX59K()), this.pz7TsV.zDWsfFRp(), this.pz7TsV.aXYSYCVY(), map2);
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        Sk4GIh sk4GIh = (Sk4GIh) it2.next();
                        sk4GIh.oqgjooY((Rect) wodoxfe.HicDZW.dUI84((Rect) mapEszJ2B0a.get(sk4GIh)));
                    }
                }
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    Sk4GIh sk4GIh2 = (Sk4GIh) it3.next();
                    sk4GIh2.wZvYQ(eTQUrp(this.njNibPNp.osx7Pl0E().mTWLV(), ((GAJbYy) wodoxfe.HicDZW.dUI84((GAJbYy) map2.get(sk4GIh2))).osx7Pl0E()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final B7egvu jdF33N() {
        return new B7egvu.AAnYcst().oyaOvpOs("ImageCapture-Extra").dUI84();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public final Sk4GIh mK94T(Collection collection, n71byuu.W7Cnq5 w7Cnq5) {
        Sk4GIh sk4GIhJdF33N;
        synchronized (this.bBHqyf) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (w7Cnq5 != null) {
                    arrayList.add(w7Cnq5);
                    arrayList.removeAll(w7Cnq5.zgyCN88q());
                }
                if (!yiLiUsMh()) {
                    sk4GIhJdF33N = null;
                } else if (bzHsCEa(arrayList)) {
                    sk4GIhJdF33N = akPTh9t(this.sRtu3PUY) ? this.sRtu3PUY : gA0EO();
                } else if (gOqrBax(arrayList)) {
                    sk4GIhJdF33N = kOOHmYh(this.sRtu3PUY) ? this.sRtu3PUY : jdF33N();
                } else {
                    sk4GIhJdF33N = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sk4GIhJdF33N;
    }

    public void mTWLV(Collection collection, knkelhif.AAnYcst aAnYcst) {
        BcXKTU.eszJ2B0a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + aAnYcst);
        synchronized (this.bBHqyf) {
            try {
                rtsRj();
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.xINpNt2d);
                linkedHashSet.addAll(collection);
                Map mapOyaOvpOs = oyaOvpOs(linkedHashSet, aAnYcst);
                try {
                    rJCQt16(c1pvtY(linkedHashSet, this.vo5p9AUA != null, false));
                } catch (IllegalArgumentException e10) {
                    baBvqf(mapOyaOvpOs);
                    throw new MY3jR(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int myMyVU(boolean z10) {
        int i10;
        synchronized (this.bBHqyf) {
            try {
                Iterator it2 = this.dNE3s.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    throw null;
                }
                i10 = z10 ? 3 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public final void nyeBEo(Collection collection) {
        if (aNB31q()) {
            if (sVizei(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (m7KrVcu(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Raw image capture.");
            }
        }
        synchronized (this.bBHqyf) {
            try {
                if (!this.dNE3s.isEmpty() && (rrOpSI(collection) || m7KrVcu(collection))) {
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void oFBLnx7(List list) {
        synchronized (this.bBHqyf) {
            this.dNE3s = list;
        }
    }

    public final boolean oqgjooY() {
        return (aNB31q() || this.vo5p9AUA != null || this.i2VlO == 1) ? false : true;
    }

    public void pXVfQS(Collection collection) {
        synchronized (this.bBHqyf) {
            wtGiK9b(collection);
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.xINpNt2d);
            linkedHashSet.removeAll(collection);
            rJCQt16(c1pvtY(linkedHashSet, this.vo5p9AUA != null, false));
        }
    }

    public void qCP0O(OTtpwH oTtpwH) {
        synchronized (this.bBHqyf) {
            this.pz7TsV = oTtpwH;
        }
    }

    public final void rJCQt16(o6e1e5.AAnYcst aAnYcst) {
        iQPti(aAnYcst.dUI84().aXYSYCVY(), aAnYcst.aXYSYCVY());
        yRhi0ouT(this.dNE3s, aAnYcst.aXYSYCVY(), aAnYcst.eszJ2B0a());
        Iterator it2 = aAnYcst.zDWsfFRp().iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).htsFy(this.njNibPNp);
        }
        this.njNibPNp.yxejkub(aAnYcst.zDWsfFRp());
        if (this.vo5p9AUA != null) {
            for (Sk4GIh sk4GIh : aAnYcst.zDWsfFRp()) {
                androidx.camera.core.impl.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                Objects.requireNonNull(n1vNRFSd);
                sk4GIh.htsFy(n1vNRFSd);
            }
            androidx.camera.core.impl.N1vNRFSd n1vNRFSd2 = this.vo5p9AUA;
            Objects.requireNonNull(n1vNRFSd2);
            n1vNRFSd2.yxejkub(aAnYcst.zDWsfFRp());
        }
        if (aAnYcst.zDWsfFRp().isEmpty()) {
            for (Sk4GIh sk4GIh2 : aAnYcst.ivfTYNl()) {
                Map mapAXYSYCVY = aAnYcst.dUI84().aXYSYCVY();
                if (mapAXYSYCVY.containsKey(sk4GIh2)) {
                    GAJbYy gAJbYy = (GAJbYy) mapAXYSYCVY.get(sk4GIh2);
                    Objects.requireNonNull(gAJbYy);
                    D4KLUvX d4KLUvXZDWsfFRp = gAJbYy.zDWsfFRp();
                    if (d4KLUvXZDWsfFRp != null && fIz14cTt(gAJbYy, sk4GIh2.mK94T())) {
                        sk4GIh2.baBvqf(d4KLUvXZDWsfFRp);
                        if (this.xnFvJEz) {
                            this.njNibPNp.rJCQt16(sk4GIh2);
                            androidx.camera.core.impl.N1vNRFSd n1vNRFSd3 = this.vo5p9AUA;
                            if (n1vNRFSd3 != null) {
                                Objects.requireNonNull(n1vNRFSd3);
                                n1vNRFSd3.rJCQt16(sk4GIh2);
                            }
                        }
                    }
                }
            }
        }
        for (Sk4GIh sk4GIh3 : aAnYcst.eLbhX59K()) {
            AAnYcst aAnYcst2 = (AAnYcst) aAnYcst.zPJpxWz().get(sk4GIh3);
            Objects.requireNonNull(aAnYcst2);
            androidx.camera.core.impl.N1vNRFSd n1vNRFSd4 = this.vo5p9AUA;
            if (n1vNRFSd4 != null) {
                androidx.camera.core.impl.N1vNRFSd n1vNRFSd5 = this.njNibPNp;
                Objects.requireNonNull(n1vNRFSd4);
                sk4GIh3.zDWsfFRp(n1vNRFSd5, n1vNRFSd4, aAnYcst2.eszJ2B0a, aAnYcst2.aXYSYCVY);
                sk4GIh3.pXVfQS((GAJbYy) wodoxfe.HicDZW.dUI84((GAJbYy) aAnYcst.dUI84().aXYSYCVY().get(sk4GIh3)), (GAJbYy) ((Bv3FS) wodoxfe.HicDZW.dUI84(aAnYcst.oZ7qYn())).aXYSYCVY().get(sk4GIh3));
            } else {
                sk4GIh3.zDWsfFRp(this.njNibPNp, null, aAnYcst2.eszJ2B0a, aAnYcst2.aXYSYCVY);
                sk4GIh3.pXVfQS((GAJbYy) wodoxfe.HicDZW.dUI84((GAJbYy) aAnYcst.dUI84().aXYSYCVY().get(sk4GIh3)), null);
            }
        }
        if (this.xnFvJEz) {
            this.njNibPNp.uYRSwDm(aAnYcst.eLbhX59K());
            androidx.camera.core.impl.N1vNRFSd n1vNRFSd6 = this.vo5p9AUA;
            if (n1vNRFSd6 != null) {
                Objects.requireNonNull(n1vNRFSd6);
                n1vNRFSd6.uYRSwDm(aAnYcst.eLbhX59K());
            }
        }
        Iterator it3 = aAnYcst.eLbhX59K().iterator();
        while (it3.hasNext()) {
            ((Sk4GIh) it3.next()).sgXstV();
        }
        this.xINpNt2d.clear();
        this.xINpNt2d.addAll(aAnYcst.eszJ2B0a());
        this.fdmP9GD.clear();
        this.fdmP9GD.addAll(aAnYcst.aXYSYCVY());
        this.sRtu3PUY = aAnYcst.osx7Pl0E();
        this.ytgMq = aAnYcst.rjljd6i();
    }

    public final void rtsRj() {
        this.njNibPNp.oZ7qYn(this.ca3iT);
        androidx.camera.core.impl.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != null) {
            n1vNRFSd.oZ7qYn(this.ca3iT);
        }
    }

    public final void sMxPLer() {
        synchronized (this.bBHqyf) {
            androidx.camera.core.impl.AfGFIA afGFIAQLLw0g = this.njNibPNp.qLLw0g();
            this.cOkM2 = afGFIAQLLw0g.qLLw0g();
            afGFIAQLLw0g.yxejkub();
        }
    }

    public final Set sgXstV(Collection collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iMyMyVU = myMyVU(z10);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            wodoxfe.HicDZW.aXYSYCVY(!n71byuu.W7Cnq5.pIeOLUO0(sk4GIh), "Only support one level of sharing for now.");
            if (sk4GIh.fk0tr(iMyMyVU)) {
                hashSet.add(sk4GIh);
            }
        }
        return hashSet;
    }

    public void supclA(Range range) {
        synchronized (this.bBHqyf) {
            this.zigsCJW = range;
        }
    }

    public void uTIfLNK0(boolean z10) {
        this.njNibPNp.uTIfLNK0(z10);
    }

    public List ydGaB1bU() {
        ArrayList arrayList;
        synchronized (this.bBHqyf) {
            arrayList = new ArrayList(this.xINpNt2d);
        }
        return arrayList;
    }

    public final boolean yiLiUsMh() {
        boolean z10;
        synchronized (this.bBHqyf) {
            z10 = true;
            if (this.ca3iT.ydGaB1bU() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    public void z3luKc() {
        synchronized (this.bBHqyf) {
            try {
                if (this.xnFvJEz) {
                    this.njNibPNp.yxejkub(new ArrayList(this.fdmP9GD));
                    androidx.camera.core.impl.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                    if (n1vNRFSd != null) {
                        n1vNRFSd.yxejkub(new ArrayList(this.fdmP9GD));
                    }
                    sMxPLer();
                    this.xnFvJEz = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zlPyDfl() {
        synchronized (this.bBHqyf) {
            try {
                if (this.cOkM2 != null) {
                    this.njNibPNp.qLLw0g().oZ7qYn(this.cOkM2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
