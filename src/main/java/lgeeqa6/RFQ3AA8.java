package lgeeqa6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 dUI84;
    public static final RFQ3AA8 ivfTYNl;
    public static final RFQ3AA8 oZ7qYn;
    public static final RFQ3AA8 osx7Pl0E;
    public static final RFQ3AA8 rjljd6i;
    public static final RFQ3AA8 zPJpxWz;
    public final float[] aXYSYCVY;
    public final float[] eszJ2B0a;
    public final float[] eLbhX59K = new float[3];
    public boolean zDWsfFRp = true;

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        ivfTYNl = rfq3aa8;
        uTIfLNK0(rfq3aa8);
        mTWLV(rfq3aa8);
        RFQ3AA8 rfq3aa9 = new RFQ3AA8();
        osx7Pl0E = rfq3aa9;
        yxejkub(rfq3aa9);
        mTWLV(rfq3aa9);
        RFQ3AA8 rfq3aa10 = new RFQ3AA8();
        dUI84 = rfq3aa10;
        q1ORKN(rfq3aa10);
        mTWLV(rfq3aa10);
        RFQ3AA8 rfq3aa11 = new RFQ3AA8();
        oZ7qYn = rfq3aa11;
        uTIfLNK0(rfq3aa11);
        uYRSwDm(rfq3aa11);
        RFQ3AA8 rfq3aa12 = new RFQ3AA8();
        rjljd6i = rfq3aa12;
        yxejkub(rfq3aa12);
        uYRSwDm(rfq3aa12);
        RFQ3AA8 rfq3aa13 = new RFQ3AA8();
        zPJpxWz = rfq3aa13;
        q1ORKN(rfq3aa13);
        uYRSwDm(rfq3aa13);
    }

    public RFQ3AA8() {
        float[] fArr = new float[3];
        this.eszJ2B0a = fArr;
        float[] fArr2 = new float[3];
        this.aXYSYCVY = fArr2;
        jAM6dcNA(fArr);
        jAM6dcNA(fArr2);
        rJCQt16();
    }

    public static void jAM6dcNA(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    public static void mTWLV(RFQ3AA8 rfq3aa8) {
        float[] fArr = rfq3aa8.eszJ2B0a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    public static void q1ORKN(RFQ3AA8 rfq3aa8) {
        float[] fArr = rfq3aa8.aXYSYCVY;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    public static void uTIfLNK0(RFQ3AA8 rfq3aa8) {
        float[] fArr = rfq3aa8.aXYSYCVY;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    public static void uYRSwDm(RFQ3AA8 rfq3aa8) {
        float[] fArr = rfq3aa8.eszJ2B0a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    public static void yxejkub(RFQ3AA8 rfq3aa8) {
        float[] fArr = rfq3aa8.aXYSYCVY;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    public float aXYSYCVY() {
        return this.aXYSYCVY[2];
    }

    public float dUI84() {
        return this.eLbhX59K[0];
    }

    public float eLbhX59K() {
        return this.eszJ2B0a[2];
    }

    public float eszJ2B0a() {
        return this.eLbhX59K[1];
    }

    public float ivfTYNl() {
        return this.eszJ2B0a[0];
    }

    public float oZ7qYn() {
        return this.aXYSYCVY[1];
    }

    public float osx7Pl0E() {
        return this.eLbhX59K[2];
    }

    public void qLLw0g() {
        int length = this.eLbhX59K.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            float f11 = this.eLbhX59K[i10];
            if (f11 > 0.0f) {
                f10 += f11;
            }
        }
        if (f10 != 0.0f) {
            int length2 = this.eLbhX59K.length;
            for (int i11 = 0; i11 < length2; i11++) {
                float[] fArr = this.eLbhX59K;
                float f12 = fArr[i11];
                if (f12 > 0.0f) {
                    fArr[i11] = f12 / f10;
                }
            }
        }
    }

    public final void rJCQt16() {
        float[] fArr = this.eLbhX59K;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }

    public float rjljd6i() {
        return this.eszJ2B0a[1];
    }

    public float zDWsfFRp() {
        return this.aXYSYCVY[0];
    }

    public boolean zPJpxWz() {
        return this.zDWsfFRp;
    }
}
