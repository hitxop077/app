package ue0wz;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW implements U080F {
    public final AAnYcst aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    public HicDZW(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = aAnYcst2;
    }

    @Override // ue0wz.U080F
    public List aXYSYCVY() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // ue0wz.U080F
    public boolean eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K() && this.aXYSYCVY.eLbhX59K();
    }

    @Override // ue0wz.U080F
    public bdf11f7.MY3jR eszJ2B0a() {
        return new bdf11f7.SFMiYa(this.eszJ2B0a.eszJ2B0a(), this.aXYSYCVY.eszJ2B0a());
    }
}
