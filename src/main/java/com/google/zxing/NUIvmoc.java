package com.google.zxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NUIvmoc {
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    public NUIvmoc(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }

    public static float aXYSYCVY(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
        return p124e1.MY3jR.eszJ2B0a(nUIvmoc.eszJ2B0a, nUIvmoc.aXYSYCVY, nUIvmoc2.eszJ2B0a, nUIvmoc2.aXYSYCVY);
    }

    public static float eszJ2B0a(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3) {
        float f10 = nUIvmoc2.eszJ2B0a;
        float f11 = nUIvmoc2.aXYSYCVY;
        return ((nUIvmoc3.eszJ2B0a - f10) * (nUIvmoc.aXYSYCVY - f11)) - ((nUIvmoc3.aXYSYCVY - f11) * (nUIvmoc.eszJ2B0a - f10));
    }

    public static void ivfTYNl(NUIvmoc[] nUIvmocArr) {
        NUIvmoc nUIvmoc;
        NUIvmoc nUIvmoc2;
        NUIvmoc nUIvmoc3;
        float fAXYSYCVY = aXYSYCVY(nUIvmocArr[0], nUIvmocArr[1]);
        float fAXYSYCVY2 = aXYSYCVY(nUIvmocArr[1], nUIvmocArr[2]);
        float fAXYSYCVY3 = aXYSYCVY(nUIvmocArr[0], nUIvmocArr[2]);
        if (fAXYSYCVY2 >= fAXYSYCVY && fAXYSYCVY2 >= fAXYSYCVY3) {
            nUIvmoc = nUIvmocArr[0];
            nUIvmoc2 = nUIvmocArr[1];
            nUIvmoc3 = nUIvmocArr[2];
        } else if (fAXYSYCVY3 < fAXYSYCVY2 || fAXYSYCVY3 < fAXYSYCVY) {
            nUIvmoc = nUIvmocArr[2];
            nUIvmoc2 = nUIvmocArr[0];
            nUIvmoc3 = nUIvmocArr[1];
        } else {
            nUIvmoc = nUIvmocArr[1];
            nUIvmoc2 = nUIvmocArr[0];
            nUIvmoc3 = nUIvmocArr[2];
        }
        if (eszJ2B0a(nUIvmoc2, nUIvmoc, nUIvmoc3) < 0.0f) {
            NUIvmoc nUIvmoc4 = nUIvmoc3;
            nUIvmoc3 = nUIvmoc2;
            nUIvmoc2 = nUIvmoc4;
        }
        nUIvmocArr[0] = nUIvmoc2;
        nUIvmocArr[1] = nUIvmoc;
        nUIvmocArr[2] = nUIvmoc3;
    }

    public final float eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof NUIvmoc) {
            NUIvmoc nUIvmoc = (NUIvmoc) obj;
            if (this.eszJ2B0a == nUIvmoc.eszJ2B0a && this.aXYSYCVY == nUIvmoc.aXYSYCVY) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.eszJ2B0a) * 31) + Float.floatToIntBits(this.aXYSYCVY);
    }

    public final String toString() {
        return "(" + this.eszJ2B0a + ',' + this.aXYSYCVY + ')';
    }

    public final float zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
