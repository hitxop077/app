package bdf11f7;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements bdf11f7.MY3jR.AAnYcst {
    public final bdf11f7.MY3jR.AAnYcst aXYSYCVY;
    public final LNd998w dUI84;
    public final bdf11f7.MY3jR eLbhX59K;
    public final qj7xas.AAnYcst eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final LNd998w osx7Pl0E;
    public final LNd998w zDWsfFRp;
    public float oZ7qYn = Float.NaN;
    public float rjljd6i = Float.NaN;
    public float zPJpxWz = Float.NaN;
    public int qLLw0g = 0;
    public final float[] q1ORKN = new float[9];

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends j87p84j.RFQ3AA8 {
        public final /* synthetic */ j87p84j.RFQ3AA8 zDWsfFRp;

        public MY3jR(j87p84j.RFQ3AA8 rfq3aa8) {
            this.zDWsfFRp = rfq3aa8;
        }

        @Override // j87p84j.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public Float eszJ2B0a(j87p84j.AAnYcst aAnYcst) {
            Float f10 = (Float) this.zDWsfFRp.eszJ2B0a(aAnYcst);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public RFQ3AA8(bdf11f7.MY3jR.AAnYcst aAnYcst, qj7xas.AAnYcst aAnYcst2, hkpzcs0s.JQAVH jqavh) {
        this.aXYSYCVY = aAnYcst;
        this.eszJ2B0a = aAnYcst2;
        bdf11f7.MY3jR mY3jREszJ2B0a = jqavh.eszJ2B0a().eszJ2B0a();
        this.eLbhX59K = mY3jREszJ2B0a;
        mY3jREszJ2B0a.eszJ2B0a(this);
        aAnYcst2.rjljd6i(mY3jREszJ2B0a);
        LNd998w lNd998wEszJ2B0a = jqavh.zDWsfFRp().eszJ2B0a();
        this.zDWsfFRp = lNd998wEszJ2B0a;
        lNd998wEszJ2B0a.eszJ2B0a(this);
        aAnYcst2.rjljd6i(lNd998wEszJ2B0a);
        LNd998w lNd998wEszJ2B0a2 = jqavh.aXYSYCVY().eszJ2B0a();
        this.ivfTYNl = lNd998wEszJ2B0a2;
        lNd998wEszJ2B0a2.eszJ2B0a(this);
        aAnYcst2.rjljd6i(lNd998wEszJ2B0a2);
        LNd998w lNd998wEszJ2B0a3 = jqavh.eLbhX59K().eszJ2B0a();
        this.osx7Pl0E = lNd998wEszJ2B0a3;
        lNd998wEszJ2B0a3.eszJ2B0a(this);
        aAnYcst2.rjljd6i(lNd998wEszJ2B0a3);
        LNd998w lNd998wEszJ2B0a4 = jqavh.ivfTYNl().eszJ2B0a();
        this.dUI84 = lNd998wEszJ2B0a4;
        lNd998wEszJ2B0a4.eszJ2B0a(this);
        aAnYcst2.rjljd6i(lNd998wEszJ2B0a4);
    }

    public void aXYSYCVY(j87p84j.RFQ3AA8 rfq3aa8) {
        this.eLbhX59K.yxejkub(rfq3aa8);
    }

    public void dUI84(j87p84j.RFQ3AA8 rfq3aa8) {
        this.dUI84.yxejkub(rfq3aa8);
    }

    public void eLbhX59K(j87p84j.RFQ3AA8 rfq3aa8) {
        this.ivfTYNl.yxejkub(rfq3aa8);
    }

    public void eszJ2B0a(Paint paint, Matrix matrix, int i10) {
        float fRJCQt16 = this.ivfTYNl.rJCQt16() * 0.017453292f;
        float fFloatValue = ((Float) this.osx7Pl0E.oZ7qYn()).floatValue();
        double d10 = fRJCQt16;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        this.eszJ2B0a.c1pvtY.osx7Pl0E().getValues(this.q1ORKN);
        float[] fArr = this.q1ORKN;
        float f10 = fArr[0];
        float f11 = fArr[4];
        matrix.getValues(fArr);
        float[] fArr2 = this.q1ORKN;
        float f12 = fArr2[0] / f10;
        float f13 = fSin * f12;
        float f14 = fCos * (fArr2[4] / f11);
        int iIntValue = ((Integer) this.eLbhX59K.oZ7qYn()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.zDWsfFRp.oZ7qYn()).floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        float fMax = Math.max(((Float) this.dUI84.oZ7qYn()).floatValue() * f12 * 0.33f, Float.MIN_VALUE);
        if (this.oZ7qYn == fMax && this.rjljd6i == f13 && this.zPJpxWz == f14 && this.qLLw0g == iArgb) {
            return;
        }
        this.oZ7qYn = fMax;
        this.rjljd6i = f13;
        this.zPJpxWz = f14;
        this.qLLw0g = iArgb;
        paint.setShadowLayer(fMax, f13, f14, iArgb);
    }

    public void ivfTYNl(j87p84j.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            this.zDWsfFRp.yxejkub(null);
        } else {
            this.zDWsfFRp.yxejkub(new MY3jR(rfq3aa8));
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.aXYSYCVY.osx7Pl0E();
    }

    public void zDWsfFRp(j87p84j.RFQ3AA8 rfq3aa8) {
        this.osx7Pl0E.yxejkub(rfq3aa8);
    }
}
