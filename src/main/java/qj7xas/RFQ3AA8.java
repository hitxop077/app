package qj7xas;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.Jg4Z0Io9;
import bdf11f7.Gyx10a;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import j05nfv3.Bv3FS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends AAnYcst {
    public final Paint ceTXybVl;
    public Boolean d3penA;
    public final RectF egsKh;
    public Boolean f4bPf;
    public final List fk0tr;
    public bdf11f7.MY3jR gA0EO;
    public float myMyVU;
    public boolean sgXstV;
    public final RectF z3luKc;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[N1vNRFSd.AAnYcst.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[N1vNRFSd.AAnYcst.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public RFQ3AA8(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd, List list, com.airbnb.lottie.HicDZW hicDZW) {
        int i10;
        AAnYcst aAnYcst;
        super(qChIE25g, n1vNRFSd);
        this.fk0tr = new ArrayList();
        this.z3luKc = new RectF();
        this.egsKh = new RectF();
        this.ceTXybVl = new Paint();
        this.sgXstV = true;
        ue0wz.AAnYcst aAnYcstBsO5Vo = n1vNRFSd.bsO5Vo();
        if (aAnYcstBsO5Vo != null) {
            bdf11f7.LNd998w lNd998wEszJ2B0a = aAnYcstBsO5Vo.eszJ2B0a();
            this.gA0EO = lNd998wEszJ2B0a;
            rjljd6i(lNd998wEszJ2B0a);
            this.gA0EO.eszJ2B0a(this);
        } else {
            this.gA0EO = null;
        }
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(hicDZW.qLLw0g().size());
        int size = list.size() - 1;
        AAnYcst aAnYcst2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) list.get(size);
            AAnYcst aAnYcstN84TFkA9 = AAnYcst.n84TFkA9(this, n1vNRFSd2, qChIE25g, hicDZW);
            if (aAnYcstN84TFkA9 != null) {
                jg4Z0Io9.rjljd6i(aAnYcstN84TFkA9.mK94T().ivfTYNl(), aAnYcstN84TFkA9);
                if (aAnYcst2 != null) {
                    aAnYcst2.ceTXybVl(aAnYcstN84TFkA9);
                    aAnYcst2 = null;
                } else {
                    this.fk0tr.add(0, aAnYcstN84TFkA9);
                    int i11 = MY3jR.eszJ2B0a[n1vNRFSd2.rjljd6i().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        aAnYcst2 = aAnYcstN84TFkA9;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < jg4Z0Io9.mTWLV(); i10++) {
            AAnYcst aAnYcst3 = (AAnYcst) jg4Z0Io9.zDWsfFRp(jg4Z0Io9.oZ7qYn(i10));
            if (aAnYcst3 != null && (aAnYcst = (AAnYcst) jg4Z0Io9.zDWsfFRp(aAnYcst3.mK94T().qLLw0g())) != null) {
                aAnYcst3.f4bPf(aAnYcst);
            }
        }
    }

    public float aNB31q() {
        return this.myMyVU;
    }

    @Override // qj7xas.AAnYcst, f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        super.aXYSYCVY(rectF, matrix, z10);
        for (int size = this.fk0tr.size() - 1; size >= 0; size--) {
            this.z3luKc.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((AAnYcst) this.fk0tr.get(size)).aXYSYCVY(this.z3luKc, this.yxejkub, true);
            rectF.union(this.z3luKc);
        }
    }

    @Override // qj7xas.AAnYcst
    public void d3penA(boolean z10) {
        super.d3penA(z10);
        Iterator it2 = this.fk0tr.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).d3penA(z10);
        }
    }

    @Override // qj7xas.AAnYcst
    public void egsKh(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        for (int i11 = 0; i11 < this.fk0tr.size(); i11++) {
            ((AAnYcst) this.fk0tr.get(i11)).eLbhX59K(n1vNRFSd, i10, list, n1vNRFSd2);
        }
    }

    @Override // qj7xas.AAnYcst, h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        super.eszJ2B0a(obj, rfq3aa8);
        if (obj == FsJiNjAN.gA0EO) {
            if (rfq3aa8 == null) {
                bdf11f7.MY3jR mY3jR = this.gA0EO;
                if (mY3jR != null) {
                    mY3jR.yxejkub(null);
                    return;
                }
                return;
            }
            Gyx10a gyx10a = new Gyx10a(rfq3aa8);
            this.gA0EO = gyx10a;
            gyx10a.eszJ2B0a(this);
            rjljd6i(this.gA0EO);
        }
    }

    public boolean fIz14cTt() {
        if (this.f4bPf == null) {
            for (int size = this.fk0tr.size() - 1; size >= 0; size--) {
                AAnYcst aAnYcst = (AAnYcst) this.fk0tr.get(size);
                if (aAnYcst instanceof W7Cnq5) {
                    if (aAnYcst.eTQUrp()) {
                        this.f4bPf = Boolean.TRUE;
                        return true;
                    }
                } else if ((aAnYcst instanceof RFQ3AA8) && ((RFQ3AA8) aAnYcst).fIz14cTt()) {
                    this.f4bPf = Boolean.TRUE;
                    return true;
                }
            }
            this.f4bPf = Boolean.FALSE;
        }
        return this.f4bPf.booleanValue();
    }

    public void m7KrVcu(boolean z10) {
        this.sgXstV = z10;
    }

    @Override // qj7xas.AAnYcst
    public void myMyVU(float f10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("CompositionLayer#setProgress");
        }
        this.myMyVU = f10;
        super.myMyVU(f10);
        if (this.gA0EO != null) {
            f10 = ((((Float) this.gA0EO.oZ7qYn()).floatValue() * this.rJCQt16.eLbhX59K().rjljd6i()) - this.rJCQt16.eLbhX59K().mTWLV()) / (this.mTWLV.fIz14cTt().ivfTYNl() + 0.01f);
        }
        if (this.gA0EO == null) {
            f10 -= this.rJCQt16.rtsRj();
        }
        if (this.rJCQt16.sMxPLer() != 0.0f && !"__container".equals(this.rJCQt16.zPJpxWz())) {
            f10 /= this.rJCQt16.sMxPLer();
        }
        for (int size = this.fk0tr.size() - 1; size >= 0; size--) {
            ((AAnYcst) this.fk0tr.get(size)).myMyVU(f10);
        }
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("CompositionLayer#setProgress");
        }
    }

    @Override // qj7xas.AAnYcst
    public void oyaOvpOs(Canvas canvas, Matrix matrix, int i10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("CompositionLayer#draw");
        }
        this.egsKh.set(0.0f, 0.0f, this.rJCQt16.uTIfLNK0(), this.rJCQt16.q1ORKN());
        matrix.mapRect(this.egsKh);
        boolean z10 = this.mTWLV.ajI4U() && this.fk0tr.size() > 1 && i10 != 255;
        if (z10) {
            this.ceTXybVl.setAlpha(i10);
            Bv3FS.uYRSwDm(canvas, this.egsKh, this.ceTXybVl);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.fk0tr.size() - 1; size >= 0; size--) {
            if (((this.sgXstV || !"__container".equals(this.rJCQt16.zPJpxWz())) && !this.egsKh.isEmpty()) ? canvas.clipRect(this.egsKh) : true) {
                ((AAnYcst) this.fk0tr.get(size)).ivfTYNl(canvas, matrix, i10);
            }
        }
        canvas.restore();
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("CompositionLayer#draw");
        }
    }

    public boolean sVizei() {
        if (this.d3penA == null) {
            if (nyeBEo()) {
                this.d3penA = Boolean.TRUE;
                return true;
            }
            for (int size = this.fk0tr.size() - 1; size >= 0; size--) {
                if (((AAnYcst) this.fk0tr.get(size)).nyeBEo()) {
                    this.d3penA = Boolean.TRUE;
                    return true;
                }
            }
            this.d3penA = Boolean.FALSE;
        }
        return this.d3penA.booleanValue();
    }
}
