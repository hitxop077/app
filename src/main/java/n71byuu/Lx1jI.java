package n71byuu;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.IDClkQ0;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.NUIvmoc;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.PGzD6265;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.QChIE25g;
import irvr1b.LksRT6;
import irvr1b.RkdvoZ;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nhyo99.UjGBKKw;
import nuw20tz.AfGFIA;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;
import nuw20tz.HUwff;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI implements Sk4GIh.RFQ3AA8 {
    public RFQ3AA8 ca3iT;
    public final Set dNE3s;
    public final QChIE25g fdmP9GD;
    public final Map i2VlO;
    public final Set njNibPNp;
    public final QChIE25g vskcqLTQ;
    public final CkUmZ9 xINpNt2d;
    public final RFQ3AA8 zigsCJW;
    public final Map vo5p9AUA = new HashMap();
    public final Map gmzPK = new HashMap();
    public final Map zYD7SXW6 = new HashMap();
    public final NUIvmoc pz7TsV = n84TFkA9();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends NUIvmoc {
        public final WeakReference eszJ2B0a;

        public MY3jR(Lx1jI lx1jI) {
            this.eszJ2B0a = new WeakReference(lx1jI);
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, PGzD6265 pGzD6265) {
            Lx1jI lx1jI = (Lx1jI) this.eszJ2B0a.get();
            if (lx1jI != null) {
                Iterator it2 = lx1jI.njNibPNp.iterator();
                while (it2.hasNext()) {
                    Lx1jI.fIz14cTt(pGzD6265, ((Sk4GIh) it2.next()).mK94T(), i10);
                }
            }
        }
    }

    public Lx1jI(QChIE25g qChIE25g, QChIE25g qChIE25g2, Set set, CkUmZ9 ckUmZ9, W7Cnq5.MY3jR mY3jR) {
        this.fdmP9GD = qChIE25g;
        this.vskcqLTQ = qChIE25g2;
        this.xINpNt2d = ckUmZ9;
        this.njNibPNp = set;
        Map mapM7KrVcu = m7KrVcu(qChIE25g, set, ckUmZ9);
        this.i2VlO = mapM7KrVcu;
        HashSet hashSet = new HashSet(mapM7KrVcu.values());
        this.dNE3s = hashSet;
        this.zigsCJW = new RFQ3AA8(qChIE25g, hashSet);
        if (qChIE25g2 != null) {
            this.ca3iT = new RFQ3AA8(qChIE25g2, hashSet);
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            this.zYD7SXW6.put(sk4GIh, Boolean.FALSE);
            this.gmzPK.put(sk4GIh, new JQAVH(qChIE25g, this, mY3jR));
        }
    }

    public static Range aNB31q(Set set) {
        Range rangeIntersect = GAJbYy.eszJ2B0a;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Range rangeFIz14cTt = ((Ncz6mJ) it2.next()).fIz14cTt(rangeIntersect);
            Objects.requireNonNull(rangeFIz14cTt);
            if (GAJbYy.eszJ2B0a.equals(rangeIntersect)) {
                rangeIntersect = rangeFIz14cTt;
            } else {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeFIz14cTt);
                } catch (IllegalArgumentException unused) {
                    BcXKTU.eszJ2B0a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeIntersect + " <<>> " + rangeFIz14cTt);
                    return rangeIntersect.extend(rangeFIz14cTt);
                }
            }
        }
        return rangeIntersect;
    }

    public static void bsO5Vo(UjGBKKw ujGBKKw, androidx.camera.core.impl.BcXKTU bcXKTU, EzDLb ezDLb) {
        ujGBKKw.bsO5Vo();
        try {
            ujGBKKw.eImdmIyv(bcXKTU);
        } catch (androidx.camera.core.impl.BcXKTU.MY3jR unused) {
            if (ezDLb.zDWsfFRp() != null) {
                ezDLb.zDWsfFRp().eszJ2B0a(ezDLb, EzDLb.W7Cnq5.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static GAJbYy eImdmIyv(Sk4GIh sk4GIh, GAJbYy gAJbYy, Map map) {
        GAJbYy.MY3jR mY3jRRjljd6i = gAJbYy.rjljd6i();
        Size size = (Size) map.get(sk4GIh);
        if (size != null) {
            mY3jRRjljd6i.ivfTYNl(size);
        }
        return mY3jRRjljd6i.eszJ2B0a();
    }

    public static int eTQUrp(Sk4GIh sk4GIh) {
        if (sk4GIh instanceof HUwff) {
            return 1;
        }
        return sk4GIh instanceof B7egvu ? 4 : 2;
    }

    public static void fIz14cTt(PGzD6265 pGzD6265, EzDLb ezDLb, int i10) {
        Iterator it2 = ezDLb.zPJpxWz().iterator();
        while (it2.hasNext()) {
            ((NUIvmoc) it2.next()).aXYSYCVY(i10, new Bv3FS(ezDLb.qLLw0g().zPJpxWz(), pGzD6265));
        }
    }

    public static int gA0EO(Set set) {
        Iterator it2 = set.iterator();
        int iMax = 0;
        while (it2.hasNext()) {
            iMax = Math.max(iMax, ((Ncz6mJ) it2.next()).oyaOvpOs(0));
        }
        return iMax;
    }

    public static Map m7KrVcu(QChIE25g qChIE25g, Set set, CkUmZ9 ckUmZ9) {
        HashMap map = new HashMap();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            map.put(sk4GIh, sk4GIh.ceTXybVl(qChIE25g.osx7Pl0E(), null, sk4GIh.uTIfLNK0(true, ckUmZ9)));
        }
        return map;
    }

    public static androidx.camera.core.impl.BcXKTU mK94T(Sk4GIh sk4GIh) {
        List listYxejkub = sk4GIh instanceof B7egvu ? sk4GIh.mK94T().yxejkub() : sk4GIh.mK94T().qLLw0g().rjljd6i();
        wodoxfe.HicDZW.rjljd6i(listYxejkub.size() <= 1);
        if (listYxejkub.size() == 1) {
            return (androidx.camera.core.impl.BcXKTU) listYxejkub.get(0);
        }
        return null;
    }

    public static int sMxPLer(Sk4GIh sk4GIh) {
        return sk4GIh instanceof B7egvu ? 256 : 34;
    }

    public final int c1pvtY(Sk4GIh sk4GIh, QChIE25g qChIE25g) {
        return qChIE25g.aXYSYCVY().q1ORKN(((PI2oT3rO) sk4GIh.q1ORKN()).bsO5Vo(0));
    }

    public final boolean ceTXybVl(Sk4GIh sk4GIh) {
        Boolean bool = (Boolean) this.zYD7SXW6.get(sk4GIh);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public void d3penA(MkXy0K3 mkXy0K3) {
        mkXy0K3.f4bPf(PI2oT3rO.bsO5Vo, this.zigsCJW.yxejkub(mkXy0K3));
        mkXy0K3.f4bPf(Ncz6mJ.eTQUrp, Integer.valueOf(gA0EO(this.dNE3s)));
        AfGFIA afGFIAZDWsfFRp = n71byuu.MY3jR.zDWsfFRp(this.dNE3s);
        if (afGFIAZDWsfFRp == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        mkXy0K3.f4bPf(IDClkQ0.q1ORKN, afGFIAZDWsfFRp);
        mkXy0K3.f4bPf(Ncz6mJ.wtGiK9b, aNB31q(this.dNE3s));
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            Ncz6mJ ncz6mJ = (Ncz6mJ) this.i2VlO.get((Sk4GIh) it2.next());
            Objects.requireNonNull(ncz6mJ);
            Ncz6mJ ncz6mJ2 = ncz6mJ;
            if (ncz6mJ2.rtsRj() != 0) {
                mkXy0K3.f4bPf(Ncz6mJ.ceTXybVl, Integer.valueOf(ncz6mJ2.rtsRj()));
            }
            if (ncz6mJ2.n84TFkA9() != 0) {
                mkXy0K3.f4bPf(Ncz6mJ.egsKh, Integer.valueOf(ncz6mJ2.n84TFkA9()));
            }
        }
    }

    public final UjGBKKw egsKh(Sk4GIh sk4GIh) {
        UjGBKKw ujGBKKw = (UjGBKKw) this.vo5p9AUA.get(sk4GIh);
        Objects.requireNonNull(ujGBKKw);
        return ujGBKKw;
    }

    public void f4bPf() {
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).fIz14cTt();
        }
    }

    public NUIvmoc fk0tr() {
        return this.pz7TsV;
    }

    public final void hOK23P5(Sk4GIh sk4GIh) {
        int iC1pvtY = c1pvtY(sk4GIh, this.fdmP9GD);
        JQAVH jqavh = (JQAVH) this.gmzPK.get(sk4GIh);
        Objects.requireNonNull(jqavh);
        jqavh.rtsRj(iC1pvtY);
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void ivfTYNl(Sk4GIh sk4GIh) {
        LksRT6.aXYSYCVY();
        if (ceTXybVl(sk4GIh)) {
            return;
        }
        this.zYD7SXW6.put(sk4GIh, Boolean.TRUE);
        androidx.camera.core.impl.BcXKTU bcXKTUMK94T = mK94T(sk4GIh);
        if (bcXKTUMK94T != null) {
            bsO5Vo(egsKh(sk4GIh), bcXKTUMK94T, sk4GIh.mK94T());
        }
    }

    public Map jdF33N(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (Sk4GIh sk4GIh : this.njNibPNp) {
            UjGBKKw ujGBKKw3 = ujGBKKw;
            int i11 = i10;
            boolean z11 = z10;
            seuo101j.XbU7b xbU7bOyaOvpOs = oyaOvpOs(sk4GIh, this.zigsCJW, this.fdmP9GD, ujGBKKw3, i11, z11, false);
            RFQ3AA8 rfq3aa8 = this.ca3iT;
            Objects.requireNonNull(rfq3aa8);
            QChIE25g qChIE25g = this.vskcqLTQ;
            Objects.requireNonNull(qChIE25g);
            UjGBKKw ujGBKKw4 = ujGBKKw2;
            seuo101j.XbU7b xbU7bOyaOvpOs2 = oyaOvpOs(sk4GIh, rfq3aa8, qChIE25g, ujGBKKw4, i11, z11, false);
            hOK23P5(sk4GIh);
            map.put(sk4GIh, tgsjv.LNd998w.eLbhX59K(xbU7bOyaOvpOs, xbU7bOyaOvpOs2));
            ujGBKKw = ujGBKKw3;
            ujGBKKw2 = ujGBKKw4;
            i10 = i11;
            z10 = z11;
        }
        return map;
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void mTWLV(Sk4GIh sk4GIh) {
        LksRT6.aXYSYCVY();
        if (ceTXybVl(sk4GIh)) {
            this.zYD7SXW6.put(sk4GIh, Boolean.FALSE);
            egsKh(sk4GIh).uTIfLNK0();
        }
    }

    public void myMyVU() {
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).m7KrVcu();
        }
    }

    public NUIvmoc n84TFkA9() {
        return new MY3jR(this);
    }

    public Set nyeBEo() {
        return this.njNibPNp;
    }

    public final seuo101j.XbU7b oyaOvpOs(Sk4GIh sk4GIh, RFQ3AA8 rfq3aa8, QChIE25g qChIE25g, UjGBKKw ujGBKKw, int i10, boolean z10, boolean z11) {
        int iQ1ORKN = qChIE25g.aXYSYCVY().q1ORKN(i10);
        boolean zQ1ORKN = RkdvoZ.q1ORKN(ujGBKKw.jAM6dcNA());
        Ncz6mJ ncz6mJ = (Ncz6mJ) this.i2VlO.get(sk4GIh);
        Objects.requireNonNull(ncz6mJ);
        AAnYcst aAnYcstJAM6dcNA = rfq3aa8.jAM6dcNA(ncz6mJ, ujGBKKw.uYRSwDm(), RkdvoZ.dUI84(ujGBKKw.jAM6dcNA()), z10);
        Rect rectAXYSYCVY = aAnYcstJAM6dcNA.aXYSYCVY();
        Size sizeEszJ2B0a = aAnYcstJAM6dcNA.eszJ2B0a();
        int iBsO5Vo = RkdvoZ.bsO5Vo((ujGBKKw.rJCQt16() + c1pvtY(sk4GIh, qChIE25g)) - iQ1ORKN);
        return seuo101j.XbU7b.oZ7qYn(eTQUrp(sk4GIh), sMxPLer(sk4GIh), rectAXYSYCVY, RkdvoZ.mTWLV(sizeEszJ2B0a, iBsO5Vo), iBsO5Vo, z11 ? false : sk4GIh.egsKh(qChIE25g) ^ zQ1ORKN);
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void rJCQt16(Sk4GIh sk4GIh) {
        LksRT6.aXYSYCVY();
        if (ceTXybVl(sk4GIh)) {
            UjGBKKw ujGBKKwEgsKh = egsKh(sk4GIh);
            androidx.camera.core.impl.BcXKTU bcXKTUMK94T = mK94T(sk4GIh);
            if (bcXKTUMK94T != null) {
                bsO5Vo(ujGBKKwEgsKh, bcXKTUMK94T, sk4GIh.mK94T());
            } else {
                ujGBKKwEgsKh.uTIfLNK0();
            }
        }
    }

    public void rrOpSI() {
        for (Sk4GIh sk4GIh : this.njNibPNp) {
            JQAVH jqavh = (JQAVH) this.gmzPK.get(sk4GIh);
            Objects.requireNonNull(jqavh);
            sk4GIh.htsFy(jqavh);
        }
    }

    public void rtsRj() {
        for (Sk4GIh sk4GIh : this.njNibPNp) {
            JQAVH jqavh = (JQAVH) this.gmzPK.get(sk4GIh);
            Objects.requireNonNull(jqavh);
            sk4GIh.zDWsfFRp(jqavh, null, null, sk4GIh.uTIfLNK0(true, this.xINpNt2d));
        }
    }

    public void sVizei(Map map, Map map2) {
        this.vo5p9AUA.clear();
        this.vo5p9AUA.putAll(map);
        for (Map.Entry entry : this.vo5p9AUA.entrySet()) {
            Sk4GIh sk4GIh = (Sk4GIh) entry.getKey();
            UjGBKKw ujGBKKw = (UjGBKKw) entry.getValue();
            sk4GIh.oqgjooY(ujGBKKw.uYRSwDm());
            sk4GIh.wZvYQ(ujGBKKw.jAM6dcNA());
            sk4GIh.pXVfQS(eImdmIyv(sk4GIh, ujGBKKw.rtsRj(), map2), null);
            sk4GIh.sgXstV();
        }
    }

    public void sgXstV() {
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((Sk4GIh) it2.next()).rrOpSI();
        }
    }

    public Map wtGiK9b(UjGBKKw ujGBKKw, int i10, boolean z10, boolean z11) {
        HashMap map = new HashMap();
        for (Sk4GIh sk4GIh : this.njNibPNp) {
            UjGBKKw ujGBKKw2 = ujGBKKw;
            seuo101j.XbU7b xbU7bOyaOvpOs = oyaOvpOs(sk4GIh, this.zigsCJW, this.fdmP9GD, ujGBKKw2, i10, z10, z11);
            hOK23P5(sk4GIh);
            map.put(sk4GIh, xbU7bOyaOvpOs);
            ujGBKKw = ujGBKKw2;
        }
        return map;
    }

    public void ydGaB1bU() {
        LksRT6.aXYSYCVY();
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            zDWsfFRp((Sk4GIh) it2.next());
        }
    }

    public Map z3luKc(UjGBKKw ujGBKKw, boolean z10) {
        HashMap map = new HashMap();
        for (Sk4GIh sk4GIh : this.njNibPNp) {
            RFQ3AA8 rfq3aa8 = this.zigsCJW;
            Ncz6mJ ncz6mJ = (Ncz6mJ) this.i2VlO.get(sk4GIh);
            Objects.requireNonNull(ncz6mJ);
            AAnYcst aAnYcstJAM6dcNA = rfq3aa8.jAM6dcNA(ncz6mJ, ujGBKKw.uYRSwDm(), RkdvoZ.dUI84(ujGBKKw.jAM6dcNA()), z10);
            map.put(sk4GIh, aAnYcstJAM6dcNA.eLbhX59K());
            BcXKTU.eszJ2B0a("VirtualCameraAdapter", "Selected child size: " + aAnYcstJAM6dcNA.eLbhX59K() + ", useCase: " + sk4GIh);
        }
        return map;
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void zDWsfFRp(Sk4GIh sk4GIh) {
        androidx.camera.core.impl.BcXKTU bcXKTUMK94T;
        LksRT6.aXYSYCVY();
        UjGBKKw ujGBKKwEgsKh = egsKh(sk4GIh);
        if (ceTXybVl(sk4GIh) && (bcXKTUMK94T = mK94T(sk4GIh)) != null) {
            bsO5Vo(ujGBKKwEgsKh, bcXKTUMK94T, sk4GIh.mK94T());
        }
    }
}
