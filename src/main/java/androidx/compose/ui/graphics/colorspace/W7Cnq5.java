package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public static final float[] aXYSYCVY;
    public static final H8UuVVi bsO5Vo;
    public static final RFQ3AA8[] c1pvtY;
    public static final H8UuVVi dUI84;
    public static final float[] eLbhX59K;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final LksRT6 ivfTYNl;
    public static final H8UuVVi jAM6dcNA;
    public static final H8UuVVi mTWLV;
    public static final RFQ3AA8 n84TFkA9;
    public static final H8UuVVi oZ7qYn;
    public static final H8UuVVi osx7Pl0E;
    public static final RFQ3AA8 oyaOvpOs;
    public static final H8UuVVi q1ORKN;
    public static final H8UuVVi qLLw0g;
    public static final H8UuVVi rJCQt16;
    public static final H8UuVVi rjljd6i;
    public static final H8UuVVi rtsRj;
    public static final RFQ3AA8 sMxPLer;
    public static final H8UuVVi uTIfLNK0;
    public static final H8UuVVi uYRSwDm;
    public static final H8UuVVi yxejkub;
    public static final LksRT6 zDWsfFRp;
    public static final H8UuVVi zPJpxWz;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        aXYSYCVY = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        eLbhX59K = fArr2;
        LksRT6 lksRT6 = new LksRT6(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        zDWsfFRp = lksRT6;
        LksRT6 lksRT7 = new LksRT6(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        ivfTYNl = lksRT7;
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        H8UuVVi h8UuVVi = new H8UuVVi("sRGB IEC61966-2.1", fArr, lx1jI.ivfTYNl(), lksRT6, 0);
        osx7Pl0E = h8UuVVi;
        H8UuVVi h8UuVVi2 = new H8UuVVi("sRGB IEC61966-2.1 (Linear)", fArr, lx1jI.ivfTYNl(), 1.0d, 0.0f, 1.0f, 1);
        dUI84 = h8UuVVi2;
        H8UuVVi h8UuVVi3 = new H8UuVVi("scRGB-nl IEC 61966-2-2:2003", fArr, lx1jI.ivfTYNl(), null, new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.N1vNRFSd
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return W7Cnq5.eLbhX59K(d10);
            }
        }, new JQAVH() { // from class: androidx.compose.ui.graphics.colorspace.XbU7b
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return W7Cnq5.zDWsfFRp(d10);
            }
        }, -0.799f, 2.399f, lksRT6, 2);
        oZ7qYn = h8UuVVi3;
        H8UuVVi h8UuVVi4 = new H8UuVVi("scRGB IEC 61966-2-2:2003", fArr, lx1jI.ivfTYNl(), 1.0d, -0.5f, 7.499f, 3);
        rjljd6i = h8UuVVi4;
        H8UuVVi h8UuVVi5 = new H8UuVVi("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, lx1jI.ivfTYNl(), new LksRT6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        zPJpxWz = h8UuVVi5;
        H8UuVVi h8UuVVi6 = new H8UuVVi("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, lx1jI.ivfTYNl(), new LksRT6(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        qLLw0g = h8UuVVi6;
        H8UuVVi h8UuVVi7 = new H8UuVVi("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new RkdvoZ(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        q1ORKN = h8UuVVi7;
        H8UuVVi h8UuVVi8 = new H8UuVVi("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, lx1jI.ivfTYNl(), lksRT6, 7);
        uTIfLNK0 = h8UuVVi8;
        H8UuVVi h8UuVVi9 = new H8UuVVi("NTSC (1953)", fArr2, lx1jI.eszJ2B0a(), new LksRT6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        uYRSwDm = h8UuVVi9;
        H8UuVVi h8UuVVi10 = new H8UuVVi("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, lx1jI.ivfTYNl(), new LksRT6(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        yxejkub = h8UuVVi10;
        H8UuVVi h8UuVVi11 = new H8UuVVi("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, lx1jI.ivfTYNl(), 2.2d, 0.0f, 1.0f, 10);
        mTWLV = h8UuVVi11;
        H8UuVVi h8UuVVi12 = new H8UuVVi("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, lx1jI.aXYSYCVY(), new LksRT6(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        rJCQt16 = h8UuVVi12;
        H8UuVVi h8UuVVi13 = new H8UuVVi("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, lx1jI.zDWsfFRp(), 1.0d, -65504.0f, 65504.0f, 12);
        jAM6dcNA = h8UuVVi13;
        H8UuVVi h8UuVVi14 = new H8UuVVi("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, lx1jI.zDWsfFRp(), 1.0d, -65504.0f, 65504.0f, 13);
        rtsRj = h8UuVVi14;
        IMpOqqn iMpOqqn = new IMpOqqn("Generic XYZ", 14);
        oyaOvpOs = iMpOqqn;
        Bv3FS bv3FS = new Bv3FS("Generic L*a*b*", 15);
        n84TFkA9 = bv3FS;
        H8UuVVi h8UuVVi15 = new H8UuVVi("None", fArr, lx1jI.ivfTYNl(), lksRT7, 16);
        bsO5Vo = h8UuVVi15;
        VVpVRy vVpVRy = new VVpVRy("Oklab", 17);
        sMxPLer = vVpVRy;
        c1pvtY = new RFQ3AA8[]{h8UuVVi, h8UuVVi2, h8UuVVi3, h8UuVVi4, h8UuVVi5, h8UuVVi6, h8UuVVi7, h8UuVVi8, h8UuVVi9, h8UuVVi10, h8UuVVi11, h8UuVVi12, h8UuVVi13, h8UuVVi14, iMpOqqn, bv3FS, h8UuVVi15, vVpVRy};
    }

    public static final double eLbhX59K(double d10) {
        return LNd998w.eszJ2B0a(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    public static final double zDWsfFRp(double d10) {
        return LNd998w.aXYSYCVY(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    public final H8UuVVi bsO5Vo() {
        return yxejkub;
    }

    public final float[] c1pvtY() {
        return aXYSYCVY;
    }

    public final H8UuVVi dUI84() {
        return mTWLV;
    }

    public final H8UuVVi eImdmIyv() {
        return bsO5Vo;
    }

    public final H8UuVVi ivfTYNl() {
        return jAM6dcNA;
    }

    public final H8UuVVi jAM6dcNA() {
        return uYRSwDm;
    }

    public final H8UuVVi mTWLV() {
        return rjljd6i;
    }

    public final H8UuVVi n84TFkA9() {
        return rJCQt16;
    }

    public final H8UuVVi oZ7qYn() {
        return qLLw0g;
    }

    public final H8UuVVi osx7Pl0E() {
        return rtsRj;
    }

    public final RFQ3AA8 oyaOvpOs() {
        return sMxPLer;
    }

    public final RFQ3AA8[] q1ORKN() {
        return c1pvtY;
    }

    public final RFQ3AA8 qLLw0g() {
        return oyaOvpOs;
    }

    public final H8UuVVi rJCQt16() {
        return dUI84;
    }

    public final H8UuVVi rjljd6i() {
        return zPJpxWz;
    }

    public final float[] rtsRj() {
        return eLbhX59K;
    }

    public final H8UuVVi sMxPLer() {
        return osx7Pl0E;
    }

    public final H8UuVVi uTIfLNK0() {
        return q1ORKN;
    }

    public final H8UuVVi uYRSwDm() {
        return uTIfLNK0;
    }

    public final H8UuVVi yxejkub() {
        return oZ7qYn;
    }

    public final RFQ3AA8 zPJpxWz() {
        return n84TFkA9;
    }
}
