package q2br1ibc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends W7Cnq5 {
    public final float njNibPNp;

    public GU39Hcg(float f10) {
        this.njNibPNp = f10 - 0.001f;
    }

    @Override // q2br1ibc.W7Cnq5
    public void aXYSYCVY(float f10, float f11, float f12, VI3TfJlk vI3TfJlk) {
        float fSqrt = (float) ((((double) this.njNibPNp) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.njNibPNp, 2.0d) - Math.pow(fSqrt, 2.0d));
        vI3TfJlk.uYRSwDm(f11 - fSqrt, ((float) (-((((double) this.njNibPNp) * Math.sqrt(2.0d)) - ((double) this.njNibPNp)))) + fSqrt2);
        vI3TfJlk.uTIfLNK0(f11, (float) (-((((double) this.njNibPNp) * Math.sqrt(2.0d)) - ((double) this.njNibPNp))));
        vI3TfJlk.uTIfLNK0(f11 + fSqrt, ((float) (-((((double) this.njNibPNp) * Math.sqrt(2.0d)) - ((double) this.njNibPNp)))) + fSqrt2);
    }

    @Override // q2br1ibc.W7Cnq5
    public boolean eszJ2B0a() {
        return true;
    }
}
