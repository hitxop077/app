package h7sblt;

import android.graphics.PointF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public String aXYSYCVY;
    public float dUI84;
    public float eLbhX59K;
    public String eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public float osx7Pl0E;
    public PointF q1ORKN;
    public boolean qLLw0g;
    public int rjljd6i;
    public PointF uTIfLNK0;
    public MY3jR zDWsfFRp;
    public float zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public AAnYcst(String str, String str2, float f10, MY3jR mY3jR, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        eszJ2B0a(str, str2, f10, mY3jR, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void eszJ2B0a(String str, String str2, float f10, MY3jR mY3jR, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = f10;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = i10;
        this.osx7Pl0E = f11;
        this.dUI84 = f12;
        this.oZ7qYn = i11;
        this.rjljd6i = i12;
        this.zPJpxWz = f13;
        this.qLLw0g = z10;
        this.q1ORKN = pointF;
        this.uTIfLNK0 = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K)) * 31) + this.zDWsfFRp.ordinal()) * 31) + this.ivfTYNl;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.osx7Pl0E);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.oZ7qYn;
    }

    public AAnYcst() {
    }
}
