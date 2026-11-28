package p095d1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI {
    public final float aXYSYCVY;
    public final float dUI84;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float ivfTYNl;
    public final float oZ7qYn;
    public final float osx7Pl0E;
    public final float rjljd6i;
    public final float zDWsfFRp;

    public Lx1jI(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f13;
        this.eLbhX59K = f16;
        this.zDWsfFRp = f11;
        this.ivfTYNl = f14;
        this.osx7Pl0E = f17;
        this.dUI84 = f12;
        this.oZ7qYn = f15;
        this.rjljd6i = f18;
    }

    public static Lx1jI aXYSYCVY(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        return zDWsfFRp(f18, f19, f20, f21, f22, f23, f24, f25).ivfTYNl(eLbhX59K(f10, f11, f12, f13, f14, f15, f16, f17));
    }

    public static Lx1jI eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return zDWsfFRp(f10, f11, f12, f13, f14, f15, f16, f17).eszJ2B0a();
    }

    public static Lx1jI zDWsfFRp(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new Lx1jI(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, 0.0f, 0.0f, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float f25 = ((f23 * f18) - (f21 * f19)) / f24;
        float f26 = ((f20 * f19) - (f18 * f22)) / f24;
        return new Lx1jI((f12 - f10) + (f25 * f12), (f16 - f10) + (f26 * f16), f10, (f13 - f11) + (f25 * f13), (f17 - f11) + (f26 * f17), f11, f25, f26, 1.0f);
    }

    public Lx1jI eszJ2B0a() {
        float f10 = this.ivfTYNl;
        float f11 = this.rjljd6i;
        float f12 = this.osx7Pl0E;
        float f13 = this.oZ7qYn;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = this.dUI84;
        float f16 = this.zDWsfFRp;
        float f17 = (f12 * f15) - (f16 * f11);
        float f18 = (f16 * f13) - (f10 * f15);
        float f19 = this.eLbhX59K;
        float f20 = this.aXYSYCVY;
        float f21 = (f19 * f13) - (f20 * f11);
        float f22 = this.eszJ2B0a;
        return new Lx1jI(f14, f17, f18, f21, (f11 * f22) - (f19 * f15), (f15 * f20) - (f13 * f22), (f20 * f12) - (f19 * f10), (f19 * f16) - (f12 * f22), (f22 * f10) - (f20 * f16));
    }

    public Lx1jI ivfTYNl(Lx1jI lx1jI) {
        float f10 = this.eszJ2B0a;
        float f11 = lx1jI.eszJ2B0a;
        float f12 = this.zDWsfFRp;
        float f13 = lx1jI.aXYSYCVY;
        float f14 = this.dUI84;
        float f15 = lx1jI.eLbhX59K;
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = lx1jI.zDWsfFRp;
        float f18 = lx1jI.ivfTYNl;
        float f19 = lx1jI.osx7Pl0E;
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = lx1jI.dUI84;
        float f22 = lx1jI.oZ7qYn;
        float f23 = lx1jI.rjljd6i;
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = this.aXYSYCVY;
        float f26 = this.ivfTYNl;
        float f27 = (f25 * f11) + (f26 * f13);
        float f28 = this.oZ7qYn;
        float f29 = f27 + (f28 * f15);
        float f30 = (f25 * f17) + (f26 * f18) + (f28 * f19);
        float f31 = (f25 * f21) + (f26 * f22) + (f28 * f23);
        float f32 = this.eLbhX59K;
        float f33 = f11 * f32;
        float f34 = this.osx7Pl0E;
        float f35 = f33 + (f13 * f34);
        float f36 = this.rjljd6i;
        return new Lx1jI(f16, f20, f24, f29, f30, f31, f35 + (f15 * f36), (f32 * f17) + (f18 * f34) + (f19 * f36), (f32 * f21) + (f34 * f22) + (f36 * f23));
    }

    public void osx7Pl0E(float[] fArr) {
        int length = fArr.length;
        float f10 = this.eszJ2B0a;
        float f11 = this.aXYSYCVY;
        float f12 = this.eLbhX59K;
        float f13 = this.zDWsfFRp;
        float f14 = this.ivfTYNl;
        float f15 = this.osx7Pl0E;
        float f16 = this.dUI84;
        float f17 = this.oZ7qYn;
        float f18 = this.rjljd6i;
        for (int i10 = 0; i10 < length; i10 += 2) {
            float f19 = fArr[i10];
            int i11 = i10 + 1;
            float f20 = fArr[i11];
            float f21 = (f12 * f19) + (f15 * f20) + f18;
            fArr[i10] = (((f10 * f19) + (f13 * f20)) + f16) / f21;
            fArr[i11] = (((f19 * f11) + (f20 * f14)) + f17) / f21;
        }
    }
}
