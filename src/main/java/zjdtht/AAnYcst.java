package zjdtht;

import androidx.collection.AL02fFI;
import fxz8mb.VVpVRy;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final float[] aXYSYCVY;
    public static volatile AL02fFI eLbhX59K;
    public static final AAnYcst eszJ2B0a;
    public static final int ivfTYNl;
    public static final Object[] zDWsfFRp;

    static {
        AAnYcst aAnYcst = new AAnYcst();
        eszJ2B0a = aAnYcst;
        aXYSYCVY = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        eLbhX59K = new AL02fFI(0, 1, null);
        Object[] objArr = new Object[0];
        zDWsfFRp = objArr;
        synchronized (objArr) {
            aAnYcst.oZ7qYn(eLbhX59K, 1.15f, new RFQ3AA8(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            aAnYcst.oZ7qYn(eLbhX59K, 1.3f, new RFQ3AA8(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            aAnYcst.oZ7qYn(eLbhX59K, 1.5f, new RFQ3AA8(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            aAnYcst.oZ7qYn(eLbhX59K, 1.8f, new RFQ3AA8(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            aAnYcst.oZ7qYn(eLbhX59K, 2.0f, new RFQ3AA8(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.INSTANCE;
        }
        if (!(aAnYcst.ivfTYNl(eLbhX59K.uTIfLNK0(0)) - 0.01f > 1.03f)) {
            VVpVRy.aXYSYCVY("You should only apply non-linear scaling to font scales > 1");
        }
        ivfTYNl = 8;
    }

    public final MY3jR aXYSYCVY(float f10) {
        MY3jR rfq3aa8;
        if (!osx7Pl0E(f10)) {
            return null;
        }
        MY3jR mY3jRELbhX59K = eszJ2B0a.eLbhX59K(f10);
        if (mY3jRELbhX59K != null) {
            return mY3jRELbhX59K;
        }
        int iOZ7qYn = eLbhX59K.oZ7qYn(zDWsfFRp(f10));
        if (iOZ7qYn >= 0) {
            return (MY3jR) eLbhX59K.rtsRj(iOZ7qYn);
        }
        int i10 = -(iOZ7qYn + 1);
        int i11 = i10 - 1;
        float fIvfTYNl = 1.0f;
        if (i10 >= eLbhX59K.jAM6dcNA()) {
            RFQ3AA8 rfq3aa9 = new RFQ3AA8(new float[]{1.0f}, new float[]{f10});
            dUI84(f10, rfq3aa9);
            return rfq3aa9;
        }
        if (i11 < 0) {
            float[] fArr = aXYSYCVY;
            rfq3aa8 = new RFQ3AA8(fArr, fArr);
        } else {
            fIvfTYNl = ivfTYNl(eLbhX59K.uTIfLNK0(i11));
            rfq3aa8 = (MY3jR) eLbhX59K.rtsRj(i11);
        }
        MY3jR mY3jREszJ2B0a = eszJ2B0a(rfq3aa8, (MY3jR) eLbhX59K.rtsRj(i10), LNd998w.eszJ2B0a.eszJ2B0a(0.0f, 1.0f, fIvfTYNl, ivfTYNl(eLbhX59K.uTIfLNK0(i10)), f10));
        dUI84(f10, mY3jREszJ2B0a);
        return mY3jREszJ2B0a;
    }

    public final void dUI84(float f10, MY3jR mY3jR) {
        synchronized (zDWsfFRp) {
            AL02fFI aL02fFIClone = eLbhX59K.clone();
            eszJ2B0a.oZ7qYn(aL02fFIClone, f10, mY3jR);
            eLbhX59K = aL02fFIClone;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final MY3jR eLbhX59K(float f10) {
        return (MY3jR) eLbhX59K.ivfTYNl(zDWsfFRp(f10));
    }

    public final MY3jR eszJ2B0a(MY3jR mY3jR, MY3jR mY3jR2, float f10) {
        float[] fArr = aXYSYCVY;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f11 = aXYSYCVY[i10];
            fArr2[i10] = LNd998w.eszJ2B0a.aXYSYCVY(mY3jR.aXYSYCVY(f11), mY3jR2.aXYSYCVY(f11), f10);
        }
        return new RFQ3AA8(aXYSYCVY, fArr2);
    }

    public final float ivfTYNl(int i10) {
        return i10 / 100.0f;
    }

    public final void oZ7qYn(AL02fFI aL02fFI, float f10, MY3jR mY3jR) {
        aL02fFI.uYRSwDm(zDWsfFRp(f10), mY3jR);
    }

    public final boolean osx7Pl0E(float f10) {
        return f10 >= 1.03f;
    }

    public final int zDWsfFRp(float f10) {
        return (int) (f10 * 100.0f);
    }
}
