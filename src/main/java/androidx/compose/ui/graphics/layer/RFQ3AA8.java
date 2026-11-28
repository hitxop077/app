package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.CuakH3s9;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IeqQhX;
import androidx.compose.ui.graphics.LzHtV;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.VX4rr;
import androidx.compose.ui.graphics.Wg91SLQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final MY3jR c1pvtY = new MY3jR(null);
    public static final EY5bX eImdmIyv;
    public boolean bsO5Vo;
    public final LNd998w eszJ2B0a;
    public boolean jAM6dcNA;
    public int mTWLV;
    public long n84TFkA9;
    public long oZ7qYn;
    public Outline osx7Pl0E;
    public long oyaOvpOs;
    public FjpcyPCD q1ORKN;
    public OKFkKs qLLw0g;
    public final androidx.compose.ui.graphics.layer.MY3jR rJCQt16;
    public long rjljd6i;
    public long rtsRj;
    public RectF sMxPLer;
    public FjpcyPCD uTIfLNK0;
    public boolean uYRSwDm;
    public PEHS84h yxejkub;
    public float zPJpxWz;
    public fxz8mb.LNd998w aXYSYCVY = androidx.compose.ui.graphics.drawscope.N1vNRFSd.eszJ2B0a();
    public fxz8mb.AXWzg4r eLbhX59K = fxz8mb.AXWzg4r.Ltr;
    public Function1 zDWsfFRp = C0510RFQ3AA8.INSTANCE;
    public final Function1 ivfTYNl = new AAnYcst();
    public boolean dUI84 = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            FjpcyPCD fjpcyPCD = RFQ3AA8.this.q1ORKN;
            if (!RFQ3AA8.this.uYRSwDm || !RFQ3AA8.this.qLLw0g() || fjpcyPCD == null) {
                RFQ3AA8.this.zDWsfFRp.invoke(xbU7b);
                return;
            }
            Function1 function1 = RFQ3AA8.this.zDWsfFRp;
            int iAXYSYCVY = LzHtV.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
            long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
            lNd998wOG3PNj.zDWsfFRp().c1pvtY();
            try {
                lNd998wOG3PNj.dUI84().ivfTYNl(fjpcyPCD, iAXYSYCVY);
                function1.invoke(xbU7b);
            } finally {
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.layer.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0510RFQ3AA8 extends Lambda implements Function1 {
        public static final C0510RFQ3AA8 INSTANCE = new C0510RFQ3AA8();

        public C0510RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        }
    }

    static {
        EY5bX eY5bX;
        if (ZKBAd.eszJ2B0a.eszJ2B0a()) {
            eY5bX = Qq2TyU2J.eszJ2B0a;
        } else if (Build.VERSION.SDK_INT >= 28) {
            eY5bX = RNKsLmd.eszJ2B0a;
        } else {
            eY5bX = CWlPQz9u.eszJ2B0a.eszJ2B0a() ? AfGFIA.eszJ2B0a : Qq2TyU2J.eszJ2B0a;
        }
        eImdmIyv = eY5bX;
    }

    public RFQ3AA8(LNd998w lNd998w, ZKBAd zKBAd) {
        this.eszJ2B0a = lNd998w;
        fu36n3.W7Cnq5.MY3jR mY3jR = fu36n3.W7Cnq5.aXYSYCVY;
        this.oZ7qYn = mY3jR.eLbhX59K();
        this.rjljd6i = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
        this.rJCQt16 = new androidx.compose.ui.graphics.layer.MY3jR();
        lNd998w.rJCQt16(false);
        this.rtsRj = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        this.oyaOvpOs = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
        this.n84TFkA9 = mY3jR.aXYSYCVY();
    }

    public final void aNB31q(FjpcyPCD fjpcyPCD) {
        ceTXybVl();
        this.q1ORKN = fjpcyPCD;
        ivfTYNl();
    }

    public final void akPTh9t(long j10) {
        if (fxz8mb.NUIvmoc.ivfTYNl(this.oyaOvpOs, j10)) {
            return;
        }
        this.oyaOvpOs = j10;
        sVizei(this.rtsRj, j10);
        if (this.rjljd6i == 9205357640488583168L) {
            this.dUI84 = true;
            ivfTYNl();
        }
    }

    public final void baBvqf(Canvas canvas) {
        Canvas canvas2;
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(this.rtsRj);
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(this.rtsRj);
        float fZPJpxWz2 = fxz8mb.SFMiYa.zPJpxWz(this.rtsRj) + fxz8mb.NUIvmoc.dUI84(this.oyaOvpOs);
        float fQLLw0g2 = fxz8mb.SFMiYa.qLLw0g(this.rtsRj) + fxz8mb.NUIvmoc.osx7Pl0E(this.oyaOvpOs);
        float fRjljd6i = rjljd6i();
        CpUzy cpUzyQ1ORKN = q1ORKN();
        int iZPJpxWz = zPJpxWz();
        if (fRjljd6i < 1.0f || !CuakH3s9.gA0EO(iZPJpxWz, CuakH3s9.eszJ2B0a.nyeBEo()) || cpUzyQ1ORKN != null || androidx.compose.ui.graphics.layer.AAnYcst.ivfTYNl(uTIfLNK0(), androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eLbhX59K())) {
            PEHS84h pEHS84hEszJ2B0a = this.yxejkub;
            if (pEHS84hEszJ2B0a == null) {
                pEHS84hEszJ2B0a = androidx.compose.ui.graphics.FsJiNjAN.eszJ2B0a();
                this.yxejkub = pEHS84hEszJ2B0a;
            }
            pEHS84hEszJ2B0a.eLbhX59K(fRjljd6i);
            pEHS84hEszJ2B0a.nyeBEo(iZPJpxWz);
            pEHS84hEszJ2B0a.fk0tr(cpUzyQ1ORKN);
            canvas2 = canvas;
            canvas2.saveLayer(fZPJpxWz, fQLLw0g, fZPJpxWz2, fQLLw0g2, pEHS84hEszJ2B0a.bsO5Vo());
        } else {
            canvas.save();
            canvas2 = canvas;
        }
        canvas2.translate(fZPJpxWz, fQLLw0g);
        canvas2.concat(this.eszJ2B0a.bsO5Vo());
    }

    public final long bsO5Vo() {
        return this.oyaOvpOs;
    }

    public final void bzHsCEa(long j10, long j11, float f10) {
        if (fu36n3.W7Cnq5.zPJpxWz(this.oZ7qYn, j10) && fu36n3.VVpVRy.osx7Pl0E(this.rjljd6i, j11) && this.zPJpxWz == f10 && this.q1ORKN == null) {
            return;
        }
        ceTXybVl();
        this.oZ7qYn = j10;
        this.rjljd6i = j11;
        this.zPJpxWz = f10;
        ivfTYNl();
    }

    public final float c1pvtY() {
        return this.eszJ2B0a.c1pvtY();
    }

    public final void ceTXybVl() {
        this.qLLw0g = null;
        this.q1ORKN = null;
        this.rjljd6i = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
        this.oZ7qYn = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        this.zPJpxWz = 0.0f;
        this.dUI84 = true;
        this.uYRSwDm = false;
    }

    public final void d3penA(float f10) {
        if (this.eszJ2B0a.eszJ2B0a() == f10) {
            return;
        }
        this.eszJ2B0a.eLbhX59K(f10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[LOOP:0: B:10:0x0020->B:20:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[EDGE_INSN: B:25:0x005a->B:21:0x005a BREAK  A[LOOP:0: B:10:0x0020->B:20:0x0057], SYNTHETIC] */
    public final void dUI84() {
        androidx.compose.ui.graphics.layer.MY3jR mY3jR = this.rJCQt16;
        RFQ3AA8 rfq3aa8 = mY3jR.eszJ2B0a;
        if (rfq3aa8 != null) {
            rfq3aa8.jdF33N();
            mY3jR.eszJ2B0a = null;
        }
        androidx.collection.UjGBKKw ujGBKKw = mY3jR.eLbhX59K;
        if (ujGBKKw != null) {
            Object[] objArr = ujGBKKw.aXYSYCVY;
            long[] jArr = ujGBKKw.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((RFQ3AA8) objArr[(i10 << 3) + i12]).jdF33N();
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            ujGBKKw.uTIfLNK0();
        }
        this.eszJ2B0a.jAM6dcNA();
    }

    public final void dhljW(float f10) {
        if (this.eszJ2B0a.c1pvtY() == f10) {
            return;
        }
        this.eszJ2B0a.uTIfLNK0(f10);
    }

    public final float eImdmIyv() {
        return this.eszJ2B0a.sMxPLer();
    }

    public final Outline eTQUrp() {
        Outline outline = this.osx7Pl0E;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.osx7Pl0E = outline2;
        return outline2;
    }

    public final void egsKh() {
        if (this.jAM6dcNA) {
            return;
        }
        this.jAM6dcNA = true;
        osx7Pl0E();
    }

    public final void f4bPf(long j10) {
        if (ANa7XE.yxejkub(j10, this.eszJ2B0a.f4bPf())) {
            return;
        }
        this.eszJ2B0a.nyeBEo(j10);
    }

    public final void fIz14cTt(long j10) {
        if (fu36n3.W7Cnq5.zPJpxWz(this.n84TFkA9, j10)) {
            return;
        }
        this.n84TFkA9 = j10;
        this.eszJ2B0a.sgXstV(j10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005a->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[EDGE_INSN: B:34:0x0094->B:31:0x0094 BREAK  A[LOOP:0: B:20:0x005a->B:30:0x0091], SYNTHETIC] */
    public final void fk0tr() {
        androidx.compose.ui.graphics.layer.MY3jR mY3jR = this.rJCQt16;
        mY3jR.aXYSYCVY = mY3jR.eszJ2B0a;
        androidx.collection.UjGBKKw ujGBKKw = mY3jR.eLbhX59K;
        if (ujGBKKw != null && ujGBKKw.ivfTYNl()) {
            androidx.collection.UjGBKKw ujGBKKwEszJ2B0a = mY3jR.zDWsfFRp;
            if (ujGBKKwEszJ2B0a == null) {
                ujGBKKwEszJ2B0a = androidx.collection.ZTkvew3.eszJ2B0a();
                mY3jR.zDWsfFRp = ujGBKKwEszJ2B0a;
            }
            ujGBKKwEszJ2B0a.rjljd6i(ujGBKKw);
            ujGBKKw.uTIfLNK0();
        }
        mY3jR.ivfTYNl = true;
        this.eszJ2B0a.aNB31q(this.aXYSYCVY, this.eLbhX59K, this, this.ivfTYNl);
        mY3jR.ivfTYNl = false;
        RFQ3AA8 rfq3aa8 = mY3jR.aXYSYCVY;
        if (rfq3aa8 != null) {
            rfq3aa8.jdF33N();
        }
        androidx.collection.UjGBKKw ujGBKKw2 = mY3jR.zDWsfFRp;
        if (ujGBKKw2 == null || !ujGBKKw2.ivfTYNl()) {
            return;
        }
        Object[] objArr = ujGBKKw2.aXYSYCVY;
        long[] jArr = ujGBKKw2.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((RFQ3AA8) objArr[(i10 << 3) + i12]).jdF33N();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        ujGBKKw2.uTIfLNK0();
    }

    public final void gA0EO(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r, long j10, Function1 function1) {
        akPTh9t(j10);
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = aXWzg4r;
        this.zDWsfFRp = function1;
        this.eszJ2B0a.myMyVU(true);
        fk0tr();
    }

    public final void gOqrBax(float f10) {
        if (this.eszJ2B0a.eTQUrp() == f10) {
            return;
        }
        this.eszJ2B0a.rjljd6i(f10);
    }

    public final void hOK23P5(float f10) {
        if (this.eszJ2B0a.ceTXybVl() == f10) {
            return;
        }
        this.eszJ2B0a.dUI84(f10);
    }

    public final void htsFy(long j10) {
        if (fxz8mb.SFMiYa.rjljd6i(this.rtsRj, j10)) {
            return;
        }
        this.rtsRj = j10;
        sVizei(j10, this.oyaOvpOs);
    }

    public final void ivfTYNl() {
        if (this.dUI84) {
            Outline outline = null;
            if (this.bsO5Vo || n84TFkA9() > 0.0f) {
                FjpcyPCD fjpcyPCD = this.q1ORKN;
                if (fjpcyPCD != null) {
                    RectF rectFNyeBEo = nyeBEo();
                    if (!(fjpcyPCD instanceof androidx.compose.ui.graphics.Kuh1mAB7)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((androidx.compose.ui.graphics.Kuh1mAB7) fjpcyPCD).bsO5Vo().computeBounds(rectFNyeBEo, false);
                    Outline outlineZlPyDfl = zlPyDfl(fjpcyPCD);
                    if (outlineZlPyDfl != null) {
                        outlineZlPyDfl.setAlpha(rjljd6i());
                        outline = outlineZlPyDfl;
                    }
                    this.eszJ2B0a.eImdmIyv(outline, fxz8mb.O5Z56VT6.eszJ2B0a(Math.round(rectFNyeBEo.width()), Math.round(rectFNyeBEo.height())));
                    if (this.uYRSwDm && this.bsO5Vo) {
                        this.eszJ2B0a.rJCQt16(false);
                        this.eszJ2B0a.jAM6dcNA();
                    } else {
                        this.eszJ2B0a.rJCQt16(this.bsO5Vo);
                    }
                } else {
                    this.eszJ2B0a.rJCQt16(this.bsO5Vo);
                    fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
                    Outline outlineETQUrp = eTQUrp();
                    long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(this.oyaOvpOs);
                    long j10 = this.oZ7qYn;
                    long j11 = this.rjljd6i;
                    long j12 = j11 == 9205357640488583168L ? jIvfTYNl : j11;
                    outlineETQUrp.setRoundRect(Math.round(fu36n3.W7Cnq5.uTIfLNK0(j10)), Math.round(fu36n3.W7Cnq5.uYRSwDm(j10)), Math.round(fu36n3.W7Cnq5.uTIfLNK0(j10) + fu36n3.VVpVRy.rjljd6i(j12)), Math.round(fu36n3.W7Cnq5.uYRSwDm(j10) + fu36n3.VVpVRy.dUI84(j12)), this.zPJpxWz);
                    outlineETQUrp.setAlpha(rjljd6i());
                    this.eszJ2B0a.eImdmIyv(outlineETQUrp, fxz8mb.O5Z56VT6.eLbhX59K(j12));
                }
            } else {
                this.eszJ2B0a.rJCQt16(false);
                this.eszJ2B0a.eImdmIyv(null, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a());
            }
        }
        this.dUI84 = false;
    }

    public final float jAM6dcNA() {
        return this.eszJ2B0a.eTQUrp();
    }

    public final void jNLC3lHE(float f10) {
        if (this.eszJ2B0a.z3luKc() == f10) {
            return;
        }
        this.eszJ2B0a.zPJpxWz(f10);
    }

    public final void jdF33N() {
        this.mTWLV--;
        osx7Pl0E();
    }

    public final void kOOHmYh(float f10) {
        if (this.eszJ2B0a.d3penA() == f10) {
            return;
        }
        this.eszJ2B0a.q1ORKN(f10);
    }

    public final void m7KrVcu(long j10, long j11) {
        bzHsCEa(j10, j11, 0.0f);
    }

    public final boolean mK94T() {
        return this.jAM6dcNA;
    }

    public final float mTWLV() {
        return this.eszJ2B0a.ceTXybVl();
    }

    public final void myMyVU(float f10) {
        if (this.eszJ2B0a.mTWLV() == f10) {
            return;
        }
        this.eszJ2B0a.ivfTYNl(f10);
    }

    public final float n84TFkA9() {
        return this.eszJ2B0a.wtGiK9b();
    }

    public final RectF nyeBEo() {
        RectF rectF = this.sMxPLer;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.sMxPLer = rectF2;
        return rectF2;
    }

    public final void oZ7qYn(Wg91SLQ wg91SLQ, RFQ3AA8 rfq3aa8) {
        if (this.jAM6dcNA) {
            return;
        }
        ivfTYNl();
        z3luKc();
        boolean z10 = n84TFkA9() > 0.0f;
        if (z10) {
            wg91SLQ.oyaOvpOs();
        }
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        boolean zIsHardwareAccelerated = canvasZDWsfFRp.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasZDWsfFRp.save();
            baBvqf(canvasZDWsfFRp);
        }
        boolean z11 = !zIsHardwareAccelerated && this.bsO5Vo;
        if (z11) {
            wg91SLQ.c1pvtY();
            OKFkKs oKFkKsUYRSwDm = uYRSwDm();
            if (oKFkKsUYRSwDm instanceof OKFkKs.AAnYcst) {
                Wg91SLQ.yxejkub(wg91SLQ, oKFkKsUYRSwDm.eszJ2B0a(), 0, 2, null);
            } else if (oKFkKsUYRSwDm instanceof OKFkKs.RFQ3AA8) {
                FjpcyPCD fjpcyPCDEszJ2B0a = this.uTIfLNK0;
                if (fjpcyPCDEszJ2B0a != null) {
                    fjpcyPCDEszJ2B0a.oZ7qYn();
                } else {
                    fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
                    this.uTIfLNK0 = fjpcyPCDEszJ2B0a;
                }
                FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, ((OKFkKs.RFQ3AA8) oKFkKsUYRSwDm).aXYSYCVY(), null, 2, null);
                Wg91SLQ.rtsRj(wg91SLQ, fjpcyPCDEszJ2B0a, 0, 2, null);
            } else if (oKFkKsUYRSwDm instanceof OKFkKs.MY3jR) {
                Wg91SLQ.rtsRj(wg91SLQ, ((OKFkKs.MY3jR) oKFkKsUYRSwDm).aXYSYCVY(), 0, 2, null);
            }
        }
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp(this);
        }
        this.eszJ2B0a.gA0EO(wg91SLQ);
        if (z11) {
            wg91SLQ.rJCQt16();
        }
        if (z10) {
            wg91SLQ.zPJpxWz();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasZDWsfFRp.restore();
    }

    public final void oqgjooY(long j10) {
        if (ANa7XE.yxejkub(j10, this.eszJ2B0a.n84TFkA9())) {
            return;
        }
        this.eszJ2B0a.jdF33N(j10);
    }

    public final void osx7Pl0E() {
        if (this.jAM6dcNA && this.mTWLV == 0) {
            dUI84();
        }
    }

    public final float oyaOvpOs() {
        return this.eszJ2B0a.d3penA();
    }

    public final void pXVfQS(float f10) {
        if (this.eszJ2B0a.sMxPLer() == f10) {
            return;
        }
        this.eszJ2B0a.zDWsfFRp(f10);
    }

    public final CpUzy q1ORKN() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final boolean qLLw0g() {
        return this.bsO5Vo;
    }

    public final float rJCQt16() {
        return this.eszJ2B0a.mK94T();
    }

    public final float rjljd6i() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final void rrOpSI(IeqQhX ieqQhX) {
        if (Intrinsics.areEqual(this.eszJ2B0a.oyaOvpOs(), ieqQhX)) {
            return;
        }
        this.eszJ2B0a.qLLw0g(ieqQhX);
    }

    public final float rtsRj() {
        return this.eszJ2B0a.z3luKc();
    }

    public final long sMxPLer() {
        return this.rtsRj;
    }

    public final void sVizei(long j10, long j11) {
        this.eszJ2B0a.egsKh(fxz8mb.SFMiYa.zPJpxWz(j10), fxz8mb.SFMiYa.qLLw0g(j10), j11);
    }

    public final void sgXstV(boolean z10) {
        if (this.bsO5Vo != z10) {
            this.bsO5Vo = z10;
            this.dUI84 = true;
            ivfTYNl();
        }
    }

    public final int uTIfLNK0() {
        return this.eszJ2B0a.fk0tr();
    }

    public final OKFkKs uYRSwDm() {
        OKFkKs oKFkKs = this.qLLw0g;
        FjpcyPCD fjpcyPCD = this.q1ORKN;
        if (oKFkKs != null) {
            return oKFkKs;
        }
        if (fjpcyPCD != null) {
            OKFkKs.MY3jR mY3jR = new OKFkKs.MY3jR(fjpcyPCD);
            this.qLLw0g = mY3jR;
            return mY3jR;
        }
        long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(this.oyaOvpOs);
        long j10 = this.oZ7qYn;
        long j11 = this.rjljd6i;
        if (j11 != 9205357640488583168L) {
            jIvfTYNl = j11;
        }
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        float fRjljd6i = fUTIfLNK0 + fu36n3.VVpVRy.rjljd6i(jIvfTYNl);
        float fDUI84 = fUYRSwDm + fu36n3.VVpVRy.dUI84(jIvfTYNl);
        float f10 = this.zPJpxWz;
        OKFkKs rfq3aa8 = f10 > 0.0f ? new OKFkKs.RFQ3AA8(fu36n3.Bv3FS.zDWsfFRp(fUTIfLNK0, fUYRSwDm, fRjljd6i, fDUI84, fu36n3.AAnYcst.aXYSYCVY(f10, 0.0f, 2, null))) : new OKFkKs.AAnYcst(new fu36n3.HicDZW(fUTIfLNK0, fUYRSwDm, fRjljd6i, fDUI84));
        this.qLLw0g = rfq3aa8;
        return rfq3aa8;
    }

    public final void wZvYQ(float f10) {
        if (this.eszJ2B0a.wtGiK9b() == f10) {
            return;
        }
        this.eszJ2B0a.rtsRj(f10);
        this.dUI84 = true;
        ivfTYNl();
    }

    public final void wtGiK9b() {
        this.mTWLV++;
    }

    public final void ydGaB1bU(int i10) {
        if (androidx.compose.ui.graphics.layer.AAnYcst.ivfTYNl(this.eszJ2B0a.fk0tr(), i10)) {
            return;
        }
        this.eszJ2B0a.ydGaB1bU(i10);
    }

    public final void yiLiUsMh(float f10) {
        if (this.eszJ2B0a.mK94T() == f10) {
            return;
        }
        this.eszJ2B0a.oZ7qYn(f10);
    }

    public final long yxejkub() {
        return this.n84TFkA9;
    }

    public final void z3luKc() {
        if (this.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        try {
            fk0tr();
        } catch (Throwable unused) {
        }
    }

    public final void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        if (this.rJCQt16.rjljd6i(rfq3aa8)) {
            rfq3aa8.wtGiK9b();
        }
    }

    public final int zPJpxWz() {
        return this.eszJ2B0a.uYRSwDm();
    }

    public final Outline zlPyDfl(FjpcyPCD fjpcyPCD) {
        Outline outline;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || fjpcyPCD.mTWLV()) {
            Outline outlineETQUrp = eTQUrp();
            if (i10 >= 30) {
                QChIE25g.eszJ2B0a.eszJ2B0a(outlineETQUrp, fjpcyPCD);
            } else {
                if (!(fjpcyPCD instanceof androidx.compose.ui.graphics.Kuh1mAB7)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineETQUrp.setConvexPath(((androidx.compose.ui.graphics.Kuh1mAB7) fjpcyPCD).bsO5Vo());
            }
            this.uYRSwDm = !outlineETQUrp.canClip();
            outline = outlineETQUrp;
        } else {
            Outline outline2 = this.osx7Pl0E;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.uYRSwDm = true;
            this.eszJ2B0a.myMyVU(true);
            outline = null;
        }
        this.q1ORKN = fjpcyPCD;
        return outline;
    }
}
