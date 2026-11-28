package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.FsJiNjAN;
import androidx.compose.ui.graphics.Jgaqro;
import androidx.compose.ui.graphics.JyjRhy;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZCSXESq;
import androidx.compose.ui.graphics.ZwLPSrZ;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements XbU7b {
    public PEHS84h gmzPK;
    public final C0508MY3jR njNibPNp = new C0508MY3jR(null, null, null, 0, 15, null);
    public final LNd998w vo5p9AUA = new AAnYcst();
    public PEHS84h zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public androidx.compose.ui.graphics.layer.RFQ3AA8 aXYSYCVY;
        public final GU39Hcg eszJ2B0a = androidx.compose.ui.graphics.drawscope.AAnYcst.aXYSYCVY(this);

        public AAnYcst() {
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public void aXYSYCVY(fxz8mb.LNd998w lNd998w) {
            MY3jR.this.fk0tr().zPJpxWz(lNd998w);
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public GU39Hcg dUI84() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public void eLbhX59K(AXWzg4r aXWzg4r) {
            MY3jR.this.fk0tr().qLLw0g(aXWzg4r);
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public long eszJ2B0a() {
            return MY3jR.this.fk0tr().oZ7qYn();
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public fxz8mb.LNd998w getDensity() {
            return MY3jR.this.fk0tr().osx7Pl0E();
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public AXWzg4r getLayoutDirection() {
            return MY3jR.this.fk0tr().dUI84();
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public void ivfTYNl(long j10) {
            MY3jR.this.fk0tr().q1ORKN(j10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public void oZ7qYn(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public androidx.compose.ui.graphics.layer.RFQ3AA8 osx7Pl0E() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public void rjljd6i(Wg91SLQ wg91SLQ) {
            MY3jR.this.fk0tr().rjljd6i(wg91SLQ);
        }

        @Override // androidx.compose.ui.graphics.drawscope.LNd998w
        public Wg91SLQ zDWsfFRp() {
            return MY3jR.this.fk0tr().ivfTYNl();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0508MY3jR {
        public AXWzg4r aXYSYCVY;
        public Wg91SLQ eLbhX59K;
        public fxz8mb.LNd998w eszJ2B0a;
        public long zDWsfFRp;

        public /* synthetic */ C0508MY3jR(fxz8mb.LNd998w lNd998w, AXWzg4r aXWzg4r, Wg91SLQ wg91SLQ, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(lNd998w, aXWzg4r, wg91SLQ, j10);
        }

        public final AXWzg4r aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final AXWzg4r dUI84() {
            return this.aXYSYCVY;
        }

        public final Wg91SLQ eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0508MY3jR)) {
                return false;
            }
            C0508MY3jR c0508MY3jR = (C0508MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0508MY3jR.eszJ2B0a) && this.aXYSYCVY == c0508MY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, c0508MY3jR.eLbhX59K) && VVpVRy.osx7Pl0E(this.zDWsfFRp, c0508MY3jR.zDWsfFRp);
        }

        public final fxz8mb.LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + VVpVRy.zPJpxWz(this.zDWsfFRp);
        }

        public final Wg91SLQ ivfTYNl() {
            return this.eLbhX59K;
        }

        public final long oZ7qYn() {
            return this.zDWsfFRp;
        }

        public final fxz8mb.LNd998w osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final void q1ORKN(long j10) {
            this.zDWsfFRp = j10;
        }

        public final void qLLw0g(AXWzg4r aXWzg4r) {
            this.aXYSYCVY = aXWzg4r;
        }

        public final void rjljd6i(Wg91SLQ wg91SLQ) {
            this.eLbhX59K = wg91SLQ;
        }

        public String toString() {
            return "DrawParams(density=" + this.eszJ2B0a + ", layoutDirection=" + this.aXYSYCVY + ", canvas=" + this.eLbhX59K + ", size=" + ((Object) VVpVRy.q1ORKN(this.zDWsfFRp)) + ')';
        }

        public final long zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public final void zPJpxWz(fxz8mb.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        public C0508MY3jR(fxz8mb.LNd998w lNd998w, AXWzg4r aXWzg4r, Wg91SLQ wg91SLQ, long j10) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = aXWzg4r;
            this.eLbhX59K = wg91SLQ;
            this.zDWsfFRp = j10;
        }

        public /* synthetic */ C0508MY3jR(fxz8mb.LNd998w lNd998w, AXWzg4r aXWzg4r, Wg91SLQ wg91SLQ, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? N1vNRFSd.eszJ2B0a() : lNd998w, (i10 & 2) != 0 ? AXWzg4r.Ltr : aXWzg4r, (i10 & 4) != 0 ? new HicDZW() : wg91SLQ, (i10 & 8) != 0 ? VVpVRy.aXYSYCVY.aXYSYCVY() : j10, null);
        }
    }

    public static /* synthetic */ PEHS84h eImdmIyv(MY3jR mY3jR, long j10, float f10, float f11, int i10, int i11, C0PPI c0ppi, float f12, CpUzy cpUzy, int i12, int i13, int i14, Object obj) {
        return mY3jR.bsO5Vo(j10, f10, f11, i10, i11, c0ppi, f12, cpUzy, i12, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? XbU7b.osx7Pl0E.aXYSYCVY() : i13);
    }

    public static /* synthetic */ PEHS84h gA0EO(MY3jR mY3jR, BcXKTU bcXKTU, float f10, float f11, int i10, int i11, C0PPI c0ppi, float f12, CpUzy cpUzy, int i12, int i13, int i14, Object obj) {
        return mY3jR.wtGiK9b(bcXKTU, f10, f11, i10, i11, c0ppi, f12, cpUzy, i12, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? XbU7b.osx7Pl0E.aXYSYCVY() : i13);
    }

    public static /* synthetic */ PEHS84h oyaOvpOs(MY3jR mY3jR, BcXKTU bcXKTU, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = XbU7b.osx7Pl0E.aXYSYCVY();
        }
        return mY3jR.jAM6dcNA(bcXKTU, w7Cnq5, f10, cpUzy, i10, i11);
    }

    public static /* synthetic */ PEHS84h yxejkub(MY3jR mY3jR, long j10, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10, int i11, int i12, Object obj) {
        return mY3jR.osx7Pl0E(j10, w7Cnq5, f10, cpUzy, i10, (i12 & 32) != 0 ? XbU7b.osx7Pl0E.aXYSYCVY() : i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void ajI4U(FjpcyPCD fjpcyPCD, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().mK94T(fjpcyPCD, yxejkub(this, j10, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void asrpyB(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().rjljd6i(fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11), fu36n3.W7Cnq5.uTIfLNK0(j11) + VVpVRy.rjljd6i(j12), fu36n3.W7Cnq5.uYRSwDm(j11) + VVpVRy.dUI84(j12), f10, f11, z10, yxejkub(this, j10, w7Cnq5, f12, cpUzy, i10, 0, 32, null));
    }

    public final PEHS84h bsO5Vo(long j10, float f10, float f11, int i10, int i11, C0PPI c0ppi, float f12, CpUzy cpUzy, int i12, int i13) {
        PEHS84h pEHS84hYdGaB1bU = ydGaB1bU();
        long jEgsKh = egsKh(j10, f12);
        if (!ANa7XE.yxejkub(pEHS84hYdGaB1bU.zDWsfFRp(), jEgsKh)) {
            pEHS84hYdGaB1bU.rtsRj(jEgsKh);
        }
        if (pEHS84hYdGaB1bU.sMxPLer() != null) {
            pEHS84hYdGaB1bU.gA0EO(null);
        }
        if (!Intrinsics.areEqual(pEHS84hYdGaB1bU.aXYSYCVY(), cpUzy)) {
            pEHS84hYdGaB1bU.fk0tr(cpUzy);
        }
        if (!CuakH3s9.gA0EO(pEHS84hYdGaB1bU.uYRSwDm(), i12)) {
            pEHS84hYdGaB1bU.nyeBEo(i12);
        }
        if (pEHS84hYdGaB1bU.eTQUrp() != f10) {
            pEHS84hYdGaB1bU.mK94T(f10);
        }
        if (pEHS84hYdGaB1bU.n84TFkA9() != f11) {
            pEHS84hYdGaB1bU.c1pvtY(f11);
        }
        if (!DVb0tc.ivfTYNl(pEHS84hYdGaB1bU.rJCQt16(), i10)) {
            pEHS84hYdGaB1bU.yxejkub(i10);
        }
        if (!ZCSXESq.ivfTYNl(pEHS84hYdGaB1bU.oyaOvpOs(), i11)) {
            pEHS84hYdGaB1bU.jAM6dcNA(i11);
        }
        if (!Intrinsics.areEqual(pEHS84hYdGaB1bU.jdF33N(), c0ppi)) {
            pEHS84hYdGaB1bU.wtGiK9b(c0ppi);
        }
        if (!JyjRhy.zDWsfFRp(pEHS84hYdGaB1bU.z3luKc(), i13)) {
            pEHS84hYdGaB1bU.mTWLV(i13);
        }
        return pEHS84hYdGaB1bU;
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void e13FQ6(long j10, long j11, long j12, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11) {
        this.njNibPNp.ivfTYNl().bsO5Vo(j11, j12, eImdmIyv(this, j10, f10, 4.0f, i10, ZCSXESq.eszJ2B0a.aXYSYCVY(), c0ppi, f11, cpUzy, i11, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
    }

    public final long egsKh(long j10, float f10) {
        return f10 == 1.0f ? j10 : ANa7XE.uTIfLNK0(j10, ANa7XE.mTWLV(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final PEHS84h f4bPf() {
        PEHS84h pEHS84h = this.gmzPK;
        if (pEHS84h != null) {
            return pEHS84h;
        }
        PEHS84h pEHS84hEszJ2B0a = FsJiNjAN.eszJ2B0a();
        pEHS84hEszJ2B0a.eImdmIyv(Jgaqro.eszJ2B0a.eszJ2B0a());
        this.gmzPK = pEHS84hEszJ2B0a;
        return pEHS84hEszJ2B0a;
    }

    public final C0508MY3jR fk0tr() {
        return this.njNibPNp;
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void gbFHS2(ZwLPSrZ zwLPSrZ, long j10, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().uYRSwDm(zwLPSrZ, j10, oyaOvpOs(this, null, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp.osx7Pl0E().getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public AXWzg4r getLayoutDirection() {
        return this.njNibPNp.dUI84();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.njNibPNp.osx7Pl0E().hdY4U1I();
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void hk3cm(BcXKTU bcXKTU, float f10, long j10, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().eTQUrp(j10, f10, oyaOvpOs(this, bcXKTU, w7Cnq5, f11, cpUzy, i10, 0, 32, null));
    }

    public final PEHS84h jAM6dcNA(BcXKTU bcXKTU, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10, int i11) {
        PEHS84h pEHS84hSVizei = sVizei(w7Cnq5);
        if (bcXKTU != null) {
            bcXKTU.mo201applyToPq9zytI(eszJ2B0a(), pEHS84hSVizei, f10);
        } else {
            if (pEHS84hSVizei.sMxPLer() != null) {
                pEHS84hSVizei.gA0EO(null);
            }
            long jZDWsfFRp = pEHS84hSVizei.zDWsfFRp();
            ANa7XE.MY3jR mY3jR = ANa7XE.aXYSYCVY;
            if (!ANa7XE.yxejkub(jZDWsfFRp, mY3jR.eszJ2B0a())) {
                pEHS84hSVizei.rtsRj(mY3jR.eszJ2B0a());
            }
            if (pEHS84hSVizei.eszJ2B0a() != f10) {
                pEHS84hSVizei.eLbhX59K(f10);
            }
        }
        if (!Intrinsics.areEqual(pEHS84hSVizei.aXYSYCVY(), cpUzy)) {
            pEHS84hSVizei.fk0tr(cpUzy);
        }
        if (!CuakH3s9.gA0EO(pEHS84hSVizei.uYRSwDm(), i10)) {
            pEHS84hSVizei.nyeBEo(i10);
        }
        if (!JyjRhy.zDWsfFRp(pEHS84hSVizei.z3luKc(), i11)) {
            pEHS84hSVizei.mTWLV(i11);
        }
        return pEHS84hSVizei;
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void jNLC3lHE(FjpcyPCD fjpcyPCD, BcXKTU bcXKTU, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().mK94T(fjpcyPCD, oyaOvpOs(this, bcXKTU, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void ksKCnVS(BcXKTU bcXKTU, long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().nyeBEo(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j10) + VVpVRy.rjljd6i(j11), fu36n3.W7Cnq5.uYRSwDm(j10) + VVpVRy.dUI84(j11), fu36n3.MY3jR.zDWsfFRp(j12), fu36n3.MY3jR.ivfTYNl(j12), oyaOvpOs(this, bcXKTU, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void kuaYnerb(long j10, long j11, long j12, long j13, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().nyeBEo(fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11), fu36n3.W7Cnq5.uTIfLNK0(j11) + VVpVRy.rjljd6i(j12), fu36n3.W7Cnq5.uYRSwDm(j11) + VVpVRy.dUI84(j12), fu36n3.MY3jR.zDWsfFRp(j13), fu36n3.MY3jR.ivfTYNl(j13), yxejkub(this, j10, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public LNd998w oG3PNj() {
        return this.vo5p9AUA;
    }

    public final PEHS84h osx7Pl0E(long j10, W7Cnq5 w7Cnq5, float f10, CpUzy cpUzy, int i10, int i11) {
        PEHS84h pEHS84hSVizei = sVizei(w7Cnq5);
        long jEgsKh = egsKh(j10, f10);
        if (!ANa7XE.yxejkub(pEHS84hSVizei.zDWsfFRp(), jEgsKh)) {
            pEHS84hSVizei.rtsRj(jEgsKh);
        }
        if (pEHS84hSVizei.sMxPLer() != null) {
            pEHS84hSVizei.gA0EO(null);
        }
        if (!Intrinsics.areEqual(pEHS84hSVizei.aXYSYCVY(), cpUzy)) {
            pEHS84hSVizei.fk0tr(cpUzy);
        }
        if (!CuakH3s9.gA0EO(pEHS84hSVizei.uYRSwDm(), i10)) {
            pEHS84hSVizei.nyeBEo(i10);
        }
        if (!JyjRhy.zDWsfFRp(pEHS84hSVizei.z3luKc(), i11)) {
            pEHS84hSVizei.mTWLV(i11);
        }
        return pEHS84hSVizei;
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void p5ixf7A(ZwLPSrZ zwLPSrZ, long j10, long j11, long j12, long j13, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10, int i11) {
        this.njNibPNp.ivfTYNl().dUI84(zwLPSrZ, j10, j11, j12, j13, jAM6dcNA(null, w7Cnq5, f10, cpUzy, i10, i11));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void pCNha(long j10, long j11, long j12, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().q1ORKN(fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11), fu36n3.W7Cnq5.uTIfLNK0(j11) + VVpVRy.rjljd6i(j12), fu36n3.W7Cnq5.uYRSwDm(j11) + VVpVRy.dUI84(j12), yxejkub(this, j10, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void pGHyP(long j10, float f10, long j11, float f11, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().eTQUrp(j11, f10, yxejkub(this, j10, w7Cnq5, f11, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void pRC4y(List list, int i10, long j10, float f10, int i11, C0PPI c0ppi, float f11, CpUzy cpUzy, int i12) {
        this.njNibPNp.ivfTYNl().osx7Pl0E(i10, list, eImdmIyv(this, j10, f10, 4.0f, i11, ZCSXESq.eszJ2B0a.aXYSYCVY(), c0ppi, f11, cpUzy, i12, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void q621agW(BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().uTIfLNK0(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j10) + VVpVRy.rjljd6i(j11), fu36n3.W7Cnq5.uYRSwDm(j10) + VVpVRy.dUI84(j11), oyaOvpOs(this, bcXKTU, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void qCP0O(BcXKTU bcXKTU, long j10, long j11, float f10, W7Cnq5 w7Cnq5, CpUzy cpUzy, int i10) {
        this.njNibPNp.ivfTYNl().q1ORKN(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j10) + VVpVRy.rjljd6i(j11), fu36n3.W7Cnq5.uYRSwDm(j10) + VVpVRy.dUI84(j11), oyaOvpOs(this, bcXKTU, w7Cnq5, f10, cpUzy, i10, 0, 32, null));
    }

    public final PEHS84h sVizei(W7Cnq5 w7Cnq5) {
        if (Intrinsics.areEqual(w7Cnq5, JQAVH.eszJ2B0a)) {
            return f4bPf();
        }
        if (!(w7Cnq5 instanceof Lx1jI)) {
            throw new NoWhenBranchMatchedException();
        }
        PEHS84h pEHS84hYdGaB1bU = ydGaB1bU();
        Lx1jI lx1jI = (Lx1jI) w7Cnq5;
        if (pEHS84hYdGaB1bU.eTQUrp() != lx1jI.osx7Pl0E()) {
            pEHS84hYdGaB1bU.mK94T(lx1jI.osx7Pl0E());
        }
        if (!DVb0tc.ivfTYNl(pEHS84hYdGaB1bU.rJCQt16(), lx1jI.aXYSYCVY())) {
            pEHS84hYdGaB1bU.yxejkub(lx1jI.aXYSYCVY());
        }
        if (pEHS84hYdGaB1bU.n84TFkA9() != lx1jI.zDWsfFRp()) {
            pEHS84hYdGaB1bU.c1pvtY(lx1jI.zDWsfFRp());
        }
        if (!ZCSXESq.ivfTYNl(pEHS84hYdGaB1bU.oyaOvpOs(), lx1jI.eLbhX59K())) {
            pEHS84hYdGaB1bU.jAM6dcNA(lx1jI.eLbhX59K());
        }
        if (!Intrinsics.areEqual(pEHS84hYdGaB1bU.jdF33N(), lx1jI.ivfTYNl())) {
            pEHS84hYdGaB1bU.wtGiK9b(lx1jI.ivfTYNl());
        }
        return pEHS84hYdGaB1bU;
    }

    @Override // androidx.compose.ui.graphics.drawscope.XbU7b
    public void ueK9oLv(BcXKTU bcXKTU, long j10, long j11, float f10, int i10, C0PPI c0ppi, float f11, CpUzy cpUzy, int i11) {
        this.njNibPNp.ivfTYNl().bsO5Vo(j10, j11, gA0EO(this, bcXKTU, f10, 4.0f, i10, ZCSXESq.eszJ2B0a.aXYSYCVY(), c0ppi, f11, cpUzy, i11, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
    }

    public final PEHS84h wtGiK9b(BcXKTU bcXKTU, float f10, float f11, int i10, int i11, C0PPI c0ppi, float f12, CpUzy cpUzy, int i12, int i13) {
        PEHS84h pEHS84hYdGaB1bU = ydGaB1bU();
        if (bcXKTU != null) {
            bcXKTU.mo201applyToPq9zytI(eszJ2B0a(), pEHS84hYdGaB1bU, f12);
        } else if (pEHS84hYdGaB1bU.eszJ2B0a() != f12) {
            pEHS84hYdGaB1bU.eLbhX59K(f12);
        }
        if (!Intrinsics.areEqual(pEHS84hYdGaB1bU.aXYSYCVY(), cpUzy)) {
            pEHS84hYdGaB1bU.fk0tr(cpUzy);
        }
        if (!CuakH3s9.gA0EO(pEHS84hYdGaB1bU.uYRSwDm(), i12)) {
            pEHS84hYdGaB1bU.nyeBEo(i12);
        }
        if (pEHS84hYdGaB1bU.eTQUrp() != f10) {
            pEHS84hYdGaB1bU.mK94T(f10);
        }
        if (pEHS84hYdGaB1bU.n84TFkA9() != f11) {
            pEHS84hYdGaB1bU.c1pvtY(f11);
        }
        if (!DVb0tc.ivfTYNl(pEHS84hYdGaB1bU.rJCQt16(), i10)) {
            pEHS84hYdGaB1bU.yxejkub(i10);
        }
        if (!ZCSXESq.ivfTYNl(pEHS84hYdGaB1bU.oyaOvpOs(), i11)) {
            pEHS84hYdGaB1bU.jAM6dcNA(i11);
        }
        if (!Intrinsics.areEqual(pEHS84hYdGaB1bU.jdF33N(), c0ppi)) {
            pEHS84hYdGaB1bU.wtGiK9b(c0ppi);
        }
        if (!JyjRhy.zDWsfFRp(pEHS84hYdGaB1bU.z3luKc(), i13)) {
            pEHS84hYdGaB1bU.mTWLV(i13);
        }
        return pEHS84hYdGaB1bU;
    }

    public final PEHS84h ydGaB1bU() {
        PEHS84h pEHS84h = this.zYD7SXW6;
        if (pEHS84h != null) {
            return pEHS84h;
        }
        PEHS84h pEHS84hEszJ2B0a = FsJiNjAN.eszJ2B0a();
        pEHS84hEszJ2B0a.eImdmIyv(Jgaqro.eszJ2B0a.aXYSYCVY());
        this.zYD7SXW6 = pEHS84hEszJ2B0a;
        return pEHS84hEszJ2B0a;
    }
}
