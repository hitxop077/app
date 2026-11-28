package n71byuu;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.IDClkQ0;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.OTtpwH;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.PxxW8Q1;
import androidx.camera.core.impl.QChIE25g;
import irvr1b.LksRT6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nhyo99.AXWzg4r;
import nhyo99.FsJiNjAN;
import nhyo99.UjGBKKw;
import nuw20tz.BcXKTU;
import nuw20tz.Qq2TyU2J;
import nuw20tz.Sk4GIh;
import tgsjv.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 extends Sk4GIh {
    public FsJiNjAN bsO5Vo;
    public NUIvmoc c1pvtY;
    public FsJiNjAN eImdmIyv;
    public UjGBKKw eTQUrp;
    public EzDLb.RFQ3AA8 egsKh;
    public EzDLb.AAnYcst fk0tr;
    public UjGBKKw gA0EO;
    public final HicDZW jAM6dcNA;
    public UjGBKKw jdF33N;
    public UjGBKKw mK94T;
    public final Qq2TyU2J n84TFkA9;
    public UjGBKKw nyeBEo;
    public final Qq2TyU2J oyaOvpOs;
    public final Lx1jI rtsRj;
    public FsJiNjAN sMxPLer;
    public UjGBKKw wtGiK9b;
    public EzDLb.AAnYcst z3luKc;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        kh5243.N1vNRFSd eszJ2B0a(int i10, int i11);
    }

    public W7Cnq5(QChIE25g qChIE25g, QChIE25g qChIE25g2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2, Set set, CkUmZ9 ckUmZ9) {
        super(asrpyB(set));
        this.jAM6dcNA = asrpyB(set);
        this.oyaOvpOs = qq2TyU2J;
        this.n84TFkA9 = qq2TyU2J2;
        this.rtsRj = new Lx1jI(qChIE25g, qChIE25g2, set, ckUmZ9, new MY3jR() { // from class: n71byuu.XbU7b
            @Override // n71byuu.W7Cnq5.MY3jR
            public final kh5243.N1vNRFSd eszJ2B0a(int i10, int i11) {
                return W7Cnq5.oFBLnx7(this.eszJ2B0a, i10, i11);
            }
        });
        pv6OM(set);
    }

    public static HicDZW asrpyB(Set set) {
        MkXy0K3 mkXy0K3AXYSYCVY = new GU39Hcg().aXYSYCVY();
        mkXy0K3AXYSYCVY.f4bPf(IDClkQ0.zPJpxWz, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Sk4GIh sk4GIh = (Sk4GIh) it2.next();
            if (sk4GIh.q1ORKN().ivfTYNl(Ncz6mJ.z3luKc)) {
                arrayList.add(sk4GIh.q1ORKN().jNLC3lHE());
            }
        }
        mkXy0K3AXYSYCVY.f4bPf(HicDZW.sVizei, arrayList);
        mkXy0K3AXYSYCVY.f4bPf(PI2oT3rO.mTWLV, 2);
        mkXy0K3AXYSYCVY.f4bPf(Ncz6mJ.f4bPf, PxxW8Q1.PREVIEW_VIDEO_STILL);
        return new HicDZW(OTtpwH.baBvqf(mkXy0K3AXYSYCVY));
    }

    private Rect ax4dV(Size size) {
        return gA0EO() != null ? gA0EO() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    public static /* synthetic */ kh5243.N1vNRFSd oFBLnx7(W7Cnq5 w7Cnq5, int i10, int i11) {
        FsJiNjAN fsJiNjAN = w7Cnq5.sMxPLer;
        return fsJiNjAN != null ? fsJiNjAN.ivfTYNl().eszJ2B0a(i10, i11) : z4yzqcs.SFMiYa.uYRSwDm(new Exception("Failed to take picture: pipeline is not ready."));
    }

    public static int pGHyP(Sk4GIh sk4GIh) {
        return sk4GIh.q1ORKN().eTQUrp().mTWLV();
    }

    public static boolean pIeOLUO0(Sk4GIh sk4GIh) {
        return sk4GIh instanceof W7Cnq5;
    }

    public static List rCZ0V(Sk4GIh sk4GIh) {
        ArrayList arrayList = new ArrayList();
        if (!pIeOLUO0(sk4GIh)) {
            arrayList.add(sk4GIh.q1ORKN().jNLC3lHE());
            return arrayList;
        }
        Iterator it2 = ((W7Cnq5) sk4GIh).zgyCN88q().iterator();
        while (it2.hasNext()) {
            arrayList.add(((Sk4GIh) it2.next()).q1ORKN().jNLC3lHE());
        }
        return arrayList;
    }

    private void supclA() {
        EzDLb.RFQ3AA8 rfq3aa8 = this.egsKh;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.egsKh = null;
        }
        UjGBKKw ujGBKKw = this.mK94T;
        if (ujGBKKw != null) {
            ujGBKKw.rjljd6i();
            this.mK94T = null;
        }
        UjGBKKw ujGBKKw2 = this.eTQUrp;
        if (ujGBKKw2 != null) {
            ujGBKKw2.rjljd6i();
            this.eTQUrp = null;
        }
        UjGBKKw ujGBKKw3 = this.nyeBEo;
        if (ujGBKKw3 != null) {
            ujGBKKw3.rjljd6i();
            this.nyeBEo = null;
        }
        UjGBKKw ujGBKKw4 = this.wtGiK9b;
        if (ujGBKKw4 != null) {
            ujGBKKw4.rjljd6i();
            this.wtGiK9b = null;
        }
        UjGBKKw ujGBKKw5 = this.jdF33N;
        if (ujGBKKw5 != null) {
            ujGBKKw5.rjljd6i();
            this.jdF33N = null;
        }
        UjGBKKw ujGBKKw6 = this.gA0EO;
        if (ujGBKKw6 != null) {
            ujGBKKw6.rjljd6i();
            this.gA0EO = null;
        }
        FsJiNjAN fsJiNjAN = this.sMxPLer;
        if (fsJiNjAN != null) {
            fsJiNjAN.osx7Pl0E();
            this.sMxPLer = null;
        }
        NUIvmoc nUIvmoc = this.c1pvtY;
        if (nUIvmoc != null) {
            nUIvmoc.zDWsfFRp();
            this.c1pvtY = null;
        }
        FsJiNjAN fsJiNjAN2 = this.bsO5Vo;
        if (fsJiNjAN2 != null) {
            fsJiNjAN2.osx7Pl0E();
            this.bsO5Vo = null;
        }
        FsJiNjAN fsJiNjAN3 = this.eImdmIyv;
        if (fsJiNjAN3 != null) {
            fsJiNjAN3.osx7Pl0E();
            this.eImdmIyv = null;
        }
    }

    public static /* synthetic */ void zlPyDfl(W7Cnq5 w7Cnq5, String str, String str2, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, GAJbYy gAJbYy2, EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq6) {
        if (w7Cnq5.rjljd6i() == null) {
            return;
        }
        w7Cnq5.supclA();
        w7Cnq5.dhljW(w7Cnq5.e13FQ6(str, str2, ncz6mJ, gAJbYy, gAJbYy2));
        w7Cnq5.myMyVU();
        w7Cnq5.rtsRj.ydGaB1bU();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aB0u11(UjGBKKw ujGBKKw, FsJiNjAN fsJiNjAN, boolean z10) {
        boolean z11 = gA0EO() != null;
        Map mapWtGiK9b = this.rtsRj.wtGiK9b(ujGBKKw, wtGiK9b(), z11, z10);
        FsJiNjAN.RFQ3AA8 rfq3aa8ZPJpxWz = fsJiNjAN.zPJpxWz(FsJiNjAN.AAnYcst.eLbhX59K(ujGBKKw, new ArrayList(mapWtGiK9b.values())));
        HashMap map = new HashMap();
        for (Map.Entry entry : mapWtGiK9b.entrySet()) {
            map.put((Sk4GIh) entry.getKey(), (UjGBKKw) rfq3aa8ZPJpxWz.get(entry.getValue()));
        }
        this.rtsRj.sVizei(map, this.rtsRj.z3luKc(ujGBKKw, z11));
    }

    @Override // nuw20tz.Sk4GIh
    public void aNB31q() {
        super.aNB31q();
        this.rtsRj.rtsRj();
    }

    public final UjGBKKw ajI4U(String str, String str2, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        Matrix matrixEImdmIyv = eImdmIyv();
        QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        boolean zJAM6dcNA = qChIE25gRjljd6i.jAM6dcNA();
        Rect rectAx4dV = ax4dV(gAJbYy.osx7Pl0E());
        Objects.requireNonNull(rectAx4dV);
        QChIE25g qChIE25gRjljd6i2 = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i2);
        int iOyaOvpOs = oyaOvpOs(qChIE25gRjljd6i2);
        QChIE25g qChIE25gRjljd6i3 = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i3);
        UjGBKKw ujGBKKw = new UjGBKKw(3, 34, gAJbYy, matrixEImdmIyv, zJAM6dcNA, rectAx4dV, iOyaOvpOs, -1, egsKh(qChIE25gRjljd6i3));
        this.mK94T = ujGBKKw;
        boolean z10 = str2 != null;
        QChIE25g qChIE25gRjljd6i4 = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i4);
        this.nyeBEo = k1RnCK1W(ujGBKKw, qChIE25gRjljd6i4, z10);
        EzDLb.AAnYcst aAnYcstIQPti = iQPti(this.mK94T, ncz6mJ, gAJbYy);
        this.fk0tr = aAnYcstIQPti;
        gbFHS2(aAnYcstIQPti, str, str2, ncz6mJ, gAJbYy, gAJbYy2);
        return this.nyeBEo;
    }

    public final void cNOKsX(Size size, EzDLb.AAnYcst aAnYcst) {
        Iterator it2 = zgyCN88q().iterator();
        while (it2.hasNext()) {
            EzDLb ezDLbMTWLV = EzDLb.AAnYcst.jAM6dcNA(((Sk4GIh) it2.next()).q1ORKN(), size).mTWLV();
            aAnYcst.eLbhX59K(ezDLbMTWLV.zPJpxWz());
            aAnYcst.eszJ2B0a(ezDLbMTWLV.uYRSwDm());
            aAnYcst.zDWsfFRp(ezDLbMTWLV.q1ORKN());
            aAnYcst.aXYSYCVY(ezDLbMTWLV.eLbhX59K());
            aAnYcst.dUI84(ezDLbMTWLV.dUI84());
        }
    }

    public final NUIvmoc cn2fu(QChIE25g qChIE25g, QChIE25g qChIE25g2, GAJbYy gAJbYy, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
        return new NUIvmoc(qChIE25g, qChIE25g2, tgsjv.U080F.MY3jR.eszJ2B0a(gAJbYy.aXYSYCVY(), qq2TyU2J, qq2TyU2J2));
    }

    public final List e13FQ6(String str, String str2, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        LksRT6.aXYSYCVY();
        if (gAJbYy2 != null) {
            UjGBKKw ujGBKKwAjI4U = ajI4U(str, str2, ncz6mJ, gAJbYy, gAJbYy2);
            UjGBKKw ujGBKKwYRhi0ouT = yRhi0ouT(str, str2, ncz6mJ, gAJbYy, gAJbYy2);
            NUIvmoc nUIvmocCn2fu = cn2fu(rjljd6i(), bsO5Vo(), gAJbYy, this.oyaOvpOs, this.n84TFkA9);
            this.c1pvtY = nUIvmocCn2fu;
            sgCXktTD(ujGBKKwAjI4U, ujGBKKwYRhi0ouT, nUIvmocCn2fu, gAJbYy);
            return vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.fk0tr.mTWLV(), this.z3luKc.mTWLV()});
        }
        UjGBKKw ujGBKKwAjI4U2 = ajI4U(str, str2, ncz6mJ, gAJbYy, null);
        QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        FsJiNjAN fsJiNjANQCP0O = qCP0O(qChIE25gRjljd6i, gAJbYy);
        this.sMxPLer = fsJiNjANQCP0O;
        aB0u11(ujGBKKwAjI4U2, fsJiNjANQCP0O, false);
        return vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.fk0tr.mTWLV()});
    }

    @Override // nuw20tz.Sk4GIh
    public Set eTQUrp(androidx.camera.core.impl.UjGBKKw ujGBKKw) {
        Set setZgyCN88q = zgyCN88q();
        HashSet hashSet = null;
        if (setZgyCN88q.isEmpty()) {
            return null;
        }
        Iterator it2 = setZgyCN88q.iterator();
        while (it2.hasNext()) {
            Set setETQUrp = ((Sk4GIh) it2.next()).eTQUrp(ujGBKKw);
            if (setETQUrp != null) {
                if (hashSet == null) {
                    hashSet = new HashSet(setETQUrp);
                } else {
                    hashSet.retainAll(setETQUrp);
                }
            }
        }
        return hashSet;
    }

    @Override // nuw20tz.Sk4GIh
    public void fIz14cTt() {
        super.fIz14cTt();
        this.rtsRj.f4bPf();
    }

    @Override // nuw20tz.Sk4GIh
    public void gOqrBax() {
        super.gOqrBax();
        supclA();
        this.rtsRj.rrOpSI();
    }

    public final void gbFHS2(EzDLb.AAnYcst aAnYcst, final String str, final String str2, final Ncz6mJ ncz6mJ, final GAJbYy gAJbYy, final GAJbYy gAJbYy2) {
        EzDLb.RFQ3AA8 rfq3aa8 = this.egsKh;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        EzDLb.RFQ3AA8 rfq3aa9 = new EzDLb.RFQ3AA8(new EzDLb.LNd998w() { // from class: n71byuu.N1vNRFSd
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                W7Cnq5.zlPyDfl(this.eszJ2B0a, str, str2, ncz6mJ, gAJbYy, gAJbYy2, ezDLb, w7Cnq5);
            }
        });
        this.egsKh = rfq3aa9;
        aAnYcst.n84TFkA9(rfq3aa9);
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy hOK23P5(D4KLUvX d4KLUvX) {
        this.fk0tr.dUI84(d4KLUvX);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.fk0tr.mTWLV()}));
        return dUI84().rjljd6i().zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    public final EzDLb.AAnYcst iQPti(UjGBKKw ujGBKKw, Ncz6mJ ncz6mJ, GAJbYy gAJbYy) {
        EzDLb.AAnYcst aAnYcstJAM6dcNA = EzDLb.AAnYcst.jAM6dcNA(ncz6mJ, gAJbYy.osx7Pl0E());
        u4hrVG5i(aAnYcstJAM6dcNA);
        cNOKsX(gAJbYy.osx7Pl0E(), aAnYcstJAM6dcNA);
        aAnYcstJAM6dcNA.uYRSwDm(ujGBKKw.yxejkub(), gAJbYy.aXYSYCVY(), null, -1);
        aAnYcstJAM6dcNA.zPJpxWz(this.rtsRj.fk0tr());
        if (gAJbYy.zDWsfFRp() != null) {
            aAnYcstJAM6dcNA.dUI84(gAJbYy.zDWsfFRp());
        }
        aAnYcstJAM6dcNA.eTQUrp(gAJbYy.dUI84());
        aXYSYCVY(aAnYcstJAM6dcNA, gAJbYy);
        return aAnYcstJAM6dcNA;
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ.AAnYcst jdF33N(D4KLUvX d4KLUvX) {
        return new GU39Hcg(B7jyquGm.oFBLnx7(d4KLUvX));
    }

    public final UjGBKKw k1RnCK1W(UjGBKKw ujGBKKw, QChIE25g qChIE25g, boolean z10) {
        uYRSwDm();
        return ujGBKKw;
    }

    @Override // nuw20tz.Sk4GIh
    public void m7KrVcu() {
        super.m7KrVcu();
        this.rtsRj.myMyVU();
    }

    @Override // nuw20tz.Sk4GIh
    public Set nyeBEo() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    public void pv6OM(Set set) {
        kOOHmYh(((Sk4GIh) set.iterator().next()).yxejkub());
    }

    public final FsJiNjAN qCP0O(QChIE25g qChIE25g, GAJbYy gAJbYy) {
        uYRSwDm();
        return new FsJiNjAN(qChIE25g, AXWzg4r.MY3jR.eszJ2B0a(gAJbYy.aXYSYCVY()));
    }

    @Override // nuw20tz.Sk4GIh
    public void rrOpSI() {
        super.rrOpSI();
        this.rtsRj.sgXstV();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        this.rtsRj.d3penA(aAnYcst.aXYSYCVY());
        return aAnYcst.ivfTYNl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sgCXktTD(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, NUIvmoc nUIvmoc, GAJbYy gAJbYy) {
        uYRSwDm();
        boolean z10 = gA0EO() != null;
        Map mapJdF33N = this.rtsRj.jdF33N(ujGBKKw, ujGBKKw2, wtGiK9b(), z10);
        NUIvmoc.RFQ3AA8 rfq3aa8DUI84 = this.c1pvtY.dUI84(NUIvmoc.AAnYcst.zDWsfFRp(ujGBKKw, ujGBKKw2, new ArrayList(mapJdF33N.values())));
        HashMap map = new HashMap();
        for (Map.Entry entry : mapJdF33N.entrySet()) {
            map.put((Sk4GIh) entry.getKey(), (UjGBKKw) rfq3aa8DUI84.get(entry.getValue()));
        }
        this.rtsRj.sVizei(map, this.rtsRj.z3luKc(ujGBKKw, z10));
    }

    public final void u4hrVG5i(EzDLb.AAnYcst aAnYcst) {
        Iterator it2 = zgyCN88q().iterator();
        int iOsx7Pl0E = -1;
        while (it2.hasNext()) {
            iOsx7Pl0E = EzDLb.osx7Pl0E(iOsx7Pl0E, pGHyP((Sk4GIh) it2.next()));
        }
        if (iOsx7Pl0E != -1) {
            aAnYcst.nyeBEo(iOsx7Pl0E);
        }
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9) {
        D4KLUvX d4KLUvXEszJ2B0a = ckUmZ9.eszJ2B0a(this.jAM6dcNA.jNLC3lHE(), 1);
        if (z10) {
            d4KLUvXEszJ2B0a = D4KLUvX.kOOHmYh(d4KLUvXEszJ2B0a, this.jAM6dcNA.getConfig());
        }
        if (d4KLUvXEszJ2B0a == null) {
            return null;
        }
        return jdF33N(d4KLUvXEszJ2B0a).ivfTYNl();
    }

    public final UjGBKKw yRhi0ouT(String str, String str2, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        Matrix matrixEImdmIyv = eImdmIyv();
        QChIE25g qChIE25gBsO5Vo = bsO5Vo();
        Objects.requireNonNull(qChIE25gBsO5Vo);
        boolean zJAM6dcNA = qChIE25gBsO5Vo.jAM6dcNA();
        Rect rectAx4dV = ax4dV(gAJbYy2.osx7Pl0E());
        Objects.requireNonNull(rectAx4dV);
        QChIE25g qChIE25gBsO5Vo2 = bsO5Vo();
        Objects.requireNonNull(qChIE25gBsO5Vo2);
        int iOyaOvpOs = oyaOvpOs(qChIE25gBsO5Vo2);
        QChIE25g qChIE25gBsO5Vo3 = bsO5Vo();
        Objects.requireNonNull(qChIE25gBsO5Vo3);
        UjGBKKw ujGBKKw = new UjGBKKw(3, 34, gAJbYy2, matrixEImdmIyv, zJAM6dcNA, rectAx4dV, iOyaOvpOs, -1, egsKh(qChIE25gBsO5Vo3));
        this.eTQUrp = ujGBKKw;
        QChIE25g qChIE25gBsO5Vo4 = bsO5Vo();
        Objects.requireNonNull(qChIE25gBsO5Vo4);
        this.wtGiK9b = k1RnCK1W(ujGBKKw, qChIE25gBsO5Vo4, true);
        EzDLb.AAnYcst aAnYcstIQPti = iQPti(this.eTQUrp, ncz6mJ, gAJbYy2);
        this.z3luKc = aAnYcstIQPti;
        gbFHS2(aAnYcstIQPti, str, str2, ncz6mJ, gAJbYy, gAJbYy2);
        return this.wtGiK9b;
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        BcXKTU.eszJ2B0a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gAJbYy + ", secondaryStreamSpec " + gAJbYy2);
        dhljW(e13FQ6(qLLw0g(), sMxPLer(), q1ORKN(), gAJbYy, gAJbYy2));
        d3penA();
        return gAJbYy;
    }

    public Set zgyCN88q() {
        return this.rtsRj.nyeBEo();
    }
}
