package qj7xas;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import bdf11f7.VI3TfJlk;
import com.airbnb.lottie.QChIE25g;
import hkpzcs0s.JQAVH;
import j05nfv3.Bv3FS;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst implements f3xyot.N1vNRFSd, bdf11f7.MY3jR.AAnYcst, h7sblt.XbU7b {
    public List bsO5Vo;
    public final VI3TfJlk c1pvtY;
    public final Paint dUI84;
    public boolean eImdmIyv;
    public Paint eTQUrp;
    public final Paint ivfTYNl;
    public bdf11f7.GU39Hcg jAM6dcNA;
    public w7alo.MY3jR jdF33N;
    public boolean mK94T;
    public final QChIE25g mTWLV;
    public AAnYcst n84TFkA9;
    public float nyeBEo;
    public final Paint oZ7qYn;
    public final Paint osx7Pl0E;
    public AAnYcst oyaOvpOs;
    public final RectF q1ORKN;
    public final RectF qLLw0g;
    public final N1vNRFSd rJCQt16;
    public final RectF rjljd6i;
    public bdf11f7.LNd998w rtsRj;
    public final List sMxPLer;
    public final RectF uTIfLNK0;
    public final String uYRSwDm;
    public BlurMaskFilter wtGiK9b;
    public final Matrix yxejkub;
    public final RectF zPJpxWz;
    public final Path eszJ2B0a = new Path();
    public final Matrix aXYSYCVY = new Matrix();
    public final Matrix eLbhX59K = new Matrix();
    public final Paint zDWsfFRp = new w7alo.MY3jR(1);

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[gvghbx0k.HicDZW.MY3jR.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[gvghbx0k.HicDZW.MY3jR.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[gvghbx0k.HicDZW.MY3jR.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[gvghbx0k.HicDZW.MY3jR.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[gvghbx0k.HicDZW.MY3jR.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[N1vNRFSd.MY3jR.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[N1vNRFSd.MY3jR.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[N1vNRFSd.MY3jR.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public AAnYcst(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.ivfTYNl = new w7alo.MY3jR(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.osx7Pl0E = new w7alo.MY3jR(1, mode2);
        w7alo.MY3jR mY3jR = new w7alo.MY3jR(1);
        this.dUI84 = mY3jR;
        this.oZ7qYn = new w7alo.MY3jR(PorterDuff.Mode.CLEAR);
        this.rjljd6i = new RectF();
        this.zPJpxWz = new RectF();
        this.qLLw0g = new RectF();
        this.q1ORKN = new RectF();
        this.uTIfLNK0 = new RectF();
        this.yxejkub = new Matrix();
        this.sMxPLer = new ArrayList();
        this.eImdmIyv = true;
        this.nyeBEo = 0.0f;
        this.mTWLV = qChIE25g;
        this.rJCQt16 = n1vNRFSd;
        this.uYRSwDm = n1vNRFSd.zPJpxWz() + "#draw";
        if (n1vNRFSd.rjljd6i() == N1vNRFSd.AAnYcst.INVERT) {
            mY3jR.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            mY3jR.setXfermode(new PorterDuffXfermode(mode));
        }
        VI3TfJlk vI3TfJlkAXYSYCVY = n1vNRFSd.c1pvtY().aXYSYCVY();
        this.c1pvtY = vI3TfJlkAXYSYCVY;
        vI3TfJlkAXYSYCVY.aXYSYCVY(this);
        if (n1vNRFSd.oZ7qYn() != null && !n1vNRFSd.oZ7qYn().isEmpty()) {
            bdf11f7.GU39Hcg gU39Hcg = new bdf11f7.GU39Hcg(n1vNRFSd.oZ7qYn());
            this.jAM6dcNA = gU39Hcg;
            Iterator it2 = gU39Hcg.eszJ2B0a().iterator();
            while (it2.hasNext()) {
                ((bdf11f7.MY3jR) it2.next()).eszJ2B0a(this);
            }
            for (bdf11f7.MY3jR mY3jR2 : this.jAM6dcNA.eLbhX59K()) {
                rjljd6i(mY3jR2);
                mY3jR2.eszJ2B0a(this);
            }
        }
        ydGaB1bU();
    }

    public static AAnYcst n84TFkA9(RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW) {
        switch (MY3jR.eszJ2B0a[n1vNRFSd.dUI84().ordinal()]) {
            case 1:
                return new W7Cnq5(qChIE25g, n1vNRFSd, rfq3aa8, hicDZW);
            case 2:
                return new RFQ3AA8(qChIE25g, n1vNRFSd, hicDZW.yxejkub(n1vNRFSd.uYRSwDm()), hicDZW);
            case 3:
                return new GU39Hcg(qChIE25g, n1vNRFSd);
            case 4:
                return new LNd998w(qChIE25g, n1vNRFSd);
            case 5:
                return new XbU7b(qChIE25g, n1vNRFSd);
            case 6:
                return new HicDZW(qChIE25g, n1vNRFSd);
            default:
                j05nfv3.XbU7b.eLbhX59K("Unknown layer type " + n1vNRFSd.dUI84());
                return null;
        }
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        this.rjljd6i.set(0.0f, 0.0f, 0.0f, 0.0f);
        jAM6dcNA();
        this.yxejkub.set(matrix);
        if (z10) {
            List list = this.bsO5Vo;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.yxejkub.preConcat(((AAnYcst) this.bsO5Vo.get(size)).c1pvtY.osx7Pl0E());
                }
            } else {
                AAnYcst aAnYcst = this.n84TFkA9;
                if (aAnYcst != null) {
                    this.yxejkub.preConcat(aAnYcst.c1pvtY.osx7Pl0E());
                }
            }
        }
        this.yxejkub.preConcat(this.c1pvtY.osx7Pl0E());
    }

    public gvghbx0k.GU39Hcg bsO5Vo() {
        return this.rJCQt16.eszJ2B0a();
    }

    public BlurMaskFilter c1pvtY(float f10) {
        if (this.nyeBEo == f10) {
            return this.wtGiK9b;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.wtGiK9b = blurMaskFilter;
        this.nyeBEo = f10;
        return blurMaskFilter;
    }

    public void ceTXybVl(AAnYcst aAnYcst) {
        this.oyaOvpOs = aAnYcst;
    }

    public void d3penA(boolean z10) {
        if (z10 && this.eTQUrp == null) {
            this.eTQUrp = new w7alo.MY3jR();
        }
        this.mK94T = z10;
    }

    public JQAVH eImdmIyv() {
        return this.rJCQt16.zDWsfFRp();
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        AAnYcst aAnYcst = this.oyaOvpOs;
        if (aAnYcst != null) {
            h7sblt.N1vNRFSd n1vNRFSdEszJ2B0a = n1vNRFSd2.eszJ2B0a(aAnYcst.getName());
            if (n1vNRFSd.eLbhX59K(this.oyaOvpOs.getName(), i10)) {
                list.add(n1vNRFSdEszJ2B0a.rjljd6i(this.oyaOvpOs));
            }
            if (n1vNRFSd.oZ7qYn(getName(), i10)) {
                this.oyaOvpOs.egsKh(n1vNRFSd, n1vNRFSd.ivfTYNl(this.oyaOvpOs.getName(), i10) + i10, list, n1vNRFSdEszJ2B0a);
            }
        }
        if (n1vNRFSd.dUI84(getName(), i10)) {
            if (!"__container".equals(getName())) {
                n1vNRFSd2 = n1vNRFSd2.eszJ2B0a(getName());
                if (n1vNRFSd.eLbhX59K(getName(), i10)) {
                    list.add(n1vNRFSd2.rjljd6i(this));
                }
            }
            if (n1vNRFSd.oZ7qYn(getName(), i10)) {
                egsKh(n1vNRFSd, i10 + n1vNRFSd.ivfTYNl(getName(), i10), list, n1vNRFSd2);
            }
        }
    }

    public boolean eTQUrp() {
        bdf11f7.GU39Hcg gU39Hcg = this.jAM6dcNA;
        return (gU39Hcg == null || gU39Hcg.eszJ2B0a().isEmpty()) ? false : true;
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        this.c1pvtY.eLbhX59K(obj, rfq3aa8);
    }

    public void f4bPf(AAnYcst aAnYcst) {
        this.n84TFkA9 = aAnYcst;
    }

    public final void fk0tr(float f10) {
        this.mTWLV.fIz14cTt().uYRSwDm().eszJ2B0a(this.rJCQt16.zPJpxWz(), f10);
    }

    public final void gA0EO() {
        this.mTWLV.invalidateSelf();
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.rJCQt16.zPJpxWz();
    }

    @Override // f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        Canvas canvas2;
        Paint paint;
        Integer num;
        com.airbnb.lottie.N1vNRFSd.aXYSYCVY(this.uYRSwDm);
        if (!this.eImdmIyv || this.rJCQt16.eImdmIyv()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K(this.uYRSwDm);
            return;
        }
        jAM6dcNA();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#parentMatrix");
        }
        this.aXYSYCVY.reset();
        this.aXYSYCVY.set(matrix);
        for (int size = this.bsO5Vo.size() - 1; size >= 0; size--) {
            this.aXYSYCVY.preConcat(((AAnYcst) this.bsO5Vo.get(size)).c1pvtY.osx7Pl0E());
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#parentMatrix");
        }
        bdf11f7.MY3jR mY3jROZ7qYn = this.c1pvtY.oZ7qYn();
        int iIntValue = (int) ((((i10 / 255.0f) * ((mY3jROZ7qYn == null || (num = (Integer) mY3jROZ7qYn.oZ7qYn()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!nyeBEo() && !eTQUrp() && bsO5Vo() == gvghbx0k.GU39Hcg.NORMAL) {
            this.aXYSYCVY.preConcat(this.c1pvtY.osx7Pl0E());
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#drawLayer");
            }
            oyaOvpOs(canvas, this.aXYSYCVY, iIntValue);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#drawLayer");
            }
            fk0tr(com.airbnb.lottie.N1vNRFSd.eLbhX59K(this.uYRSwDm));
            return;
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#computeBounds");
        }
        aXYSYCVY(this.rjljd6i, this.aXYSYCVY, false);
        jdF33N(this.rjljd6i, matrix);
        this.aXYSYCVY.preConcat(this.c1pvtY.osx7Pl0E());
        wtGiK9b(this.rjljd6i, this.aXYSYCVY);
        this.zPJpxWz.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.eLbhX59K);
        if (!this.eLbhX59K.isIdentity()) {
            Matrix matrix2 = this.eLbhX59K;
            matrix2.invert(matrix2);
            this.eLbhX59K.mapRect(this.zPJpxWz);
        }
        if (!this.rjljd6i.intersect(this.zPJpxWz)) {
            this.rjljd6i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#computeBounds");
        }
        if (this.rjljd6i.width() < 1.0f || this.rjljd6i.height() < 1.0f) {
            canvas2 = canvas;
        } else {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#saveLayer");
            }
            this.zDWsfFRp.setAlpha(255);
            xg1i86h.XbU7b.aXYSYCVY(this.zDWsfFRp, bsO5Vo().toNativeBlendMode());
            Bv3FS.uYRSwDm(canvas, this.rjljd6i, this.zDWsfFRp);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#saveLayer");
            }
            if (bsO5Vo() != gvghbx0k.GU39Hcg.MULTIPLY) {
                rtsRj(canvas);
                canvas2 = canvas;
            } else {
                if (this.jdF33N == null) {
                    w7alo.MY3jR mY3jR = new w7alo.MY3jR();
                    this.jdF33N = mY3jR;
                    mY3jR.setColor(-1);
                }
                RectF rectF = this.rjljd6i;
                canvas2 = canvas;
                canvas2.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.jdF33N);
            }
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#drawLayer");
            }
            oyaOvpOs(canvas2, this.aXYSYCVY, iIntValue);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#drawLayer");
            }
            if (eTQUrp()) {
                yxejkub(canvas2, this.aXYSYCVY);
            }
            if (nyeBEo()) {
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#drawMatte");
                    com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#saveLayer");
                }
                Bv3FS.yxejkub(canvas2, this.rjljd6i, this.dUI84, 19);
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#saveLayer");
                }
                rtsRj(canvas2);
                this.oyaOvpOs.ivfTYNl(canvas2, matrix, iIntValue);
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#restoreLayer");
                }
                canvas2.restore();
                if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                    com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#restoreLayer");
                    com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#drawMatte");
                }
            }
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#restoreLayer");
            }
            canvas2.restore();
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#restoreLayer");
            }
        }
        if (this.mK94T && (paint = this.eTQUrp) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.eTQUrp.setColor(-251901);
            this.eTQUrp.setStrokeWidth(4.0f);
            canvas2.drawRect(this.rjljd6i, this.eTQUrp);
            this.eTQUrp.setStyle(Paint.Style.FILL);
            this.eTQUrp.setColor(1357638635);
            canvas2.drawRect(this.rjljd6i, this.eTQUrp);
        }
        fk0tr(com.airbnb.lottie.N1vNRFSd.eLbhX59K(this.uYRSwDm));
    }

    public final void jAM6dcNA() {
        if (this.bsO5Vo != null) {
            return;
        }
        if (this.n84TFkA9 == null) {
            this.bsO5Vo = Collections.EMPTY_LIST;
            return;
        }
        this.bsO5Vo = new ArrayList();
        for (AAnYcst aAnYcst = this.n84TFkA9; aAnYcst != null; aAnYcst = aAnYcst.n84TFkA9) {
            this.bsO5Vo.add(aAnYcst);
        }
    }

    public final void jdF33N(RectF rectF, Matrix matrix) {
        if (nyeBEo() && this.rJCQt16.rjljd6i() != N1vNRFSd.AAnYcst.INVERT) {
            this.q1ORKN.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.oyaOvpOs.aXYSYCVY(this.q1ORKN, matrix, true);
            if (rectF.intersect(this.q1ORKN)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public N1vNRFSd mK94T() {
        return this.rJCQt16;
    }

    public final void mTWLV(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR) {
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        canvas.drawPath(this.eszJ2B0a, this.osx7Pl0E);
    }

    public void myMyVU(float f10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress");
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress.transform");
        }
        this.c1pvtY.zPJpxWz(f10);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress.transform");
        }
        if (this.jAM6dcNA != null) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.jAM6dcNA.eszJ2B0a().size(); i10++) {
                ((bdf11f7.MY3jR) this.jAM6dcNA.eszJ2B0a().get(i10)).uYRSwDm(f10);
            }
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress.mask");
            }
        }
        if (this.rtsRj != null) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress.inout");
            }
            this.rtsRj.uYRSwDm(f10);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress.inout");
            }
        }
        if (this.oyaOvpOs != null) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress.matte");
            }
            this.oyaOvpOs.myMyVU(f10);
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress.matte");
            }
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("BaseLayer#setProgress.animations." + this.sMxPLer.size());
        }
        for (int i11 = 0; i11 < this.sMxPLer.size(); i11++) {
            ((bdf11f7.MY3jR) this.sMxPLer.get(i11)).uYRSwDm(f10);
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress.animations." + this.sMxPLer.size());
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("BaseLayer#setProgress");
        }
    }

    public boolean nyeBEo() {
        return this.oyaOvpOs != null;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        gA0EO();
    }

    public abstract void oyaOvpOs(Canvas canvas, Matrix matrix, int i10);

    public final void q1ORKN(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR, bdf11f7.MY3jR mY3jR2) {
        Bv3FS.uYRSwDm(canvas, this.rjljd6i, this.zDWsfFRp);
        canvas.drawRect(this.rjljd6i, this.zDWsfFRp);
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        this.zDWsfFRp.setAlpha((int) (((Integer) mY3jR2.oZ7qYn()).intValue() * 2.55f));
        canvas.drawPath(this.eszJ2B0a, this.osx7Pl0E);
        canvas.restore();
    }

    public final void qLLw0g(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR, bdf11f7.MY3jR mY3jR2) {
        Bv3FS.uYRSwDm(canvas, this.rjljd6i, this.ivfTYNl);
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        this.zDWsfFRp.setAlpha((int) (((Integer) mY3jR2.oZ7qYn()).intValue() * 2.55f));
        canvas.drawPath(this.eszJ2B0a, this.zDWsfFRp);
        canvas.restore();
    }

    public final boolean rJCQt16() {
        if (this.jAM6dcNA.eszJ2B0a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.jAM6dcNA.aXYSYCVY().size(); i10++) {
            if (((gvghbx0k.HicDZW) this.jAM6dcNA.aXYSYCVY().get(i10)).eszJ2B0a() != gvghbx0k.HicDZW.MY3jR.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public void rjljd6i(bdf11f7.MY3jR mY3jR) {
        if (mY3jR == null) {
            return;
        }
        this.sMxPLer.add(mY3jR);
    }

    public final void rtsRj(Canvas canvas) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#clearLayer");
        }
        RectF rectF = this.rjljd6i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.oZ7qYn);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#clearLayer");
        }
    }

    public gvghbx0k.MY3jR sMxPLer() {
        return this.rJCQt16.aXYSYCVY();
    }

    public final void sgXstV(boolean z10) {
        if (z10 != this.eImdmIyv) {
            this.eImdmIyv = z10;
            gA0EO();
        }
    }

    public final void uTIfLNK0(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR, bdf11f7.MY3jR mY3jR2) {
        Bv3FS.uYRSwDm(canvas, this.rjljd6i, this.ivfTYNl);
        canvas.drawRect(this.rjljd6i, this.zDWsfFRp);
        this.osx7Pl0E.setAlpha((int) (((Integer) mY3jR2.oZ7qYn()).intValue() * 2.55f));
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        canvas.drawPath(this.eszJ2B0a, this.osx7Pl0E);
        canvas.restore();
    }

    public final void uYRSwDm(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR, bdf11f7.MY3jR mY3jR2) {
        Bv3FS.uYRSwDm(canvas, this.rjljd6i, this.osx7Pl0E);
        canvas.drawRect(this.rjljd6i, this.zDWsfFRp);
        this.osx7Pl0E.setAlpha((int) (((Integer) mY3jR2.oZ7qYn()).intValue() * 2.55f));
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        canvas.drawPath(this.eszJ2B0a, this.osx7Pl0E);
        canvas.restore();
    }

    public final void wtGiK9b(RectF rectF, Matrix matrix) {
        this.qLLw0g.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (eTQUrp()) {
            int size = this.jAM6dcNA.aXYSYCVY().size();
            for (int i10 = 0; i10 < size; i10++) {
                gvghbx0k.HicDZW hicDZW = (gvghbx0k.HicDZW) this.jAM6dcNA.aXYSYCVY().get(i10);
                Path path = (Path) ((bdf11f7.MY3jR) this.jAM6dcNA.eszJ2B0a().get(i10)).oZ7qYn();
                if (path != null) {
                    this.eszJ2B0a.set(path);
                    this.eszJ2B0a.transform(matrix);
                    int i11 = MY3jR.aXYSYCVY[hicDZW.eszJ2B0a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && hicDZW.zDWsfFRp()) {
                        return;
                    }
                    this.eszJ2B0a.computeBounds(this.uTIfLNK0, false);
                    if (i10 == 0) {
                        this.qLLw0g.set(this.uTIfLNK0);
                    } else {
                        RectF rectF2 = this.qLLw0g;
                        rectF2.set(Math.min(rectF2.left, this.uTIfLNK0.left), Math.min(this.qLLw0g.top, this.uTIfLNK0.top), Math.max(this.qLLw0g.right, this.uTIfLNK0.right), Math.max(this.qLLw0g.bottom, this.uTIfLNK0.bottom));
                    }
                }
            }
            if (rectF.intersect(this.qLLw0g)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void ydGaB1bU() {
        if (this.rJCQt16.osx7Pl0E().isEmpty()) {
            sgXstV(true);
            return;
        }
        bdf11f7.LNd998w lNd998w = new bdf11f7.LNd998w(this.rJCQt16.osx7Pl0E());
        this.rtsRj = lNd998w;
        lNd998w.uTIfLNK0();
        this.rtsRj.eszJ2B0a(new bdf11f7.MY3jR.AAnYcst() { // from class: qj7xas.MY3jR
            @Override // bdf11f7.MY3jR.AAnYcst
            public final void osx7Pl0E() {
                AAnYcst aAnYcst = this.eszJ2B0a;
                aAnYcst.sgXstV(aAnYcst.rtsRj.rJCQt16() == 1.0f);
            }
        });
        sgXstV(((Float) this.rtsRj.oZ7qYn()).floatValue() == 1.0f);
        rjljd6i(this.rtsRj);
    }

    public final void yxejkub(Canvas canvas, Matrix matrix) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#saveLayer");
        }
        Bv3FS.yxejkub(canvas, this.rjljd6i, this.ivfTYNl, 19);
        if (Build.VERSION.SDK_INT < 28) {
            rtsRj(canvas);
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.jAM6dcNA.aXYSYCVY().size(); i10++) {
            gvghbx0k.HicDZW hicDZW = (gvghbx0k.HicDZW) this.jAM6dcNA.aXYSYCVY().get(i10);
            bdf11f7.MY3jR mY3jR = (bdf11f7.MY3jR) this.jAM6dcNA.eszJ2B0a().get(i10);
            bdf11f7.MY3jR mY3jR2 = (bdf11f7.MY3jR) this.jAM6dcNA.eLbhX59K().get(i10);
            int i11 = MY3jR.aXYSYCVY[hicDZW.eszJ2B0a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.zDWsfFRp.setColor(SFMiYa.QR_KEY_BLACK);
                        this.zDWsfFRp.setAlpha(255);
                        canvas.drawRect(this.rjljd6i, this.zDWsfFRp);
                    }
                    if (hicDZW.zDWsfFRp()) {
                        uYRSwDm(canvas, matrix, mY3jR, mY3jR2);
                    } else {
                        mTWLV(canvas, matrix, mY3jR);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (hicDZW.zDWsfFRp()) {
                            q1ORKN(canvas, matrix, mY3jR, mY3jR2);
                        } else {
                            zPJpxWz(canvas, matrix, mY3jR, mY3jR2);
                        }
                    }
                } else if (hicDZW.zDWsfFRp()) {
                    uTIfLNK0(canvas, matrix, mY3jR, mY3jR2);
                } else {
                    qLLw0g(canvas, matrix, mY3jR, mY3jR2);
                }
            } else if (rJCQt16()) {
                this.zDWsfFRp.setAlpha(255);
                canvas.drawRect(this.rjljd6i, this.zDWsfFRp);
            }
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Layer#restoreLayer");
        }
        canvas.restore();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Layer#restoreLayer");
        }
    }

    public void z3luKc(bdf11f7.MY3jR mY3jR) {
        this.sMxPLer.remove(mY3jR);
    }

    public final void zPJpxWz(Canvas canvas, Matrix matrix, bdf11f7.MY3jR mY3jR, bdf11f7.MY3jR mY3jR2) {
        this.eszJ2B0a.set((Path) mY3jR.oZ7qYn());
        this.eszJ2B0a.transform(matrix);
        this.zDWsfFRp.setAlpha((int) (((Integer) mY3jR2.oZ7qYn()).intValue() * 2.55f));
        canvas.drawPath(this.eszJ2B0a, this.zDWsfFRp);
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
    }

    public void egsKh(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
    }
}
