package p095d1;

import com.google.zxing.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends HicDZW {
    @Override // p095d1.HicDZW
    public AAnYcst eLbhX59K(AAnYcst aAnYcst, int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        return zDWsfFRp(aAnYcst, i10, i11, Lx1jI.aXYSYCVY(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25));
    }

    @Override // p095d1.HicDZW
    public AAnYcst zDWsfFRp(AAnYcst aAnYcst, int i10, int i11, Lx1jI lx1jI) throws Bv3FS {
        if (i10 <= 0 || i11 <= 0) {
            throw Bv3FS.getNotFoundInstance();
        }
        AAnYcst aAnYcst2 = new AAnYcst(i10, i11);
        int i12 = i10 * 2;
        float[] fArr = new float[i12];
        for (int i13 = 0; i13 < i11; i13++) {
            float f10 = i13 + 0.5f;
            for (int i14 = 0; i14 < i12; i14 += 2) {
                fArr[i14] = (i14 / 2) + 0.5f;
                fArr[i14 + 1] = f10;
            }
            lx1jI.osx7Pl0E(fArr);
            HicDZW.eszJ2B0a(aAnYcst, fArr);
            for (int i15 = 0; i15 < i12; i15 += 2) {
                try {
                    if (aAnYcst.ivfTYNl((int) fArr[i15], (int) fArr[i15 + 1])) {
                        aAnYcst2.rJCQt16(i15 / 2, i13);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw Bv3FS.getNotFoundInstance();
                }
            }
        }
        return aAnYcst2;
    }
}
