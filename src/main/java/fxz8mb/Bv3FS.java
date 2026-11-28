package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Bv3FS {
    default float aNB31q(long j10) {
        if (!H8UuVVi.dUI84(Jg4Z0Io9.dUI84(j10), H8UuVVi.aXYSYCVY.aXYSYCVY())) {
            VVpVRy.aXYSYCVY("Only Sp can convert to Px");
        }
        zjdtht.AAnYcst aAnYcst = zjdtht.AAnYcst.eszJ2B0a;
        if (!aAnYcst.osx7Pl0E(hdY4U1I())) {
            return GU39Hcg.qLLw0g(Jg4Z0Io9.oZ7qYn(j10) * hdY4U1I());
        }
        zjdtht.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY(hdY4U1I());
        float fOZ7qYn = Jg4Z0Io9.oZ7qYn(j10);
        return mY3jRAXYSYCVY == null ? GU39Hcg.qLLw0g(fOZ7qYn * hdY4U1I()) : GU39Hcg.qLLw0g(mY3jRAXYSYCVY.aXYSYCVY(fOZ7qYn));
    }

    default long elpzZmY(float f10) {
        zjdtht.AAnYcst aAnYcst = zjdtht.AAnYcst.eszJ2B0a;
        if (!aAnYcst.osx7Pl0E(hdY4U1I())) {
            return XR9Xco.oZ7qYn(f10 / hdY4U1I());
        }
        zjdtht.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY(hdY4U1I());
        return XR9Xco.oZ7qYn(mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.eszJ2B0a(f10) : f10 / hdY4U1I());
    }

    float hdY4U1I();
}
