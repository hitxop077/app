package hkpzcs0s;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.AL02fFI;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AXWzg4r {
    public static AL02fFI aXYSYCVY;
    public static final Interpolator eszJ2B0a = new LinearInterpolator();
    public static vl88n6.RFQ3AA8.MY3jR eLbhX59K = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("t", "s", "e", "o", "i", "h", "to", "ti");
    public static vl88n6.RFQ3AA8.MY3jR zDWsfFRp = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("x", "y");

    public static Interpolator aXYSYCVY(PointF pointF, PointF pointF2) {
        Interpolator interpolatorEszJ2B0a;
        pointF.x = j05nfv3.Lx1jI.aXYSYCVY(pointF.x, -1.0f, 1.0f);
        pointF.y = j05nfv3.Lx1jI.aXYSYCVY(pointF.y, -100.0f, 100.0f);
        pointF2.x = j05nfv3.Lx1jI.aXYSYCVY(pointF2.x, -1.0f, 1.0f);
        float fAXYSYCVY = j05nfv3.Lx1jI.aXYSYCVY(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fAXYSYCVY;
        int iRjljd6i = j05nfv3.Bv3FS.rjljd6i(pointF.x, pointF.y, pointF2.x, fAXYSYCVY);
        WeakReference weakReferenceEszJ2B0a = com.airbnb.lottie.N1vNRFSd.ivfTYNl() ? null : eszJ2B0a(iRjljd6i);
        Interpolator interpolator = weakReferenceEszJ2B0a != null ? (Interpolator) weakReferenceEszJ2B0a.get() : null;
        if (weakReferenceEszJ2B0a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorEszJ2B0a = t3ijkgqf.MY3jR.eszJ2B0a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorEszJ2B0a = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? t3ijkgqf.MY3jR.eszJ2B0a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!com.airbnb.lottie.N1vNRFSd.ivfTYNl()) {
            try {
                oZ7qYn(iRjljd6i, new WeakReference(interpolatorEszJ2B0a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorEszJ2B0a;
    }

    public static AL02fFI dUI84() {
        if (aXYSYCVY == null) {
            aXYSYCVY = new AL02fFI();
        }
        return aXYSYCVY;
    }

    public static j87p84j.MY3jR eLbhX59K(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW, float f10, UvR31Td uvR31Td, boolean z10, boolean z11) {
        if (z10 && z11) {
            return ivfTYNl(hicDZW, rfq3aa8, f10, uvR31Td);
        }
        return z10 ? zDWsfFRp(hicDZW, rfq3aa8, f10, uvR31Td) : osx7Pl0E(rfq3aa8, f10, uvR31Td);
    }

    public static WeakReference eszJ2B0a(int i10) {
        WeakReference weakReference;
        synchronized (AXWzg4r.class) {
            weakReference = (WeakReference) dUI84().ivfTYNl(i10);
        }
        return weakReference;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    public static j87p84j.MY3jR ivfTYNl(com.airbnb.lottie.HicDZW hicDZW, vl88n6.RFQ3AA8 rfq3aa8, float f10, UvR31Td uvR31Td) {
        Interpolator interpolatorAXYSYCVY;
        Interpolator interpolatorAXYSYCVY2;
        Interpolator interpolatorAXYSYCVY3;
        Object obj;
        Interpolator interpolator;
        PointF pointF;
        j87p84j.MY3jR mY3jR;
        PointF pointF2;
        boolean z10;
        float f11;
        rfq3aa8.osx7Pl0E();
        boolean z11 = false;
        PointF pointFIvfTYNl = null;
        PointF pointFIvfTYNl2 = null;
        PointF pointF3 = null;
        Object objEszJ2B0a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFIvfTYNl3 = null;
        PointF pointFIvfTYNl4 = null;
        float fQLLw0g = 0.0f;
        Object objEszJ2B0a2 = null;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(eLbhX59K)) {
                case 0:
                    fQLLw0g = (float) rfq3aa8.qLLw0g();
                    break;
                case 1:
                    objEszJ2B0a = uvR31Td.eszJ2B0a(rfq3aa8, f10);
                    break;
                case 2:
                    objEszJ2B0a2 = uvR31Td.eszJ2B0a(rfq3aa8, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_OBJECT) {
                        rfq3aa8.osx7Pl0E();
                        float fQLLw0g2 = 0.0f;
                        float fQLLw0g3 = 0.0f;
                        float fQLLw0g4 = 0.0f;
                        float fQLLw0g5 = 0.0f;
                        while (rfq3aa8.rjljd6i()) {
                            int iRtsRj = rfq3aa8.rtsRj(zDWsfFRp);
                            if (iRtsRj == 0) {
                                pointF2 = pointF5;
                                vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt16 = rfq3aa8.rJCQt16();
                                vl88n6.RFQ3AA8.AAnYcst aAnYcst = vl88n6.RFQ3AA8.AAnYcst.NUMBER;
                                if (aAnYcstRJCQt16 == aAnYcst) {
                                    fQLLw0g4 = (float) rfq3aa8.qLLw0g();
                                    fQLLw0g2 = fQLLw0g4;
                                } else {
                                    rfq3aa8.ivfTYNl();
                                    fQLLw0g2 = (float) rfq3aa8.qLLw0g();
                                    fQLLw0g4 = rfq3aa8.rJCQt16() == aAnYcst ? (float) rfq3aa8.qLLw0g() : fQLLw0g2;
                                    rfq3aa8.dUI84();
                                }
                            } else if (iRtsRj != 1) {
                                rfq3aa8.n84TFkA9();
                            } else {
                                vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt17 = rfq3aa8.rJCQt16();
                                vl88n6.RFQ3AA8.AAnYcst aAnYcst2 = vl88n6.RFQ3AA8.AAnYcst.NUMBER;
                                if (aAnYcstRJCQt17 == aAnYcst2) {
                                    pointF2 = pointF5;
                                    fQLLw0g5 = (float) rfq3aa8.qLLw0g();
                                    fQLLw0g3 = fQLLw0g5;
                                } else {
                                    pointF2 = pointF5;
                                    rfq3aa8.ivfTYNl();
                                    fQLLw0g3 = (float) rfq3aa8.qLLw0g();
                                    fQLLw0g5 = rfq3aa8.rJCQt16() == aAnYcst2 ? (float) rfq3aa8.qLLw0g() : fQLLw0g3;
                                    rfq3aa8.dUI84();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fQLLw0g2, fQLLw0g3);
                        pointF4 = new PointF(fQLLw0g4, fQLLw0g5);
                        rfq3aa8.oZ7qYn();
                    } else {
                        pointFIvfTYNl = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (rfq3aa8.rJCQt16() != vl88n6.RFQ3AA8.AAnYcst.BEGIN_OBJECT) {
                        pointFIvfTYNl2 = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    } else {
                        rfq3aa8.osx7Pl0E();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fQLLw0g6 = 0.0f;
                        float fQLLw0g7 = 0.0f;
                        while (rfq3aa8.rjljd6i()) {
                            int iRtsRj2 = rfq3aa8.rtsRj(zDWsfFRp);
                            if (iRtsRj2 != 0) {
                                z10 = z11;
                                if (iRtsRj2 != 1) {
                                    rfq3aa8.n84TFkA9();
                                } else {
                                    vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt18 = rfq3aa8.rJCQt16();
                                    vl88n6.RFQ3AA8.AAnYcst aAnYcst3 = vl88n6.RFQ3AA8.AAnYcst.NUMBER;
                                    if (aAnYcstRJCQt18 == aAnYcst3) {
                                        fQLLw0g7 = (float) rfq3aa8.qLLw0g();
                                        f13 = fQLLw0g7;
                                    } else {
                                        rfq3aa8.ivfTYNl();
                                        PointF pointF7 = pointFIvfTYNl3;
                                        float fQLLw0g8 = (float) rfq3aa8.qLLw0g();
                                        fQLLw0g7 = rfq3aa8.rJCQt16() == aAnYcst3 ? (float) rfq3aa8.qLLw0g() : fQLLw0g8;
                                        rfq3aa8.dUI84();
                                        pointFIvfTYNl3 = pointF7;
                                        f13 = fQLLw0g8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF8 = pointFIvfTYNl3;
                                vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt19 = rfq3aa8.rJCQt16();
                                vl88n6.RFQ3AA8.AAnYcst aAnYcst4 = vl88n6.RFQ3AA8.AAnYcst.NUMBER;
                                if (aAnYcstRJCQt19 == aAnYcst4) {
                                    pointFIvfTYNl3 = pointF8;
                                    fQLLw0g6 = (float) rfq3aa8.qLLw0g();
                                    f12 = fQLLw0g6;
                                } else {
                                    pointFIvfTYNl3 = pointF8;
                                    rfq3aa8.ivfTYNl();
                                    float fQLLw0g9 = (float) rfq3aa8.qLLw0g();
                                    if (rfq3aa8.rJCQt16() == aAnYcst4) {
                                        f11 = fQLLw0g9;
                                        fQLLw0g6 = (float) rfq3aa8.qLLw0g();
                                    } else {
                                        f11 = fQLLw0g9;
                                        fQLLw0g6 = f11;
                                    }
                                    rfq3aa8.dUI84();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF9 = new PointF(f12, f13);
                        PointF pointF10 = new PointF(fQLLw0g6, fQLLw0g7);
                        rfq3aa8.oZ7qYn();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z11 = rfq3aa8.q1ORKN() == 1;
                    break;
                case 6:
                    pointFIvfTYNl3 = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    break;
                case 7:
                    pointFIvfTYNl4 = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    break;
                default:
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF11 = pointF5;
        rfq3aa8.oZ7qYn();
        if (z13) {
            interpolator = eszJ2B0a;
            obj = objEszJ2B0a;
        } else {
            if (pointFIvfTYNl == null || pointFIvfTYNl2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorAXYSYCVY = eszJ2B0a;
                } else {
                    interpolatorAXYSYCVY2 = aXYSYCVY(pointF3, pointF11);
                    interpolatorAXYSYCVY3 = aXYSYCVY(pointF4, pointF6);
                    obj = objEszJ2B0a2;
                    interpolator = null;
                }
                if (interpolatorAXYSYCVY2 != null || interpolatorAXYSYCVY3 == null) {
                    pointF = pointFIvfTYNl4;
                    mY3jR = new j87p84j.MY3jR(hicDZW, objEszJ2B0a, obj, interpolator, fQLLw0g, null);
                } else {
                    pointF = pointFIvfTYNl4;
                    mY3jR = new j87p84j.MY3jR(hicDZW, objEszJ2B0a, obj, interpolatorAXYSYCVY2, interpolatorAXYSYCVY3, fQLLw0g, null);
                }
                mY3jR.yxejkub = pointFIvfTYNl3;
                mY3jR.mTWLV = pointF;
                return mY3jR;
            }
            interpolatorAXYSYCVY = aXYSYCVY(pointFIvfTYNl, pointFIvfTYNl2);
            interpolator = interpolatorAXYSYCVY;
            obj = objEszJ2B0a2;
        }
        interpolatorAXYSYCVY2 = null;
        interpolatorAXYSYCVY3 = null;
        if (interpolatorAXYSYCVY2 != null) {
            pointF = pointFIvfTYNl4;
            mY3jR = new j87p84j.MY3jR(hicDZW, objEszJ2B0a, obj, interpolator, fQLLw0g, null);
        } else {
            pointF = pointFIvfTYNl4;
            mY3jR = new j87p84j.MY3jR(hicDZW, objEszJ2B0a, obj, interpolator, fQLLw0g, null);
        }
        mY3jR.yxejkub = pointFIvfTYNl3;
        mY3jR.mTWLV = pointF;
        return mY3jR;
    }

    public static void oZ7qYn(int i10, WeakReference weakReference) {
        synchronized (AXWzg4r.class) {
            aXYSYCVY.uYRSwDm(i10, weakReference);
        }
    }

    public static j87p84j.MY3jR osx7Pl0E(vl88n6.RFQ3AA8 rfq3aa8, float f10, UvR31Td uvR31Td) {
        return new j87p84j.MY3jR(uvR31Td.eszJ2B0a(rfq3aa8, f10));
    }

    public static j87p84j.MY3jR zDWsfFRp(com.airbnb.lottie.HicDZW hicDZW, vl88n6.RFQ3AA8 rfq3aa8, float f10, UvR31Td uvR31Td) {
        Interpolator interpolatorAXYSYCVY;
        Object obj;
        rfq3aa8.osx7Pl0E();
        PointF pointFIvfTYNl = null;
        Object objEszJ2B0a = null;
        Object objEszJ2B0a2 = null;
        PointF pointFIvfTYNl2 = null;
        PointF pointFIvfTYNl3 = null;
        float fQLLw0g = 0.0f;
        boolean z10 = false;
        PointF pointFIvfTYNl4 = null;
        while (rfq3aa8.rjljd6i()) {
            switch (rfq3aa8.rtsRj(eLbhX59K)) {
                case 0:
                    fQLLw0g = (float) rfq3aa8.qLLw0g();
                    break;
                case 1:
                    objEszJ2B0a2 = uvR31Td.eszJ2B0a(rfq3aa8, f10);
                    break;
                case 2:
                    objEszJ2B0a = uvR31Td.eszJ2B0a(rfq3aa8, f10);
                    break;
                case 3:
                    pointFIvfTYNl = O5Z56VT6.ivfTYNl(rfq3aa8, 1.0f);
                    break;
                case 4:
                    pointFIvfTYNl4 = O5Z56VT6.ivfTYNl(rfq3aa8, 1.0f);
                    break;
                case 5:
                    z10 = rfq3aa8.q1ORKN() == 1;
                    break;
                case 6:
                    pointFIvfTYNl2 = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    break;
                case 7:
                    pointFIvfTYNl3 = O5Z56VT6.ivfTYNl(rfq3aa8, f10);
                    break;
                default:
                    rfq3aa8.n84TFkA9();
                    break;
            }
        }
        rfq3aa8.oZ7qYn();
        if (z10) {
            interpolatorAXYSYCVY = eszJ2B0a;
            obj = objEszJ2B0a2;
        } else {
            interpolatorAXYSYCVY = (pointFIvfTYNl == null || pointFIvfTYNl4 == null) ? eszJ2B0a : aXYSYCVY(pointFIvfTYNl, pointFIvfTYNl4);
            obj = objEszJ2B0a;
        }
        j87p84j.MY3jR mY3jR = new j87p84j.MY3jR(hicDZW, objEszJ2B0a2, obj, interpolatorAXYSYCVY, fQLLw0g, null);
        mY3jR.yxejkub = pointFIvfTYNl2;
        mY3jR.mTWLV = pointFIvfTYNl3;
        return mY3jR;
    }
}
